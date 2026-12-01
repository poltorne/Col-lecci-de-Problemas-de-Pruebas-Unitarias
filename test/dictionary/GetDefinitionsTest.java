package dictionary;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.List;

class GetDefinitionsTest {

    private Dictionary dictionary;

    @BeforeEach
    void setUp() {
        // Inicialització
        dictionary = new DictionaryImpl();
    }

    @Test
    void testOneDefinition() throws NotDefinedException, AlreadyDefinedException {

        // Preparació
        dictionary.defineWord("gat", "Animal mamífer");

        // Activació
        List<String> result = dictionary.getDefinitions("gat");

        // Comprovació
        assertEquals(List.of("Animal mamífer"), result);
    }

    @Test
    void testMultipleDefinitions() throws NotDefinedException, AlreadyDefinedException {

        // Preparació
        dictionary.defineWord("gat", "Animal mamífer");
        dictionary.defineWord("gat", "Animal domèstic");

        // Activació
        List<String> result = dictionary.getDefinitions("gat");

        // Comprovació
        assertEquals(
                List.of("Animal mamífer", "Animal domèstic"),
                result
        );
    }

    @Test
    void testWordNotDefined() throws AlreadyDefinedException {

        // Preparació
        dictionary.defineWord("gat", "Animal mamífer");

        // Activació i comprovació
        assertThrows(NotDefinedException.class,
                () -> dictionary.getDefinitions("gos"));
    }

    @Test
    void testEmptyDictionary() {

        // Activació i comprovació
        assertThrows(NotDefinedException.class,
                () -> dictionary.getDefinitions("gat"));
    }
}