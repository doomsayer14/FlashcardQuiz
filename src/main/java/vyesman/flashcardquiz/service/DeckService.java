package vyesman.flashcardquiz.service;

import vyesman.flashcardquiz.entity.Deck;

/**
 * Business logic layer for {@link Deck}.
 */
public interface DeckService {

    /**
     * Finds {@link Deck} by name.
     * @param name name of {@link Deck} to be found.
     * @return {@link Deck} with the specified name.
     * @throws vyesman.flashcardquiz.exception.DeckNotFoundException if {@link Deck} with
     * this name doesn't exist.
     */
    Deck getDeckByName(String name);

}
