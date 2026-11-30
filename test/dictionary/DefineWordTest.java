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
    void testNewWord() throws NotDefinedException {

        // Activació
        dictionary.defineWord("gat", "Animal mamífer");

        // Comprovació
        assertEquals(
                List.of("Animal mamífer"),
                dictionary.getDefinitions("gat")
        );
    }
}