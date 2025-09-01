package vyesman.flashcardquiz.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import vyesman.flashcardquiz.entity.Deck;

import java.util.Optional;

/**
 * JPA repository for {@link Deck}.
 */
@Repository
public interface DeckRepository extends JpaRepository<Deck, Long> {
    Optional<Deck> findByName(String name);
    Deck deleteDeckByName(String name);
}
