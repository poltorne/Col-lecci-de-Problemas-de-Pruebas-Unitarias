package dictionary;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.List;

class DefineWordTest {

    private Dictionary dictionary;

    @BeforeEach
    void setUp() {
        dictionary = new DictionaryImpl();
    }

    @Test
    void testNewWord() throws NotDefinedException, AlreadyDefinedException {

        // Activació
        dictionary.defineWord("gat", "Animal mamífer");

        // Comprovació
        assertEquals(
                List.of("Animal mamífer"),
                dictionary.getDefinitions("gat")
        );
    }

    @Test
    void testNewDefinitionForExistingWord() throws NotDefinedException, AlreadyDefinedException {

        // Preparació
        dictionary.defineWord("gat", "Animal mamífer");

        // Activació
        dictionary.defineWord("gat", "Animal domèstic");

        // Comprovació
        assertEquals(
                List.of("Animal mamífer", "Animal domèstic"),
                dictionary.getDefinitions("gat")
        );
    }

    @Test
    void testSameDefinitionForDifferentWords() throws NotDefinedException, AlreadyDefinedException {

        // Activació
        dictionary.defineWord("gat", "Animal domèstic");
        dictionary.defineWord("gos", "Animal domèstic");

        // Comprovació
        assertEquals(List.of("Animal domèstic"), dictionary.getDefinitions("gat"));
        assertEquals(List.of("Animal domèstic"), dictionary.getDefinitions("gos"));
    }

    @Test
    void testRepeatedDefinition() throws AlreadyDefinedException {

        // Preparació
        dictionary.defineWord("gat", "Animal mamífer");

        // Activació i comprovació
        assertThrows(AlreadyDefinedException.class,
                () -> dictionary.defineWord("gat", "Animal mamífer"));
    }

    @Test
    void testRepeatedDefinitionIsNotAdded() throws NotDefinedException, AlreadyDefinedException {

        // Preparació
        dictionary.defineWord("gat", "Animal mamífer");

        // Activació
        assertThrows(AlreadyDefinedException.class,
                () -> dictionary.defineWord("gat", "Animal mamífer"));

        // Comprovació
        assertEquals(List.of("Animal mamífer"), dictionary.getDefinitions("gat"));
    }
}
