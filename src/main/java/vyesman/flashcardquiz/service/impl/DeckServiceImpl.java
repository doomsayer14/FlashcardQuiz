package vyesman.flashcardquiz.service.impl;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import vyesman.flashcardquiz.dto.DeckDto;
import vyesman.flashcardquiz.entity.Deck;
import vyesman.flashcardquiz.exception.DeckNotFoundException;
import vyesman.flashcardquiz.repository.DeckRepository;
import vyesman.flashcardquiz.service.DeckService;

import java.util.List;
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
    public void createDeck(DeckDto newDeckDto) {
        Deck deck = Deck.builder()
                .id(newDeckDto.getId())
                .name(newDeckDto.getName())
                .cardList(newDeckDto.getCardList())
                .build();
        log.info("Creating deck: {}", deck);
        deckRepository.save(deck);
    }

    @Override
    public Deck getDeckByName(String name) {
        return deckRepository.findByName(name).orElseThrow(
                () -> new DeckNotFoundException("Колода з таким імʼям не знайдена!"));
    }

    @Override
    public List<Deck> getAllDecks() {
        return deckRepository.findAll();
    }

    @Override
    public void deleteDeckByName(String deleteName) {
        log.info("Deleting deck by name: {}", deleteName);
        deckRepository.deleteDeckByName(deleteName);
    }
}
