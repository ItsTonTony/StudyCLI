package com.ban.command.impl.deck;

import com.ban.command.Command;
import com.ban.model.Deck;

import java.util.List;

public class ListDecksCommand implements Command {
    private final List<Deck> decks;

    public ListDecksCommand(List<Deck> decks) {
        this.decks = decks;
    }

    @Override
    public void execute() {
        if (decks.isEmpty()) {
            System.out.println("There are no decks!");
            return;
        }

        System.out.println("Decks list:");
        for (int i = 0; i < decks.size(); i++) {
            System.out.printf("%d. %s\n", i + 1, decks.get(i).getName());
        }
        System.out.println();
    }
}
