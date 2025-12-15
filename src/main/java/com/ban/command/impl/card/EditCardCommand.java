package com.ban.command.impl.card;

import com.ban.command.Command;
import com.ban.facade.DeckFacade;
import com.ban.model.Card;
import com.ban.model.Deck;

public class EditCardCommand implements Command {
    private final Deck deck;
    private final DeckFacade deckFacade;

    public EditCardCommand(Deck deck, DeckFacade deckFacade) {
        this.deck = deck;
        this.deckFacade = deckFacade;
    }

    @Override
    public void execute() {
        if (deck.getCards().isEmpty()) {
            System.out.println("No cards to edit!");
            return;
        }

        new ListCardsCommand(deck, deckFacade).execute();

        int index = deckFacade.selectIndex(
                "Enter card number to edit: ",
                deck.getCards().size()
        );

        Card card = deck.getCards().get(index);

        String newQuestion = deckFacade.inputHelper.readOptionalString(
                "Enter new question (leave empty to keep current): "
        );
        String newAnswer = deckFacade.inputHelper.readOptionalString(
                "Enter new answer (leave empty to keep current): "
        );

        deckFacade.cardService.updateCard(deck, card, newQuestion, newAnswer);

        System.out.println("Card updated successfully!");
    }
}
