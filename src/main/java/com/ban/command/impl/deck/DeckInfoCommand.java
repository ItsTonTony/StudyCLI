package com.ban.command.impl.deck;

import com.ban.command.Command;
import com.ban.model.Deck;
import com.ban.util.DateFormatter;

public class DeckInfoCommand implements Command {
    private final Deck deck;

    public DeckInfoCommand(Deck deck) {
        this.deck = deck;
    }

    @Override
    public void execute() {
        System.out.println("\n============ Deck Info: " + deck.getName() + " ============");
        System.out.println("Name: " + deck.getName());
        System.out.println("Description: " + deck.getDescription());
        System.out.println("Created at: " + DateFormatter.format(deck.getCreatedAt()));
        System.out.println("Updated at: " + DateFormatter.format(deck.getUpdatedAt()));
        System.out.println("Total cards: " + deck.getCards().size());
    }
}
