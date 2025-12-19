import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class HippodromeTest {

    @Test
    void testConstructorThrowsExceptionWhenModelIsNull() {
        Throwable exception = assertThrows(IllegalArgumentException.class, () -> {
            Hippodrome hippodrome = new Hippodrome(null);
        });

        assertEquals("Horses cannot be null.", exception.getMessage());
    }

    @Test
    void testConstructorThrowsExceptionWhenModelIsEmpti() {
        Throwable exception = assertThrows(IllegalArgumentException.class, () -> {
            Hippodrome hippodrome = new Hippodrome(new ArrayList<>());
        });
        assertEquals("Horses cannot be empty.", exception.getMessage());
    }

    @Test
    void testGetHorse() {
        List<Horse> horses = new ArrayList<>();
        for (int i = 0; i < 30; i++) {
            horses.add(new Horse("Arkle" + i, i, i));
        }
        Hippodrome hippodrome = new Hippodrome(horses);
        assertEquals(horses, hippodrome.getHorses());
    }

    @Test
    void testGetMove() {
        List<Horse> horses = new ArrayList<>();
        for (int i = 0; i < 50; i++) {
            horses.add(Mockito.mock(Horse.class));
        }
        Hippodrome hippodrome = new Hippodrome(horses);
        hippodrome.move();
        for (Horse horse : horses) {
            Mockito.verify(horse).move();
        }
    }

    @Test
    void testWinner() {
        Horse horse1 = new Horse("Bucephalus", 1, 1);
        Horse horse2 = new Horse("Ace of Spades", 1, 2);
        Horse horse3 = new Horse("Zephyr", 1, 3);
        Horse horse4 = new Horse("Blaze", 1, 4);
        Horse horse5 = new Horse("Lobster", 1, 2);

        Hippodrome hippodrome = new Hippodrome(List.of(horse1, horse2, horse3, horse4, horse5));

        assertSame(horse4, hippodrome.getWinner());
    }
}