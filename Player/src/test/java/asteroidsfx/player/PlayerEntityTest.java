package asteroidsfx.player;

import org.junit.jupiter.api.Test;

import asteroidsfx.common.data.GameData;

import static org.junit.jupiter.api.Assertions.*;

public class PlayerEntityTest {
    GameData gameData = new GameData();
    PlayerEntity sut = new PlayerEntity(gameData);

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
