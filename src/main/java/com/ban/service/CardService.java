package com.ban.service;

import com.ban.model.Card;
import com.ban.model.Deck;
import com.ban.storage.DeckStorageManager;

import java.util.List;

public class CardService {
    private final String baseDir;

    public CardService(String baseDir) {
        this.baseDir = baseDir;
    }

    public Card addCard(Deck deck, String question, String answer) {
        Card card = new Card.Builder()
                .question(question)
                .answer(answer)
                .build();

        deck.addCard(card);
        DeckStorageManager.saveCard(deck, card, baseDir);
        return card;
    }

    public void deleteCard(Deck deck, Card card) {
        deck.getCards().remove(card);
        DeckStorageManager.deleteCard(deck, card, baseDir);
    }

    public void updateCard(Deck deck, Card card, String newQuestion, String newAnswer) {
        if (newQuestion != null && !newQuestion.isEmpty()) {
            card.setQuestion(newQuestion);
        }
        if (newAnswer != null && !newAnswer.isEmpty()) {
            card.setAnswer(newAnswer);
        }

        DeckStorageManager.saveCard(deck, card, baseDir);
    }

    public List<Card> getCards(Deck deck) {
        return List.copyOf(deck.getCards());
    }
}
