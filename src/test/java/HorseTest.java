import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;
import org.mockito.MockedStatic;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mockStatic;

class HorseTest {

    @Test
    void constructorThrowWhenNameIsNull () {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            new Horse(null, 10.0,0);
                });
        assertEquals("Name cannot be null.", exception.getMessage());
    }

    @ParameterizedTest
    @ValueSource(strings = {"", "  ", "\t", "\n"})
    void constructorThrowWhenNameIsBlank (String a) {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            new Horse(a, 10.0,0);
        });
        assertEquals("Name cannot be blank.", exception.getMessage());
    }

    @Test
    void constructorThrowWhenSpeedIsNegative () {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            new Horse("Ocel", -1.0,0);
        });
        assertEquals("Speed cannot be negative.", exception.getMessage());
    }

    @Test
    void constructorThrowWhenDistanceIsNegative () {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            new Horse("Ocel", 1.0,-1.0);
        });
        assertEquals("Distance cannot be negative.", exception.getMessage());
    }

    @Test
    void getNameTest() {
        Horse example = new Horse("Ocel", 1.0,0);
        String result = example.getName();
        assertEquals("Ocel", result);
    }

    @Test
    void getSpeedTest() {
        Horse example = new Horse("Ocel", 1.0,0);
        Double result = example.getSpeed();
        assertEquals(1.0, result);
    }

   @Test
    void getDistanceTest3Parameters() {
        Horse example = new Horse("Ocel", 1.0,1.0);
        Double result = example.getDistance();
        assertEquals(1.0, result);
    }

    @Test
    void getDistanceTest2Parameters() {
        Horse example = new Horse("Ocel", 1.0);
        Double result = example.getDistance();
        assertEquals(0, result);
    }

    @Test
    void moveShouldCallCorrectGetRandomParameters() {
        Horse horse = new Horse("Dave", 1, 1);
        try (MockedStatic<Horse> mockedStatic = mockStatic(Horse.class)) {
            mockedStatic.when(() -> Horse.getRandomDouble(0.2, 0.9)).thenReturn(0.5);
            horse.move();

            mockedStatic.verify(() -> Horse.getRandomDouble(0.2, 0.9));
        }
    }

    @ParameterizedTest
    @ValueSource (doubles = {0.3, 0.5, 0.8})
    void moveShouldCalculateDistanceCorrect(double mockRandomValue) {
        double initialSpeed = 10.0;
        double initialDistance = 11.9;
        Horse horse = new Horse("Dave", initialSpeed, initialDistance);

        try (MockedStatic<Horse> mockedStatic = mockStatic(Horse.class)) {
            mockedStatic.when(() -> Horse.getRandomDouble(0.2, 0.9)).thenReturn(mockRandomValue);
            horse.move();

            double expectDistance = initialDistance + initialSpeed * mockRandomValue;
            assertEquals(expectDistance, horse.getDistance());
        }
    }
}