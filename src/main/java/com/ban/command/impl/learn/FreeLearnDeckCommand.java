package com.ban.command.impl.learn;

import com.ban.command.Command;
import com.ban.facade.DeckFacade;
import com.ban.model.Card;
import com.ban.model.Deck;

import java.util.Collections;
import java.util.List;

public class FreeLearnDeckCommand implements Command {
    private final Deck deck;
    private final DeckFacade deckFacade;

    public FreeLearnDeckCommand(Deck deck, DeckFacade deckFacade) {
        this.deck = deck;
        this.deckFacade = deckFacade;
    }

    @Override
    public void execute() {
        List<Card> cards = deck.getCards();
        if (cards.isEmpty()) {
            System.out.println("Deck is empty!");
            return;
        }

        System.out.println("Free Learn Mode (press 0 to exit anytime)");

        while (true) {
            Collections.shuffle(cards);

            for (Card card : cards) {
                System.out.println("\nQuestion: " + card.getQuestion());
                String input = deckFacade.inputHelper.readOptionalString("[Press Enter to show answer or 0 to exit]");
                if ("0".equals(input.trim())) return;

                System.out.println("Answer: " + card.getAnswer());
                input = deckFacade.inputHelper.readOptionalString("[Press Enter for next card, 0 to exit]");
                if ("0".equals(input.trim())) return;
            }
        }
    }
}
