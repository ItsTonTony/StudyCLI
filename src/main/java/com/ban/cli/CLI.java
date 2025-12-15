package com.ban.cli;

import com.ban.command.impl.deck.*;
import com.ban.command.impl.learn.FreeLearnDeckCommand;
import com.ban.facade.DeckFacade;
import com.ban.model.Deck;
import com.ban.service.CardService;
import com.ban.service.DeckService;
import com.ban.storage.DeckStorageManager;
import com.ban.test.RandomDeckGenerator;
import com.ban.util.InputHelper;

import java.io.File;
import java.util.*;

public class CLI {
    private final List<Deck> decks;
    private final DeckFacade deckFacade;

    public CLI() {
        String decksBaseDir = "data/decks";
        this.decks = DeckStorageManager.loadDecks(decksBaseDir);

        Scanner scanner = new Scanner(System.in);
        InputHelper inputHelper = new InputHelper(scanner);
        DeckService deckService = new DeckService(decks, decksBaseDir);
        CardService cardService = new CardService(decksBaseDir);
        this.deckFacade = new DeckFacade(deckService, cardService, inputHelper, decksBaseDir);
    }

    public void run() {
        LinkedHashMap<String, Runnable> menuActions = initMenu();
        LinkedHashMap<String, String> labels = menuLabels();

        while (true) {
            System.out.println("\n============ Menu ============");
            labels.forEach((k, label) -> System.out.println(k + ". " + label));

            String choice = deckFacade.inputHelper.readNonEmptyString("Choose an option: ");
            Runnable action = menuActions.get(choice);
            if (action != null) {
                action.run();
            } else {
                System.out.println("Invalid choice! Try again.");
            }
        }
    }

    private LinkedHashMap<String, Runnable> initMenu() {
        LinkedHashMap<String, Runnable> menu = new LinkedHashMap<>();
        menu.put("1", () -> new ListDecksCommand(decks).execute());
        menu.put("2", () -> new CreateDeckCommand(deckFacade).execute());
        menu.put("3", () -> new DeleteDeckCommand(decks, deckFacade).execute());
        menu.put("4", () -> {
            Deck deck = deckFacade.selectDeck(decks);
            if (deck != null) new DeckInfoCommand(deck).execute();
        });
        menu.put("5", () -> {
            Deck deck = deckFacade.selectDeck(decks);
            if (deck != null) new EditDeckCommand(deck, deckFacade).execute();
        });
        menu.put("6", () -> freeLearnDeck(decks, deckFacade.inputHelper));
        menu.put("0", () -> System.exit(0));

        return menu;
    }

    private LinkedHashMap<String, String> menuLabels() {
        LinkedHashMap<String, String> labels = new LinkedHashMap<>();
        labels.put("1", "List Decks");
        labels.put("2", "Create Deck");
        labels.put("3", "Delete Deck");
        labels.put("4", "Deck Info");
        labels.put("5", "Edit Deck");
        labels.put("6", "Free Learn");
        labels.put("0", "Exit");
        return labels;
    }

    private void freeLearnDeck(List<Deck> decks, InputHelper inputHelper) {
        Deck deck = deckFacade.selectDeck(decks);
        if (deck == null) return;
        new FreeLearnDeckCommand(deck, deckFacade).execute();
    }
}
