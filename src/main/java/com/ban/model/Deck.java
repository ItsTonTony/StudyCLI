package com.ban.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class Deck {
    private final String id;
    private String name;
    private String description;
    @JsonIgnore
    private List<Card> cards = new ArrayList<>();
    private final Instant createdAt = Instant.now();
    private Instant updatedAt = Instant.now();

    @JsonCreator
    public Deck(
            @JsonProperty("id") String id,
            @JsonProperty("name") String name,
            @JsonProperty("description") String description
    ) {
        this.id = id;
        this.name = name;
        this.description = description;
    }

    private Deck(Builder builder) {
        this.id = UUID.randomUUID().toString();

        this.name = builder.name;
        this.description = builder.description;
        this.cards = builder.cards;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        updateMetadata(() -> this.name = name);
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        updateMetadata(() -> this.description = description);
    }

    public List<Card> getCards() {
        return cards;
    }

    public void setCards(List<Card> cards) {
        updateMetadata(() -> this.cards = cards);
    }

    public void addCard(Card card) {
        updateMetadata(() -> this.cards.add(card));
    }

    public void removeCard(String id) {
        updateMetadata(() -> this.cards.removeIf(card -> card.getId().equals(id)));
    }

    public Card findCardById(String cardId) {
        return this.cards.stream()
                .filter(card -> card.getId().equals(cardId))
                .findFirst()
                .orElse(null);
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public Instant getUpdatedAt() {
        return updatedAt;
    }

    private void updateMetadata(Runnable updater) {
        updater.run();
        this.updatedAt = Instant.now();
    }

    public static class Builder {
        private String name;
        private String description = "";
        private final List<Card> cards = new ArrayList<>();

        public Builder name(String name) {
            this.name = name;

            return this;
        }

        public Builder description(String description) {
            this.description = description;

            return this;
        }

        public Builder addCard(Card card) {
            this.cards.add(card);

            return this;
        }

        public Builder addCards(List<Card> cards) {
            this.cards.addAll(cards);

            return this;
        }

        public Deck build() {
            return new Deck(this);
        }
    }
}
