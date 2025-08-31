package vyesman.flashcardquiz.controller.console;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Repository;
import vyesman.flashcardquiz.service.QuizService;

@Slf4j
@AllArgsConstructor
@Repository
public class QuizController {

    private final QuizService quizService;
}
