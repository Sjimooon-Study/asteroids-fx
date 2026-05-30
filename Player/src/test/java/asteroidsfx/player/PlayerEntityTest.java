package asteroidsfx.player;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.api.Test;

import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
public class PlayerEntityTest {
    private static PlayerEntity sut;

    @BeforeEach
    void setUp() {
        sut = new PlayerEntity();
    }

    @Test
    public void testSetCoordinates() {
        // Arrange.
        double expectedX = 3;
        double expectedY = 8;
        sut.setX(0);
        sut.setY(0);

        // Act.
        sut.setX(expectedX);
        sut.setY(expectedY);
        
        // Assert.
        assertEquals(expectedX, sut.getX());
        assertEquals(expectedY, sut.getY());
    }
}
