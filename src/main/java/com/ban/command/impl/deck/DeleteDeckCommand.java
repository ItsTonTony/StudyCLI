package com.ban.command.impl.deck;

import com.ban.command.Command;
import com.ban.facade.DeckFacade;
import com.ban.model.Deck;

import java.util.List;

public class DeleteDeckCommand implements Command {
    private final List<Deck> decks;
    private final DeckFacade deckFacade;

    public DeleteDeckCommand(List<Deck> decks, DeckFacade deckFacade) {
        this.decks = decks;
        this.deckFacade = deckFacade;
    }

    @Override
    public void execute() {
        if (decks.isEmpty()) {
            System.out.println("No decks to delete!");
            return;
        }

        new ListDecksCommand(decks).execute();

        int index = deckFacade.selectIndex(
                "Enter deck number to delete: ",
                decks.size()
        );

        Deck deck = decks.get(index);

        String confirm = deckFacade.inputHelper.readNonEmptyString(
                "Are you sure you want to delete \"" + deck.getName() + "\"? (y/n): "
        );

        if (!confirm.equalsIgnoreCase("y")) {
            System.out.println("Deletion cancelled.");
            return;
        }

        deckFacade.deckService.deleteDeck(decks, deck);

        System.out.println("Deck \"" + deck.getName() + "\" deleted successfully!");
    }
}
