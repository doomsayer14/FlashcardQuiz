package vyesman.flashcardquiz.controller.console;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Repository;
import vyesman.flashcardquiz.exception.DeckNotFoundException;
import vyesman.flashcardquiz.service.DeckService;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

@Slf4j
@AllArgsConstructor
@Repository
public class DeckController {

    private final DeckService deckService;

    public final BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));

    public String askDeckNameMenu() {
        boolean flag = true;
        String deckName = "";

        while (flag) {
            System.out.print("Імʼя колоди: ");
            try {
                deckName = reader.readLine();
                if (StringUtils.isBlank(deckName)) {
                    throw new IllegalArgumentException();
                }
                flag = false;
            } catch (IllegalArgumentException iae) {
                System.err.println("Стрічка порожня, спробуйте ще!");
            } catch (DeckNotFoundException dnfe) {
                System.err.println("Імʼя колоди " + deckName + "не існує, спробуйте ще!");
            } catch (IOException e) {
                log.error("Помилка застосунку.");
            }
        }
        return deckName;
    }

}
