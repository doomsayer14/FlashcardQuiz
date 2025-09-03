package vyesman.flashcardquiz.repository;

import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.annotation.PostConstruct;
import lombok.SneakyThrows;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Repository;
import vyesman.flashcardquiz.entity.Deck;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Collections;
import java.util.List;

/**
 * Repository class for storing {{@link Deck}} in JSON file.
 */
@Slf4j
@Repository
public class DeckJsonRepository {

    /**
     * Path to JSON file.
     */
    @Value("${jsondb.path.deck}")
    private String jsonPath;
    private final String appPath = System.getProperty("user.dir");
    private Path filePath;

    private final ObjectMapper objectMapper;

    public DeckJsonRepository(ObjectMapper objectMapper) {
        this.objectMapper = objectMapper;
    }

    /**
     * I want to create jsonDB before the app is ready to work.
     */
    @SneakyThrows
    @PostConstruct
    public void init() {
        Path dirPath = Path.of(appPath, jsonPath);
        Files.createDirectories(dirPath);
        filePath = dirPath.resolve("deckDB.json");

        if (Files.notExists(filePath)) {
            Files.createFile(filePath);
            Files.writeString(filePath, "[]");
            log.info("Creating new deckDB.json: {}", filePath.toAbsolutePath());
        } else {
            log.info("Using existing deckDB.json: {}", filePath.toAbsolutePath());
        }
    }

    /**
     * Saves deck into JSON file.
     * @param deck {@link Deck} to be saved.
     */
    public void save(Deck deck) {
        List<Deck> deckList = loadAll();

    }

    @SneakyThrows
    private List<Deck> loadAll() {
        String jsonDb = Files.readString(filePath);
        if (StringUtils.isBlank(jsonDb)) {
            return Collections.emptyList();
        }
        return objectMapper.readValue(jsonDb,
                objectMapper.getTypeFactory().constructCollectionType(List.class, Deck.class));
    }

    /**
     * Finds {@link Deck} by name in JSON file.
     * @param name name of {@link Deck} to be found.
     * @return {@link Deck} with the specified name.
     */
    public Deck findDeckByName(String name) {

        return new Deck();
    }
}
