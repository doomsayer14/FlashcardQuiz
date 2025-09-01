package vyesman.flashcardquiz.mapper;

import org.springframework.stereotype.Component;
import vyesman.flashcardquiz.dto.CardDto;
import vyesman.flashcardquiz.entity.Card;

/**
 * Mapper for {@link Card} in facade style.
 */
@Component
public class CardMapper {
    /**
     * Maps {@link Card} to {@link CardDto}.
     *
     * @param card to be mapped to {@link CardDto}.
     * @return {@link CardDto}.
     */
    public CardDto cardToCardDto(Card card) {
        return CardDto.builder()
                .id(card.getId())
                .question(card.getQuestion())
                .answer(card.getAnswer())
                .build();
    }
}
