import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;
import org.mockito.MockedStatic;
import org.mockito.Mockito;

import static org.junit.jupiter.api.Assertions.*;

class HorseTest {

    @Test
    void testConstructorThrowsExceptionWhenModelIsNull() {
        Throwable exception = assertThrows(IllegalArgumentException.class, () -> {
            new Horse(null, 100, 0);
        });

        assertEquals("Name cannot be null.", exception.getMessage());
    }

    @ParameterizedTest
    @ValueSource(strings = {"", "   ", "\t", "\n", "\t   \t"})
    void testConstructorThrowsExceptionWhenModelIsBlank(String ivalidName) {
        Throwable exception = assertThrows(IllegalArgumentException.class, () -> {
           new Horse(ivalidName, 100, 0);
        });

        assertEquals("Name cannot be blank.", exception.getMessage());
    }

    @Test
    void testConstructorThrowsExceptionWhenSpeedIsNegative() {
        Throwable exception = assertThrows(IllegalArgumentException.class, () -> {
            new Horse("Horse", 100, -10);
        });

        assertEquals("Distance cannot be negative.", exception.getMessage());
    }

    @Test
    void testGetName() {
        Horse horse = new Horse("Arkle", 40,0);
        assertEquals("Arkle", horse.getName());
    }

    @Test
    void testGetSpeed() {
        Horse horse = new Horse("Arkle", 10,0);
        assertEquals(10, horse.getSpeed());
    }

    @Test
    void testGetDistance() {
        Horse horse = new Horse("Arkle", 10,0);
        assertEquals(0, horse.getDistance());
    }

    @Test
    void testMoveCallsGetRandomDouble() {
        try( MockedStatic<Horse> utilites = Mockito.mockStatic(Horse.class)) {
            Horse horse = new Horse("Arkle", 10, 0);
            horse.move();
            utilites.verify(() -> Horse.getRandomDouble(0.2,0.9));
        }
    }

    @ParameterizedTest
    @CsvSource({
            "0.2, 20.0",
            "0.5, 50.0",
            "0.9, 90.0",
    })

    void testMoveCalculatesDistanceCorrectly(double fakeRandomValue, double expectedMileage) {

        try(MockedStatic<Horse> utilites = Mockito.mockStatic(Horse.class)) {
            utilites.when(()-> Horse.getRandomDouble(0.2,0.9)).thenReturn(fakeRandomValue);
            Horse horse = new Horse("Arkle", 100, 0);
            horse.move();
           assertEquals(expectedMileage, horse.getDistance());
        }
    }

}