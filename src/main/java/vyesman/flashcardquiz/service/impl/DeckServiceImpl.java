package vyesman.flashcardquiz.service.impl;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import vyesman.flashcardquiz.entity.Deck;
import vyesman.flashcardquiz.exception.DeckNotFoundException;
import vyesman.flashcardquiz.repository.DeckRepository;
import vyesman.flashcardquiz.service.DeckService;

import java.util.Optional;

/**
 * Business logic implementation layer for {@link DeckService}.
 */
@Slf4j
@AllArgsConstructor
@Service
public class DeckServiceImpl implements DeckService {

    private final DeckRepository deckRepository;

    @Override
    public Deck getDeckByName(String name) {
        return deckRepository.findByName(name).orElseThrow(
                () -> new DeckNotFoundException("Колода з таким імʼям не знайдена!"));
    }
}
