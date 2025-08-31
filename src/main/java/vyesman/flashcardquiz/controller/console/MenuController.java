package vyesman.flashcardquiz.controller.console;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Repository;
import vyesman.flashcardquiz.FlashcardQuizApplication;
import vyesman.flashcardquiz.service.CardService;
import vyesman.flashcardquiz.service.DeckService;
import vyesman.flashcardquiz.service.QuizService;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

/**
 * Controller to talk with user.
 */
@Slf4j
@AllArgsConstructor
@Repository
public class MenuController {

    private final CardController cardController;

    private final DeckController deckController;

    private final QuizController quizController;

    public final BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));

    /**
     * Shows main menu.
     */
    public void showMainMenu() {
        System.out.println(
                "1. Почати вивчення" + System.lineSeparator() +
                        "2. Управління колодами" + System.lineSeparator() +
                        "3. Управління картками" + System.lineSeparator() +
                        "4. Вихід" + System.lineSeparator()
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
            case "1", "Почати вивчення":
                break;
            case "2", "Управління колодами":
                break;
            case "3", "Управління картками":
                cardController.showCardMenu();
                break;
            case "4", "Вихід":
                System.out.println("Бувайте!");
                FlashcardQuizApplication.setFlag(false);
                break;
            default:
                System.err.println("Невірний інпут, спробуйте ще раз!");
        }
    }

}
