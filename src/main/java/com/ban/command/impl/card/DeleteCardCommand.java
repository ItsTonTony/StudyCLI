package com.ban.command.impl.card;

import com.ban.command.Command;
import com.ban.facade.DeckFacade;
import com.ban.model.Deck;
import com.ban.model.Card;

public class DeleteCardCommand implements Command {
    private final Deck deck;
    private final DeckFacade deckFacade;

    public DeleteCardCommand(Deck deck, DeckFacade deckFacade) {
        this.deck = deck;
        this.deckFacade = deckFacade;
    }

    @Override
    public void execute() {
        if (deck.getCards().isEmpty()) {
            System.out.println("No cards to delete!");
            return;
        }

        new ListCardsCommand(deck, deckFacade).execute();

        int index = deckFacade.selectIndex(
                "Enter card number to delete: ",
                deck.getCards().size()
        );

        String confirm = deckFacade.inputHelper.readNonEmptyString(
                "Are you sure you want to delete this card? (y/n): "
        );

        if (!confirm.equalsIgnoreCase("y")) {
            System.out.println("Deletion cancelled.");
            return;
        }

        Card card = deck.getCards().get(index);
        deckFacade.cardService.deleteCard(deck, card);

        System.out.println("Card deleted successfully! Q: " + card.getQuestion());
    }
}
