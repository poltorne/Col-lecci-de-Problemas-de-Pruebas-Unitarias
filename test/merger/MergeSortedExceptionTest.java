package merger;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

class MergeSortedExceptionTest {

    private Merger merger;

    @BeforeEach
    void setUp() {
        // Inicialización
        merger = new Merger();
    }

    @Test
    void testFirstListUnsorted() {

        assertThrows(IllegalArgumentException.class,
                () -> merger.mergeSorted(
                        List.of(3, 1),
                        List.of(2, 4)
                )
        );
    }

    @Test
    void testSecondListUnsorted() {

        assertThrows(IllegalArgumentException.class,
                () -> merger.mergeSorted(
                        List.of(1, 3),
                        List.of(4, 2)
                )
        );
    }

    @Test
    void testFirstListWithDuplicates() {

        assertThrows(IllegalArgumentException.class,
                () -> merger.mergeSorted(
                        List.of(1, 1),
                        List.of(2, 3)
                )
        );
    }

    @Test
    void testSecondListWithDuplicates() {

        assertThrows(IllegalArgumentException.class,
                () -> merger.mergeSorted(
                        List.of(1, 2),
                        List.of(3, 3)
                )
        );
    }

    @Test
    void testFirstListNull() {

        assertThrows(IllegalArgumentException.class,
                () -> merger.mergeSorted(
                        null,
                        List.of(1, 2)
                )
        );
    }

    @Test
    void testSecondListNull() {

        assertThrows(IllegalArgumentException.class,
                () -> merger.mergeSorted(
                        List.of(1, 2),
                        null
                )
        );
    }
}