package vyesman.flashcardquiz;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import vyesman.flashcardquiz.controller.console.MenuController;

/**
 * Entry point.
 */
@Setter
@SpringBootApplication
public class FlashcardQuizApplication implements CommandLineRunner {

    /**
     * The flag for a while loop.
     */
    @Getter
    @Setter
    public static boolean flag = true;

    private final MenuController menuController;

    public FlashcardQuizApplication(MenuController menuController) {
        this.menuController = menuController;

    }

    public static void main(String[] args) {
        SpringApplication.run(FlashcardQuizApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        System.out.println("Вітаю у Flashcard Quiz застосунку!" + System.lineSeparator());
        while (FlashcardQuizApplication.isFlag()) {
            menuController.showMainMenu();
        }
    }
}
