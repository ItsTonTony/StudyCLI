package com.ban.storage;

import com.ban.model.Card;
import com.ban.model.Deck;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class DeckStorageManager {

    private static final ObjectMapper mapper = new ObjectMapper();

    static {
        mapper.registerModule(new JavaTimeModule());
        mapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);
        mapper.findAndRegisterModules();
    }
    public static void saveDeck(Deck deck, String baseDir) {
        try {
            File deckDir = new File(baseDir, deck.getName());
            deckDir.mkdirs();

            mapper.writerWithDefaultPrettyPrinter()
                    .writeValue(new File(deckDir, "deck.json"), deck);

            File cardsDir = new File(deckDir, "cards");
            cardsDir.mkdirs();

            for (Card card : deck.getCards()) {
                mapper.writerWithDefaultPrettyPrinter()
                        .writeValue(new File(cardsDir, "card-" + card.getId() + ".json"), card);
            }

            System.out.println("Deck saved successfully!");
        } catch (Exception e) {
            System.out.println("Error saving deck: " + e.getMessage());
        }
    }

    public static List<Deck> loadDecks(String baseDir) {
        List<Deck> decks = new ArrayList<>();
        File base = new File(baseDir);
        if (!base.exists() || !base.isDirectory()) return decks;

        File[] deckDirs = base.listFiles(File::isDirectory);
        if (deckDirs != null) {
            for (File deckDir : deckDirs) {
                Deck deck = loadDeck(deckDir.getAbsolutePath());
                if (deck != null) decks.add(deck);
            }
        }

        return decks;
    }

    public static Deck loadDeck(String deckDirPath) {
        try {
            File deckDir = new File(deckDirPath);
            if (!deckDir.exists() || !deckDir.isDirectory()) return null;

            Deck deck = mapper.readValue(new File(deckDir, "deck.json"), Deck.class);

            File cardsDir = new File(deckDir, "cards");
            if (cardsDir.exists() && cardsDir.isDirectory()) {
                File[] cardFiles = cardsDir.listFiles((dir, name) -> name.endsWith(".json"));
                if (cardFiles != null) {
                    List<Card> cards = new ArrayList<>();
                    for (File cardFile : cardFiles) {
                        Card card = mapper.readValue(cardFile, Card.class);
                        cards.add(card);
                    }
                    deck.setCards(cards);
                }
            }

            return deck;
        } catch (Exception e) {
            System.out.println("Error loading deck: " + e.getMessage());
            return null;
        }
    }

    public static void saveCard(Deck deck, Card card, String baseDir) {
        try {
            File cardsDir = new File(baseDir, deck.getName() + "/cards");
            cardsDir.mkdirs();

            File cardFile = new File(cardsDir, "card-" + card.getId() + ".json");
            mapper.writerWithDefaultPrettyPrinter().writeValue(cardFile, card);

            System.out.println("Card saved successfully: " + card.getQuestion());
        } catch (Exception e) {
            System.out.println("Error saving card: " + e.getMessage());
        }
    }

    public static void deleteCard(Deck deck, Card card, String baseDir) {
        File cardFile = new File(baseDir, deck.getName() + "/cards/card-" + card.getId() + ".json");
        if (cardFile.exists() && cardFile.delete()) {
            System.out.println("Card file deleted: " + card.getQuestion());
        }
    }
}
