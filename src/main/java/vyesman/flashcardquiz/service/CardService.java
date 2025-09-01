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
     * @param cardDto {@link CardDto} to be saved.
     */
    void createCard(CardDto cardDto);

    /**
     * Finds {@link Card} by id.
     * @param cardId id of the {@link Card} to be found.
     * @return {@link Card} with the specified id.
     * @throws vyesman.flashcardquiz.exception.CardNotFoundException if {@link Card} with this id
     * doesn't exist.
     */
    Card getCardById(Long cardId);

    /**
     * Finds all {@link Card} from the specified {@link vyesman.flashcardquiz.entity.Deck} name.
     * @return {@link List<Card>}.
     */
    List<Card> getAllCardsFromDeck(String deckName);

    /**
     * Updates {@link Card} from DTO. If question contains only "?" then the question will not be
     * updated. If answer contains only "-" then the answer will not be updated.
     * @param updatedCardDto {@link CardDto} to be updated.
     */
    void updateCard(CardDto updatedCardDto);

    /**
     * Deletes {@link Card} by ID.
     * @param cardId id of the {@link Card} to be deleted.
     */
    void deleteCard(Long cardId);
}
