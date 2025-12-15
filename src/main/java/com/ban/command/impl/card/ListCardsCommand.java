package com.ban.command.impl.card;

import com.ban.command.Command;
import com.ban.facade.DeckFacade;
import com.ban.model.Deck;
import com.ban.model.Card;

public class ListCardsCommand implements Command {
    private final DeckFacade deckFacade;
    private final Deck deck;

    public ListCardsCommand(Deck deck, DeckFacade deckFacade) {
        this.deck = deck;
        this.deckFacade = deckFacade;
    }

    @Override
    public void execute() {
        var cards = deckFacade.cardService.getCards(deck);

        if (cards.isEmpty()) {
            System.out.println("No cards in this deck.");
            return;
        }

        System.out.println("Cards in deck \"" + deck.getName() + "\":");
        for (int i = 0; i < cards.size(); i++) {
            Card card = cards.get(i);
            System.out.println((i + 1) + ". Q: " + card.getQuestion() + " | A: " + card.getAnswer());
        }
    }
}
