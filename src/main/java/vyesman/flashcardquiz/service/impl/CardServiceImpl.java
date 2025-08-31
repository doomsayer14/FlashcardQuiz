package vyesman.flashcardquiz.service.impl;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import vyesman.flashcardquiz.dto.CardDto;
import vyesman.flashcardquiz.entity.Card;
import vyesman.flashcardquiz.entity.Deck;
import vyesman.flashcardquiz.exception.CardNotFoundException;
import vyesman.flashcardquiz.repository.CardRepository;
import vyesman.flashcardquiz.service.CardService;
import vyesman.flashcardquiz.service.DeckService;

import java.util.List;

/**
 * Implementation for {@link CardService}.
 */
@Slf4j
@AllArgsConstructor
@Service
public class CardServiceImpl implements CardService {

    private final CardRepository cardRepository;
    private final DeckService deckService;

    @Override
    public void createCard(CardDto cardDto) {
        Card card = Card.builder().
                question(cardDto.getQuestion())
                .answer(cardDto.getAnswer())
                .build();
        log.info("Creating card: {}", card);
        cardRepository.save(card);
    }

    @Override
    public Card getCardById(Long cardId) {
        return cardRepository.findById(cardId).orElseThrow(() ->
                new CardNotFoundException("Колода з таким ID не знайдена!"));
    }

    @Override
    public List<Card> getAllCardsFromDeck(String deckName) {
        Deck deck = deckService.getDeckByName(deckName);
        return deck.getCardList();
    }

    @Override
    public void updateCard(CardDto updatedCardDto) {

        if ()
    }

}
