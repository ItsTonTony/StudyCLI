package com.ban.command.impl.deck;

import com.ban.command.Command;
import com.ban.command.impl.card.ListCardsCommand;
import com.ban.command.impl.card.AddCardCommand;
import com.ban.command.impl.card.DeleteCardCommand;
import com.ban.command.impl.card.EditCardCommand;
import com.ban.facade.DeckFacade;
import com.ban.model.Deck;

import java.util.Map;

public class EditDeckCommand implements Command {
    private final Deck deck;
    private final DeckFacade deckFacade;
    private final Map<String, Command> actions;

    public EditDeckCommand(Deck deck, DeckFacade deckFacade) {
        this.deck = deck;
        this.deckFacade = deckFacade;
        this.actions = Map.of(
                "1", new AddCardCommand(deck, deckFacade),
                "2", new ListCardsCommand(deck, deckFacade),
                "3", new EditCardCommand(deck, deckFacade),
                "4", new DeleteCardCommand(deck, deckFacade)
        );
    }

    @Override
    public void execute() {
        while (true) {
            System.out.println("\n=== Editing Deck: " + deck.getName() + " ===");
            System.out.println("1. Add Card");
            System.out.println("2. List Cards");
            System.out.println("3. Edit Card");
            System.out.println("4. Delete Card");
            System.out.println("0. Back to Main Menu");

            String choice = deckFacade.inputHelper.readNonEmptyString("Choose an option: ");

            Command cmd = actions.get(choice);
            if (cmd != null) cmd.execute();
            else if ("0".equals(choice)) return;
            else System.out.println("Invalid choice");
        }
    }
}
