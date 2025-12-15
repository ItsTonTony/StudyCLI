package com.ban.command.impl.card;

import com.ban.command.Command;
import com.ban.facade.DeckFacade;
import com.ban.model.Deck;

public class AddCardCommand implements Command {
    private final Deck deck;
    private final DeckFacade deckFacade;

    public AddCardCommand(Deck deck, DeckFacade deckFacade) {
        this.deck = deck;
        this.deckFacade = deckFacade;
    }

    @Override
    public void execute() {
        String question = deckFacade.inputHelper.readNonEmptyString("Enter question: ");
        String answer = deckFacade.inputHelper.readNonEmptyString("Enter answer: ");

        deckFacade.cardService.addCard(deck, question, answer);
        System.out.println("Card added successfully!");
    }
}
