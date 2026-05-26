package asteroidsfx.player;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import asteroidsfx.common.data.*;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class PlayerControlSystemTest {
    private final PlayerControlSystem sut = new PlayerControlSystem();
    private final double startRotation = 90;

    @Mock
    private IContext context;

    @Mock
    private IWorld world;

    private PlayerEntity playerEntity;
    private double startX;
    private double startY;

    @BeforeEach
    public void setUp() {
        when(context.getDisplayInfo()).thenReturn(new DisplayInfo());
        when(context.getWorld()).thenReturn(world);
        when(context.getKeys()).thenReturn(new GameKeys());

        playerEntity = new PlayerEntity(context.getDisplayInfo());
        playerEntity.setRotation(startRotation);
        startX = playerEntity.getX();
        startY = playerEntity.getY();

        when(world.getEntities(PlayerEntity.class)).thenReturn(List.of(playerEntity));
    }

    @Test
    public void testMoveUp() {
        // Arrange.

        // Act.
        context.getKeys().setKey(GameKeys.Key.UP, true);
        sut.process(context);
        context.getKeys().setKey(GameKeys.Key.UP, false);
        sut.process(context);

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
        context.getKeys().setKey(GameKeys.Key.UP, true);
        sut.process(context);
        context.getKeys().setKey(GameKeys.Key.UP, false);
        sut.process(context);

        // Assert.
        assertEquals(startX + Math.cos(Math.toRadians(rotation)), playerEntity.getX());
        assertEquals(startY + Math.sin(Math.toRadians(rotation)), playerEntity.getY());
    }

    @Test
    public void testRotateLeft() {
        // Arrange.

        // Act.
        context.getKeys().setKey(GameKeys.Key.LEFT, true);
        sut.process(context);
        context.getKeys().setKey(GameKeys.Key.LEFT, false);
        sut.process(context);

        // Assert.
        assertEquals(startRotation, playerEntity.getRotation() + 5);
    }

    @Test
    public void testRotateRight() {
        // Arrange.

        // Act.
        context.getKeys().setKey(GameKeys.Key.RIGHT, true);
        sut.process(context);
        context.getKeys().setKey(GameKeys.Key.RIGHT, false);
        sut.process(context);

        // Assert.
        assertEquals(startRotation, playerEntity.getRotation() - 5);
    }
}
