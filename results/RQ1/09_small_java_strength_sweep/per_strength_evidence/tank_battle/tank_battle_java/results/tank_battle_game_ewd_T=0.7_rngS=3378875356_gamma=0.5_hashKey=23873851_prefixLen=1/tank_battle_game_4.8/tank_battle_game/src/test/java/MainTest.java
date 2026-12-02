import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrowsExactly;

import org.junit.jupiter.api.Test;

class MainTest {

    @Test
    void testMainEntry() {
        // Construct the entrypoint behavior. Then creates a fresh Arena.
        Main.main(new String[]{});
        Main.Arena arena = new Main.Arena();

        // Validate that a new arena has no winner (id -1) and exactly two tanks.
        assertEquals(arena.getWinnerId(), -1);
        assertEquals(2, arena.getTanks().size());

        // Additional checks on tanks' default properties
        Main.Tank tank1 = arena.getTanks().get(0);
        Main.Tank tank2 = arena.getTanks().get(1);
        assertEquals(1, tank1.getId());
        assertEquals(5, tank2.getId());

        // Check positions and directions after initialization
        assertEquals(1, tank1.getX());
        assertEquals(1, tank1.getY());
        assertEquals(Main.Direction.EAST, tank1.getDirection());
        
        assertEquals(5, tank2.getX());
        assertEquals(1, tank2.getY());
        assertEquals(Main.Direction.WEST, tank2.getDirection());
    }

    @Test
    void testMovementObstacleBlocking() {
        // Creates a new arena and resets to a deterministic default.
        Main.Arena arena = new Main.Arena();

        // Reset to ensure starting state is correct.
        arena.reset();

        // Rotate tank 1 to south and then move forward.
        arena.turnRight(1);
        arena.moveForward(1);

        // Verify the tank's position is unchanged because the move was into an obstacle.
        Main.Tank tank1 = arena.getTanks().get(0);
        assertEquals(1, tank1.getX(), "Unexpected x-coordinate for tank 1");
        assertEquals(1, tank1.getY(), "Unexpected y-coordinate for tank 1");
    }

    @Test
    void testProjectileHitAndWinner() {
        // Creates and resets the Arena.
        Main.Arena arena = new Main.Arena();

        // Reset to ensure starting state is correct.
        arena.reset();

        // Tank 1 fires at tank 2.
        arena.fire(1);
        // Advance the tick 3 times.
        arena.tick();
        arena.tick();
        arena.tick();

        // Check state after the first projectile impact.
        Main.Tank tank2 = arena.getTanks().get(1);
        assertEquals(1, tank2.getHealth(), "Unexpected health for tank 2 after the first hit.");
        assertEquals(0, arena.getProjectiles().size(), "Unexpected number of projectiles remaining after the tick.");

        // Tank 1 fires at tank 2 again and advance ticks.
        arena.fire(1);
        arena.tick();
        arena.tick();
        arena.tick();

        // Verify the final state.
        tank2 = arena.getTanks().get(1);
        assertEquals(false, tank2.isAlive(), "Unexpected 'isAlive' status for tank 2.");
        assertEquals(2, arena.getProjectiles().size(), "Unexpected number of projectiles remaining after the final hits.");
    }

    @Test
    void testInvalidTankIdOperations() {
        // Creates and resets the Arena.
        Main.Arena arena = new Main.Arena();

        // Reset to ensure starting state is correct.
        arena.reset();

        // Attempt to perform operations on invalid tank ids
        Exception e1 = assertThrowsExactly(IllegalArgumentException.class, () -> arena.turnRight(-1));
        Exception e2 = assertThrowsExactly(IllegalArgumentException.class, () -> arena.turnLeft(-1));
        Exception e3 = assertThrowsExactly(IllegalArgumentException.class, () -> arena.moveForward(5));
        Exception e4 = assertThrowsExactly(IllegalArgumentException.class, () -> arena.fire(5));
        Exception e5 = assertThrowsExactly(IllegalArgumentException.class, () -> arena.moveForward(2));
        Exception e6 = assertThrowsExactly(IllegalArgumentException.class, () -> arena.turnRight(Integer.MAX_VALUE));
        Exception e7 = assertThrowsExactly(IllegalArgumentException.class, () -> arena.turnLeft(Integer.MIN_VALUE));
        Exception e8 = assertThrowsExactly(IllegalArgumentException.class, () -> arena.fire(Integer.MAX_VALUE));
        Exception e9 = assertThrowsExactly(IllegalArgumentException.class, () -> arena.fire(Integer.MIN_VALUE));
        Exception e10 = assertThrowsExactly(IllegalArgumentException.class, () -> arena.moveForward(Integer.MAX_VALUE));
        Exception e11 = assertThrowsExactly(IllegalArgumentException.class, () -> arena.moveForward(Integer.MIN_VALUE));

        // Verify exceptions are properly handled and indicate illegal operation.
        assertEquals(e1.getMessage(), "Invalid tank id.");
        assertEquals(e2.getMessage(), "Invalid tank id.");
        assertEquals(e3.getMessage(), "Invalid tank id.");
        assertEquals(e4.getMessage(), "Invalid tank id.");
        assertEquals(e5.getMessage(), "Invalid tank id.");
        assertEquals(e6.getMessage(), "Invalid tank id.");
        assertEquals(e7.getMessage(), "Invalid tank id.");
        assertEquals(e8.getMessage(), "Invalid tank id.");
        assertEquals(e9.getMessage(), "Invalid tank id.");
        assertEquals(e10.getMessage(), "Invalid tank id.");
        assertEquals(e11.getMessage(), "Invalid tank id.");
    }

}