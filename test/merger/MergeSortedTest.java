package merger;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

class MergeSortedTest {

    private Merger merger;

    @BeforeEach
    void setUp() {
        // Inicialización
        merger = new Merger();
    }

    @Test
    void testDifferentLists() {

        // Activación
        List<Integer> result = merger.mergeSorted(
                List.of(1, 3),
                List.of(2, 4)
        );

        // Comprobación
        assertEquals(List.of(1, 2, 3, 4), result);
    }

    @Test
    void testCommonElements() {

        List<Integer> result = merger.mergeSorted(
                List.of(1, 2),
                List.of(2, 3)
        );

        assertEquals(List.of(1, 2, 3), result);
    }

    @Test
    void testIdenticalLists() {

        List<Integer> result = merger.mergeSorted(
                List.of(1, 2),
                List.of(1, 2)
        );

        assertEquals(List.of(1, 2), result);
    }

    @Test
    void testFirstListEmpty() {

        List<Integer> result = merger.mergeSorted(
                List.of(),
                List.of(1, 2)
        );

        assertEquals(List.of(1, 2), result);
    }

    @Test
    void testSecondListEmpty() {

        List<Integer> result = merger.mergeSorted(
                List.of(1, 2),
                List.of()
        );

        assertEquals(List.of(1, 2), result);
    }

    @Test
    void testBothListsEmpty() {

        List<Integer> result = merger.mergeSorted(
                List.of(),
                List.of()
        );

        assertEquals(List.of(), result);
    }

    @Test
    void testNegativeNumbers() {

        List<Integer> result = merger.mergeSorted(
                List.of(-3, 0),
                List.of(-2, 4)
        );

        assertEquals(List.of(-3, -2, 0, 4), result);
    }
}