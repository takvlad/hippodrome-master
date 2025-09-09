import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.verify;

class HippodromeTest {

    @Test
    void whenConstructorNull() {

        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            new Hippodrome(null);
        });
        assertEquals("Horses cannot be null.", exception.getMessage());
    }

    @Test
    void wheConstructorEmpty() {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            new Hippodrome(List.of());
        });
        assertEquals("Horses cannot be empty.", exception.getMessage());

    }

    @Test
    void getHorsesTest() {
        List<Horse> horses = List.of(
                new Horse("Bucephalus1", 2.4),
                new Horse("Ace of Spades2", 2.5),
                new Horse("Zephyr3", 2.6),
                new Horse("Blaze4", 2.7),
                new Horse("Lobster5", 2.8),
                new Horse("Pegasus6", 2.9),
                new Horse("Cherry7", 3),
                new Horse("Bucephalus8", 2.4),
                new Horse("Ace of Spades9", 2.5),
                new Horse("Zephyr10", 2.6),
                new Horse("Blaze11", 2.7),
                new Horse("Lobster12", 2.8),
                new Horse("Pegasus13", 2.9),
                new Horse("Cherry14", 3),
                new Horse("Bucephalus15", 2.4),
                new Horse("Ace of Spades16", 2.5),
                new Horse("Zephyr17", 2.6),
                new Horse("Blaze18", 2.7),
                new Horse("Lobster19", 2.8),
                new Horse("Pegasus20", 2.9),
                new Horse("Cherry21", 3),
                new Horse("Bucephalus22", 2.4),
                new Horse("Ace of Spades23", 2.5),
                new Horse("Zephyr24", 2.6),
                new Horse("Blaze25", 2.7),
                new Horse("Lobster26", 2.8),
                new Horse("Pegasus27", 2.9),
                new Horse("Cherry28", 3),
                new Horse("Pegasus29", 2.9),
                new Horse("Cherry30", 3)
                );

        Hippodrome hip = new Hippodrome(horses);
        assertEquals(horses, hip.getHorses());
    }

    @Test
    void moveTest() {
        List<Horse> mockHorses = new ArrayList<>();
        for (int i = 0; i < 50; i++) {
            mockHorses.add(Mockito.mock(Horse.class));
        }

        new Hippodrome(mockHorses).move();
        mockHorses.forEach(horse -> {
            verify(horse).move();
        });


    }

    @Test
    void getWinnerTest() {
        List<Horse> horses = List.of(
                new Horse("Bucephalus1", 2.4),
                new Horse("Ace of Spades2", 2.5),
                new Horse("Zephyr3", 10.0, 10)
                );

        Hippodrome hip = new Hippodrome(horses);
        assertEquals("Zephyr3", hip.getWinner().getName());
    }
}