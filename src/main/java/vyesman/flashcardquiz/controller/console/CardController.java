package vyesman.flashcardquiz.controller.console;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Repository;
import vyesman.flashcardquiz.dto.CardDto;
import vyesman.flashcardquiz.entity.Card;
import vyesman.flashcardquiz.exception.CardNotFoundException;
import vyesman.flashcardquiz.exception.DeckNotFoundException;
import vyesman.flashcardquiz.mapper.CardMapper;
import vyesman.flashcardquiz.service.CardService;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.List;

/**
 * Console menu for {@link Card}.
 */
@Slf4j
@AllArgsConstructor
@Repository
public class CardController {

    private static final String ADD_CARD = "Додавання картки";
    private static final String BROWSE_CARDS = "Перегляд карток";
    private static final String CHANGE_CARD = "Редагування картки";
    private static final String DELETE_CARD = "Видалення картки";
    private static final String BACK = "Назад";
    private static final String APP_ERROR = "Помилка застосунку!";

    private final CardService cardService;
    private final DeckController deckController;
    private final CardMapper cardMapper;

    public final BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));

    /**
     * Shows {@link Card} menu.
     */
    public void showCardMenu() {
        System.out.println(
                "1. " + ADD_CARD + System.lineSeparator() +
                        "2. " + BROWSE_CARDS + System.lineSeparator() +
                        "3. " + CHANGE_CARD + System.lineSeparator() +
                        "4. " + DELETE_CARD + System.lineSeparator() +
                        "5. " + BACK + System.lineSeparator()
        );
        try {
            String action = reader.readLine();
            doAction(action);
        } catch (IOException e) {
            log.error(APP_ERROR);
        }
    }

    /**
     * Defines what action have to be done next.
     *
     * @param action option in menu.
     */
    private void doAction(String action) {
        switch (action) {
            case "1", ADD_CARD:
                CardDto newCardDto = createCard();
                cardService.createCard(newCardDto);
                break;
            case "2", BROWSE_CARDS:
                String deckName = deckController.askDeckNameMenu();
                try {
                    List<Card> cardList = cardService.getAllCardsFromDeck(deckName);
                    System.out.println(cardList
                            .stream()
                            .map(cardMapper::cardToCardDto)
                            .toList());
                } catch (DeckNotFoundException dnfe) {
                    System.err.println("Колода з таким імʼям не знайдена!");
                }
                break;
            case "3", CHANGE_CARD:
                try {
                    CardDto updatedCardDto = updateCard();
                    cardService.updateCard(updatedCardDto);
                } catch (CardNotFoundException cnfe) {
                    System.err.println("Картка з таким ID не існує!");
                }
                break;
            case "4", DELETE_CARD:
                Long id = deleteCard();
                cardService.deleteCard(id);
                break;
            case "5", BACK:
                System.out.println("Назад до головного меню");
                break;
            default:
                System.err.println("Невірний інпут, спробуйте ще раз!");
        }
    }

    /**
     * Menu for creating a {@link Card}.
     *
     * @return {@link CardDto}.
     */
    private CardDto createCard() {
        boolean flag = true;
        String question = "";
        String answer = "";

        while (flag) {
            System.out.print("Питання картки (залиште лише ? якщо хочете залишити" +
                    " картку без питання): ");
            try {
                question = reader.readLine();
                if (!question.endsWith("?")) {
                    throw new IllegalArgumentException();
                }
                System.out.print("Відповідь картки (залиште лише - якщо хочете залишити картку" +
                        " без відповіді): ");
                answer = reader.readLine();
                flag = false;
            } catch (IllegalArgumentException iae) {
                System.err.println("Речення має закінчуватися знаком питання (?)!");
            } catch (IOException e) {
                log.error(APP_ERROR);
            }
        }
        return CardDto.builder()
                .question(question)
                .answer(answer)
                .build();
    }

    /**
     * Menu for updating a card.
     *
     * @return {@link CardDto}.
     */
    private CardDto updateCard() {
        boolean flag = true;
        Long id = null;
        CardDto updatedCardDto = null;

        while (flag) {
            System.out.print("Введіть ID картки, яку хочете змінити: ");
            try {
                id = Long.valueOf(reader.readLine());
                updatedCardDto = createCard();
                flag = false;
            } catch (NumberFormatException nfe) {
                System.err.println("Введіть число!");
            } catch (IOException e) {
                log.error(APP_ERROR);
            }
        }
        return CardDto.builder()
                .id(id)
                .question(updatedCardDto.getQuestion())
                .answer(updatedCardDto.getAnswer())
                .build();
    }

    /**
     * Menu for deleting a card.
     *
     * @return id of a {@link Card} to be deleted.
     */
    private Long deleteCard() {
        boolean flag = true;
        Long id = null;
        while (flag) {
            System.out.print("Введіть ID картки, яку хочете видалити: ");
            try {
                id = Long.valueOf(reader.readLine());
                flag = false;
            } catch (NumberFormatException nfe) {
                System.err.println("Введіть число!");
            } catch (IOException e) {
                log.error(APP_ERROR);
            }
        }
        return id;
    }
}
