package asteroidsfx.player;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import asteroidsfx.common.data.GameData;
import asteroidsfx.common.data.GameKeys;
import asteroidsfx.common.data.World;

import static org.junit.jupiter.api.Assertions.*;

public class PlayerControlSystemTest {
    GameData gameData = new GameData();
    private World world = new World();
    PlayerEntity playerEntity = new PlayerEntity(gameData);
    PlayerControlSystem sut = new PlayerControlSystem();

    private final double startX = playerEntity.getX();
    private final double startY = playerEntity.getY();
    private final double startRotation = 90;

    @BeforeEach
    public void setUp() {
        world.addEntity(playerEntity);

        playerEntity.setX(startX);
        playerEntity.setY(startY);
        playerEntity.setRotation(startRotation);
    }

    @Test
    public void testMoveUp() {
        // Arrange.

        // Act.
        gameData.getKeys().setKey(GameKeys.UP, true);
        sut.process(gameData, world);
        gameData.getKeys().setKey(GameKeys.UP, false);
        sut.process(gameData, world);

        // Assert.
        assertEquals(startX, playerEntity.getX());
        assertEquals(startY + 1, playerEntity.getY());
    }

    @ParameterizedTest
    @ValueSource(doubles = {0, 0.1, 3, 39, 38.111, 45, 90, 230.3, 360, 999.9})
    public void testMoveDiagonal(double rotation) {
        // Arrange.
        playerEntity.setRotation(rotation);

        // Act.
        gameData.getKeys().setKey(GameKeys.UP, true);
        sut.process(gameData, world);
        gameData.getKeys().setKey(GameKeys.UP, false);
        sut.process(gameData, world);

        // Assert.
        assertEquals(startX + Math.cos(Math.toRadians(rotation)), playerEntity.getX());
        assertEquals(startY + Math.sin(Math.toRadians(rotation)), playerEntity.getY());
    }

    @Test
    public void testRotateLeft() {
        // Arrange.

        // Act.
        gameData.getKeys().setKey(GameKeys.LEFT, true);
        sut.process(gameData, world);
        gameData.getKeys().setKey(GameKeys.LEFT, false);
        sut.process(gameData, world);

        // Assert.
        assertEquals(startRotation, playerEntity.getRotation() + 5);
    }

    @Test
    public void testRotateRight() {
        // Arrange.

        // Act.
        gameData.getKeys().setKey(GameKeys.RIGHT, true);
        sut.process(gameData, world);
        gameData.getKeys().setKey(GameKeys.RIGHT, false);
        sut.process(gameData, world);

        // Assert.
        assertEquals(startRotation, playerEntity.getRotation() - 5);
    }
}
