package vyesman.flashcardquiz.mapper;

import org.springframework.stereotype.Component;
import vyesman.flashcardquiz.dto.DeckDto;
import vyesman.flashcardquiz.entity.Deck;

/**
 * Mapper for {@link Deck} in facade style.
 */
@Component
public class DeckMapper {
    /**
     * Maps {@link Deck} to {@link DeckDto}.
     *
     * @param deck to be mapped to {@link DeckDto}.
     * @return {@link DeckDto}.
     */
    public DeckDto deckToDeckDto(Deck deck) {
        return DeckDto.builder()
                .id(deck.getId())
                .name(deck.getName())
                .cardList(deck.getCardList())
                .build();
    }
}
