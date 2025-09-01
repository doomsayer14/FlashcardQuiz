package vyesman.flashcardquiz.controller.console;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Repository;
import vyesman.flashcardquiz.entity.Card;
import vyesman.flashcardquiz.entity.Deck;
import vyesman.flashcardquiz.service.DeckService;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.List;

/**
 * Menu for quiz mode.
 */
@Slf4j
@AllArgsConstructor
@Repository
public class QuizController {

    private final DeckController deckController;
    private final DeckService deckService;

    public final BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));

    /**
     * Quiz menu.
     */
    public void startQuiz() {
        String getName = deckController.askDeckNameMenu();
        Deck deck = deckService.getDeckByName(getName);

        List<Card> cardList = deck.getCardList();

        for (Card card : cardList) {
            System.out.println(card.getQuestion());
            String answer = getAnswerMenu();
            if (StringUtils.equals(card.getAnswer(), answer)) {
                System.out.println("Правильна відповідь!");
            } else {
                System.out.println("Неправильно!");
                System.out.println("Правильна відповідь: " + card.getAnswer());
            }
        }

    }

    /**
     * Menu to get a user's answer.
     * @return user's answer.
     */
    private String getAnswerMenu() {
        boolean flag = true;
        String answer = "";
        while (flag) {
            try {
                answer = reader.readLine();
                flag = false;
            } catch (IOException e) {
                System.err.println("Невірний інпут, спробуйте ще раз!");
            }
        }
        return answer;
    }
}
