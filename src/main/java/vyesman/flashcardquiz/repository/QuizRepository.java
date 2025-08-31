package vyesman.flashcardquiz.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import vyesman.flashcardquiz.entity.Quiz;

/**
 * JPA repository for {@link Quiz}.
 */
@Repository
public interface QuizRepository extends JpaRepository<Quiz, Long> {
}
