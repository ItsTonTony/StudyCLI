package com.ban.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.time.Instant;
import java.util.UUID;

public class Card {
    private final String id;
    private String question;
    private String answer;
    private final Instant createdAt = Instant.now();
    private Instant updatedAt = Instant.now();

    @JsonCreator
    public Card(
            @JsonProperty("id") String id
    ) {
        this.id = id;
    }

    private Card(Builder builder) {
        this.id = UUID.randomUUID().toString();
        this.question = builder.question;
        this.answer = builder.answer;
    }

    public String getId() {
        return id;
    }

    public String getQuestion() {
        return question;
    }

    public void setQuestion(String question) {
        updateMetadata(() -> this.question = question);
    }

    public String getAnswer() {
        return answer;
    }

    public void setAnswer(String answer) {
        updateMetadata(() -> this.answer = answer);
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
        private String question;
        private String answer;

        public Builder question(String question) {
            this.question = question;

            return this;
        }

        public Builder answer(String answer) {
            this.answer = answer;

            return this;
        }

        public Card build() {
            return new Card(this);
        }
    }
}
