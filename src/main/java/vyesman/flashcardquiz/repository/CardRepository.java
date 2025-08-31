package vyesman.flashcardquiz.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import vyesman.flashcardquiz.entity.Card;

/**
 * JPA repository for {@link Card}.
 */
@Repository
public interface CardRepository extends JpaRepository<Card, Long> {
}
