package com.ban.facade;

import com.ban.model.Card;
import com.ban.model.Deck;
import com.ban.service.CardService;
import com.ban.service.DeckService;
import com.ban.util.InputHelper;

import java.util.List;

public class DeckFacade {
    public final DeckService deckService;
    public final CardService cardService;
    public final InputHelper inputHelper;
    public final String deckBaseDir;

    public DeckFacade(DeckService deckService,
                      CardService cardService,
                      InputHelper inputHelper,
                      String deckBaseDir) {
        this.deckService = deckService;
        this.cardService = cardService;
        this.inputHelper = inputHelper;
        this.deckBaseDir = deckBaseDir;
    }

    public Deck createDeck(String name, String description) {
        return deckService.createDeck(name, description);
    }

    public Card addCard(Deck deck, String question, String answer) {
        return cardService.addCard(deck, question, answer);
    }

    public void addCards(Deck deck, List<Card> cards) {
        for (Card card : cards) {
            cardService.addCard(deck, card.getQuestion(), card.getAnswer());
        }
    }

    public List<Deck> getDecks() {
        return deckService.getDecks();
    }

    public void deleteDeck(Deck deck) {
        deckService.deleteDeck(deckService.getDecks(), deck);
    }

    public int selectIndex(String prompt, int size) {
        int index;
        while (true) {
            index = inputHelper.readInt(prompt) - 1;
            if (index >= 0 && index < size) {
                return index;
            }
            System.out.println("Invalid number. Try again.");
        }
    }

    public Deck selectDeck(List<Deck> decks) {
        if (decks.isEmpty()) {
            System.out.println("No decks available!");
            return null;
        }
        System.out.println("Available decks:");
        for (int i = 0; i < decks.size(); i++) {
            System.out.println((i + 1) + ". " + decks.get(i).getName());
        }
        int index = selectIndex("Select deck number: ", decks.size());
        return decks.get(index);
    }
}
