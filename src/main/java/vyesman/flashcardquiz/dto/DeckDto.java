package vyesman.flashcardquiz.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import vyesman.flashcardquiz.entity.Card;

import java.util.ArrayList;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DeckDto {
    private Long id;
    private String name;
    private List<Card> cardList = new ArrayList<>();
}
