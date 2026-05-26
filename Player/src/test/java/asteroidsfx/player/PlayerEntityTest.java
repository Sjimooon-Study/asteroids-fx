package asteroidsfx.player;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.api.Test;

import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import asteroidsfx.common.data.DisplayInfo;
import asteroidsfx.common.data.IContext;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class PlayerEntityTest {
    @Mock
    private IContext context;

    private static PlayerEntity sut;

    @BeforeEach
    void setUp() {
        when(context.getDisplayInfo()).thenReturn(new DisplayInfo());

        sut = new PlayerEntity(context.getDisplayInfo());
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
