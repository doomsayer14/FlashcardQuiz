package vyesman.flashcardquiz.service.impl;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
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
        Card card = getCardById(updatedCardDto.getId());
        if (!StringUtils.isBlank(updatedCardDto.getQuestion()) ||
                !updatedCardDto.getQuestion().equals("?")) {
            card.setQuestion(updatedCardDto.getQuestion());
        }
        if (!StringUtils.isBlank(updatedCardDto.getQuestion()) ||
                !updatedCardDto.getQuestion().equals("-")) {
            card.setAnswer(updatedCardDto.getAnswer());
        }
        log.info("Creating card: {}", card);
        cardRepository.save(card);
    }

    @Override
    public void deleteCard(Long cardId) {
        log.info("Deleting card by id: {}", cardId);
        cardRepository.deleteById(cardId);
    }

}
