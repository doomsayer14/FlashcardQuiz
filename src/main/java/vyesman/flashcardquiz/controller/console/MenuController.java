package vyesman.flashcardquiz.controller.console;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Repository;
import vyesman.flashcardquiz.FlashcardQuizApplication;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

/**
 * Start console menu.
 */
@Slf4j
@AllArgsConstructor
@Repository
public class MenuController {
    private static final String START_LEARNING = "Почати вивчення";
    private static final String DECK_MANAGEMENT = "Управління колодами";
    private static final String CARD_MANAGEMENT = "Управління картками";
    private static final String EXIT = "Вихід";

    private final CardController cardController;
    private final DeckController deckController;
    private final QuizController quizController;

    public final BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));

    /**
     * Shows main menu.
     */
    public void showMainMenu() {
        System.out.println(
                "1. " + START_LEARNING + System.lineSeparator() +
                        "2. " + DECK_MANAGEMENT + System.lineSeparator() +
                        "3. " + CARD_MANAGEMENT + System.lineSeparator() +
                        "4. " + EXIT + System.lineSeparator()
        );

        try {
            String action = reader.readLine();
            doAction(action);
        } catch (IOException e) {
            log.error("Помилка застосунку.");
        }

    }

    /**
     * Defines what action have to be done next.
     *
     * @param action option in menu.
     */
    private void doAction(String action) {
        switch (action) {
            case "1", START_LEARNING:
                quizController.startQuiz();
                break;
            case "2", DECK_MANAGEMENT:
                deckController.showDeckMenu();
                break;
            case "3", CARD_MANAGEMENT:
                cardController.showCardMenu();
                break;
            case "4", EXIT:
                System.out.println("Бувайте!");
                FlashcardQuizApplication.setFlag(false);
                break;
            default:
                System.err.println("Невірний інпут, спробуйте ще раз!");
        }
    }
}
