package com.ban.service;

import com.ban.model.Deck;
import com.ban.storage.DeckStorageManager;
import com.ban.util.FileHelper;

import java.io.File;
import java.util.List;

public class DeckService {
    private final List<Deck> decks;
    private final String baseDir;

    public DeckService(List<Deck> decks, String baseDir) {
        this.decks = decks;
        this.baseDir = baseDir;
    }

    public Deck createDeck(String name, String description) {
        boolean exists = decks.stream()
                .anyMatch(deck -> deck.getName().equalsIgnoreCase(name));

        if (exists) {
            throw new IllegalArgumentException("Deck with this name already exists");
        }

        Deck deck = new Deck.Builder()
                .name(name)
                .description(description)
                .build();

        decks.add(deck);
        DeckStorageManager.saveDeck(deck, baseDir);

        return deck;
    }

    public void deleteDeck(List<Deck> decks, Deck deck) {
        decks.remove(deck);

        File deckDir = new File(baseDir, deck.getName());
        FileHelper.deleteDirectory(deckDir);
    }

    public List<Deck> getDecks() {
        return decks;
    }
}
