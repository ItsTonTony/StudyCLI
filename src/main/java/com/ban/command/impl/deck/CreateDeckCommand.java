package com.ban.command.impl.deck;

import com.ban.command.Command;
import com.ban.facade.DeckFacade;

public class CreateDeckCommand implements Command {
    private final DeckFacade deckFacade;

    public CreateDeckCommand(DeckFacade deckFacade) {
        this.deckFacade = deckFacade;
    }

    @Override
    public void execute() {
        while (true) {
            String name = deckFacade.inputHelper.readNonEmptyString("Deck name: ");
            String description = deckFacade.inputHelper.readOptionalString("Description: ");

            try {
                deckFacade.deckService.createDeck(name, description);
                System.out.println("Deck created successfully!");
                return;
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}
