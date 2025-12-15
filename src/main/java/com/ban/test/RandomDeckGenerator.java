package com.ban.test;

import com.ban.model.Card;
import com.ban.model.Deck;

import java.util.Random;

public class RandomDeckGenerator {
    private static final String ALPHABET = "abcdefghijklmnopqrstuvwxyz";
    private static final Random RANDOM = new Random();

    private static String randomWord() {
        int length = 3 + RANDOM.nextInt(8);
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < length; i++) {
            char c = ALPHABET.charAt(RANDOM.nextInt(ALPHABET.length()));
            sb.append(c);
        }
        return sb.toString();
    }

    public static Deck generateRandomDeck(String deckName, String deckDescription) {
        Deck deck = new Deck.Builder()
                .name(deckName)
                .description(deckDescription)
                .build();

        for (int i = 0; i < 100; i++) {
            String question = randomWord();
            String answer = randomWord();
            Card card = new Card.Builder()
                    .question(question)
                    .answer(answer)
                    .build();
            deck.addCard(card);
        }

        return deck;
    }
}
