# Flashcard CLI Application Documentation

## 1. Application Overview

The Flashcard CLI Application is a command-line tool for creating, managing, and learning flashcards organized into decks. Users can:

- Create, edit, and delete decks.
- Add, edit, list, and delete cards within decks.
- Use a free learning mode to practice cards interactively.
- Persist decks and cards on the file system in JSON format.

The application is designed to be lightweight, modular, and easily extensible, allowing future support for additional learning modes or storage options.

**Key Features:**

- **Deck Management**: Create, list, edit, delete decks.
- **Card Management**: Add, edit, list, delete cards inside a deck.
- **Free Learn Mode**: Randomized card practice mode with exit at any time.
- **Persistence**: Decks and cards are stored in JSON files using `DeckStorageManager`.
- **User Input Handling**: Provides robust input validation via `InputHelper`.

---

## 2. Patterns Used + Justification

1. **Command Pattern**
    - Each user action (add card, edit deck, delete deck, etc.) is implemented as a separate `Command` class with an `execute()` method.
    - **Justification**: This allows decoupling the CLI interface from business logic and makes it easy to add new commands or modify existing ones without changing the CLI code.

```java
package com.ban.command;

public interface Command {
    void execute();
}
```

```java
package com.ban.command.impl.card;

public class AddCardCommand implements Command {
    private final Deck deck;
    private final DeckFacade deckFacade;

    public AddCardCommand(Deck deck, DeckFacade deckFacade) {
        this.deck = deck;
        this.deckFacade = deckFacade;
    }

    @Override
    public void execute() {
        String question = deckFacade.inputHelper.readNonEmptyString("Enter question: ");
        String answer = deckFacade.inputHelper.readNonEmptyString("Enter answer: ");
        deckFacade.cardService.addCard(deck, question, answer);
        System.out.println("Card added successfully!");
    }
}
```

2. **Facade Pattern (`DeckFacade`)**
    - Provides a unified interface to `DeckService`, `CardService`, and `InputHelper`.
    - **Justification**: Simplifies the CLI classes by exposing only the necessary methods to interact with decks and cards, hiding complex logic.

```java
public class DeckFacade {
    public final DeckService deckService;
    public final CardService cardService;
    public final InputHelper inputHelper;

    public DeckFacade(DeckService deckService, CardService cardService, InputHelper inputHelper, String deckBaseDir) {
        this.deckService = deckService;
        this.cardService = cardService;
        this.inputHelper = inputHelper;
    }

    public Deck selectDeck(List<Deck> decks) {
        // logic
    }
}
```

3. **Builder Pattern (`Deck.Builder`, `Card.Builder`)**
    - Used for creating `Deck` and `Card` instances in a flexible and readable way.
    - **Justification**: Makes object construction clearer and allows optional fields without multiple constructors.

```java
Deck deck = new Deck.Builder()
                .name("Design Patterns")
                .description("Design patterns flashcards")
                .addCard(new Card.Builder()
                        .question("What is Singleton?")
                        .answer("Ensures a class has only one instance and provides a global access point.").build())
                .build();
```

## 3. SOLID Principles Explanation

1. **Single Responsibility Principle (SRP)**
    - Each class has a single responsibility:
        - `CLI` → handles the command-line interface.
        - `DeckService` / `CardService` → manage business logic.
        - `DeckStorageManager` → handles persistence.
        - `Command` implementations → handle specific user actions.

```java
// DeckService manages decks only
public class DeckService {
    public Deck createDeck(String name, String description) { ... }
    public void deleteDeck(List<Deck> decks, Deck deck) { ... }
}
```

2. **Open/Closed Principle (OCP)**
    - Classes like `Command` and `DeckFacade` are open for extension but closed for modification. Adding new commands does not require modifying existing ones.

```java
// AddCardCommand is a new command; CLI code doesn't need to change
menu.put("1", () -> new AddCardCommand(deck, deckFacade).execute());
```

3. **Liskov Substitution Principle (LSP)**
    - Any class implementing `Command` can be substituted wherever a `Command` is expected (`execute()` method), ensuring polymorphic behavior.

```java
Command cmd = new AddCardCommand(deck, deckFacade);
cmd.execute(); // works anywhere a Command is expected
```

4. **Interface Segregation Principle (ISP)**
    - The `Command` interface is small and focused (single `execute()` method), avoiding forcing classes to implement unnecessary methods.

```java
public interface Command {
    void execute();
}
```
    
5. **Dependency Inversion Principle (DIP)**
    - High-level modules (`CLI`) depend on abstractions (`Command`, `DeckFacade`) rather than concrete implementations (`DeckService`, `CardService`), allowing flexibility and easier testing.

```java
public class CLI {
    private final DeckFacade deckFacade; // depends on abstraction, not concrete service
}
```

---

## 4. User Guide: Commands

### Main Menu Commands

- **1. List Decks**
    - Lists all available decks with their numbers.
    - Usage: Type `1` and press Enter.

- **2. Create Deck**
    - Creates a new deck.
    - Prompts:
        - `Deck name:` → Enter the name of the deck (required)
        - `Description:` → Enter an optional description
    - Usage: Type `2` and follow prompts.

- **3. Delete Deck**
    - Deletes an existing deck.
    - Prompts:
        - Select deck number to delete
        - Confirm deletion (`y` or `n`)
    - Usage: Type `3` and follow prompts.

- **4. Deck Info**
    - Shows information about a selected deck: name, description, creation/update dates, total cards.
    - Usage: Type `4` → Select deck number.

- **5. Edit Deck**
    - Opens card-level management for a selected deck. Sub-menu options:
        1. **Add Card** → Enter question and answer for new card
        2. **List Cards** → Lists all cards in the deck
        3. **Edit Card** → Select a card number to edit its question/answer
        4. **Delete Card** → Select a card number to delete, confirm deletion
        0. **Back to Main Menu** → Exit deck editing
    - Usage: Type `5` → Select deck number → Choose sub-menu options.

- **6. Free Learn**
    - Randomly presents cards from a selected deck for practice.
    - Press Enter to reveal the answer, or type `0` to exit learning mode.
    - Usage: Type `6` → Select deck number → Follow prompts.

- **0. Exit**
    - Closes the application.
    - Usage: Type `0`.

---

### Card Commands (Inside Deck Editing)

| Option | Action          | Input Required                             |
|--------|----------------|--------------------------------------------|
| 1      | Add Card        | Question and Answer (non-empty)           |
| 2      | List Cards      | None                                       |
| 3      | Edit Card       | Card number → New question/answer (optional) |
| 4      | Delete Card     | Card number → Confirm deletion (`y`/`n`)  |
| 0      | Back to Menu    | None                                       |

**Notes:**

- Always use integer numbers for menu selections.
- Non-empty input is required for deck names, card questions, and answers.
- Optional input can be left empty (e.g., card edits or deck description).
- The application will validate input and prompt again if invalid.

