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
    private final double startX = 10;
    private final double startY = 10;

    @Mock
    private IContext context;

    @Mock
    private IWorld world;

    private PlayerEntity playerEntity;

    @BeforeEach
    public void setUp() {
        when(context.getDisplayInfo()).thenReturn(new DisplayInfo());
        when(context.getWorld()).thenReturn(world);
        when(context.getKeys()).thenReturn(new GameKeys());

        playerEntity = new PlayerEntity();
        playerEntity.setRotation(startRotation);
        playerEntity.setX(startX);
        playerEntity.setY(startY);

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
        assertEquals(startX, playerEntity.getX(), 0.001);
        assertEquals(startY + getActualMovement(1), playerEntity.getY(), 0.001);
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
        var expectedX = startX + getActualMovement(Math.cos(Math.toRadians(rotation)));
        var expectedY = startY + getActualMovement(Math.sin(Math.toRadians(rotation)));
        var actualX = playerEntity.getX();
        var actualY = playerEntity.getY();
        assertEquals(expectedX, actualX, 0.001);
        assertEquals(expectedY, actualY, 0.001);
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

    /**
     * Get movement from still for a single processing cycle.
     * @param standardMovement Movement in unit circle.
     * @return Actual movement for one dimension.
     */
    private double getActualMovement(double standardMovement) {
        return standardMovement * 0.1;
    }
}
