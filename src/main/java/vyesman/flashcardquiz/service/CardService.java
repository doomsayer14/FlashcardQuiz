package vyesman.flashcardquiz.service;

import vyesman.flashcardquiz.dto.CardDto;
import vyesman.flashcardquiz.entity.Card;

import java.util.List;

/**
 * Business logic layer for {@link Card}.
 */
public interface CardService {
    /**
     * Creates new {@link Card}.
     * @param cardDto card to be saved.
     */
    void createCard(CardDto cardDto);

    /**
     * Finds {@link Card} by id.
     * @param cardId id of the {@link Card} to be found.
     * @return {@link Card} with the specified id.
     */
    Card getCardById(Long cardId);

    /**
     * Finds all {@link Card} from the specified {@link vyesman.flashcardquiz.entity.Deck} name.
     * @return list of cards.
     */
    List<Card> getAllCardsFromDeck(String deckName);

    /**
     * Updates {@link Card} from DTO. If question contains only "?" then the question will not be
     * updated. If answer contains only "-" then the answer will not be updated.
     * @param updatedCardDto card to be updated.
     */
    void updateCard(CardDto updatedCardDto);
}
