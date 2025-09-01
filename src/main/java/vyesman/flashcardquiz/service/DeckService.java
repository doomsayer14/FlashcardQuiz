package vyesman.flashcardquiz.service;

import vyesman.flashcardquiz.dto.DeckDto;
import vyesman.flashcardquiz.entity.Deck;

import java.util.List;

/**
 * Business logic layer for {@link Deck}.
 */
public interface DeckService {

    /**
     * Creates new {@link Deck}.
     * @param newDeckDto {@link DeckDto} to be saved.
     */
    void createDeck(DeckDto newDeckDto);

    /**
     * Finds {@link Deck} by name.
     * @param name name of {@link Deck} to be found.
     * @return {@link Deck} with the specified name.
     * @throws vyesman.flashcardquiz.exception.DeckNotFoundException if {@link Deck} with
     * this name doesn't exist.
     */
    Deck getDeckByName(String name);

    /**
     * Find all the {@link Deck} from db.
     * @return {@link List<Deck>}.
     */
    List<Deck> getAllDecks();

    /**
     * Deletes {@link Deck} by name.
     * @param deleteName name of the {@link Deck} to be deleted.
     */
    void deleteDeckByName(String deleteName);
}
