package vyesman.flashcardquiz.controller.console;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.math.NumberUtils;
import org.springframework.stereotype.Repository;
import vyesman.flashcardquiz.dto.DeckDto;
import vyesman.flashcardquiz.entity.Card;
import vyesman.flashcardquiz.entity.Deck;
import vyesman.flashcardquiz.exception.CardNotFoundException;
import vyesman.flashcardquiz.mapper.DeckMapper;
import vyesman.flashcardquiz.service.CardService;
import vyesman.flashcardquiz.service.DeckService;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

/**
 * Console menu for {@link Deck}.
 */
@Slf4j
@AllArgsConstructor
@Repository
public class DeckController {

    private static final String CREATE_DECK = "Створення колоди";
    private static final String BROWSE_DECKS = "Перегляд списку колод";
    private static final String GET_DECK = "Вибір колоди";
    private static final String DELETE_DECK = "Видалення картки";
    private static final String BACK = "Назад";
    private static final String APP_ERROR = "Помилка застосунку!";

    private final DeckService deckService;
    private final CardService cardService;
    private final DeckMapper deckMapper;

    public final BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));

    /**
     * Shows {@link Deck} menu.
     */
    public void showDeckMenu() {
        System.out.println(
                "1. " + CREATE_DECK + System.lineSeparator() +
                        "2. " + BROWSE_DECKS + System.lineSeparator() +
                        "3. " + GET_DECK + System.lineSeparator() +
                        "4. " + DELETE_DECK + System.lineSeparator() +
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
            case "1", CREATE_DECK:
                DeckDto newDeckDto = createDeck();
                deckService.createDeck(newDeckDto);
                break;
            case "2", BROWSE_DECKS:
                List<Deck> deckList = deckService.getAllDecks();
                System.out.println(deckList
                        .stream()
                        .map(deckMapper::deckToDeckDto)
                        .toList());
                break;
            case "3", GET_DECK:
                String getName = askDeckNameMenu();
                DeckDto deckDto = deckMapper.deckToDeckDto(deckService.getDeckByName(getName));
                System.out.println(deckDto);
                break;
            case "4", DELETE_DECK:
                String deleteName = askDeckNameMenu();
                deckService.deleteDeckByName(deleteName);
                break;
            case "5", BACK:
                System.out.println("Назад до головного меню");
                break;
            default:
                System.err.println("Невірний інпут, спробуйте ще раз!");
        }
    }

    /**
     * Menu for creating a {@link Deck}.
     *
     * @return {@link DeckDto}.
     */
    private DeckDto createDeck() {
        boolean flag = true;
        String name = "";
        List<Card> cardList = new ArrayList<>();
        while (flag) {
            System.out.print("Як ви хочете назвати колоду? ");
            try {
                name = reader.readLine();
                fillDeck(cardList);
                flag = false;
            } catch (IOException e) {
                log.error(APP_ERROR);
            }
        }
        return DeckDto.builder()
                .name(name)
                .cardList(cardList)
                .build();
    }

    /**
     * Menu for filling {@link Deck} with {@link Card}.
     *
     * @param cardList {@link List<Card>}
     */
    private void fillDeck(List<Card> cardList) {
        boolean flag = true;
        while (flag) {
            System.out.println("Введіть ID картки, яку хочете додати в цю колоду," +
                    " або -, якщо хочете завершити: ");
            try {
                String id = reader.readLine();
                if (id.equals("-")) {
                    flag = false;
                } else {
                    if (!NumberUtils.isCreatable(id)) {
                        throw new IllegalArgumentException();
                    }
                    cardList.add(cardService.getCardById(Long.valueOf(id)));
                }
            } catch (IllegalArgumentException iae) {
                System.err.println("Ви маєете ввести число або -!");
            } catch (CardNotFoundException cnfe) {
                System.err.println("Картка з таким ID не існує!");
            } catch (IOException e) {
                log.error(APP_ERROR);
            }
        }
    }


    /**
     * Menu for asking {@link Deck} name.
     *
     * @return {@link Deck#getName()}.
     */
    public String askDeckNameMenu() {
        boolean flag = true;
        String deckName = "";

        while (flag) {
            System.out.print("Імʼя колоди: ");
            try {
                deckName = reader.readLine();
                if (StringUtils.isBlank(deckName)) {
                    throw new IllegalArgumentException();
                }
                flag = false;
            } catch (IllegalArgumentException iae) {
                System.err.println("Стрічка порожня, спробуйте ще!");
            } catch (IOException e) {
                log.error("Помилка застосунку.");
            }
        }
        return deckName;
    }

}
