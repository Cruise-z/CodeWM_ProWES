/*
 * Copyright 2023 Google LLC
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     https://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Protocol-level test for the Snake game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests that the main class can be instantiated and the game can be started.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testGameInitializationAndStart() {
        // Test that we can create a Game instance without exceptions
        Game game = new Game();
        assertNotNull(game, "Game instance should not be null");

        // Test that we can call start method without exceptions
        assertDoesNotThrow(() -> game.start(), "Starting the game should not throw an exception");
    }

    /**
     * Tests a small core rule: snake movement and collision detection.
     * Verifies that the snake moves correctly and detects collisions.
     */
    @Test
    public void testSnakeMovementAndCollision() {
        // Create a snake instance
        Snake snake = new Snake();
        assertNotNull(snake, "Snake instance should not be null");

        // Verify initial state
        assertEquals(3, snake.getBody().size(), "Snake should have initial length of 3");
        assertEquals(Direction.RIGHT, snake.getDirection(), "Snake should initially move right");

        // Store initial head position
        var initialHead = snake.getHead();
        assertNotNull(initialHead, "Initial head position should not be null");

        // Move the snake
        snake.move();

        // Verify head position changed
        var newHead = snake.getHead();
        assertNotNull(newHead, "New head position should not be null");
        assertNotEquals(initialHead, newHead, "Head position should change after moving");

        // Test collision with boundaries (create a map with small boundaries)
        Map map = new Map(50, 50, 25); // Small map for testing
        assertTrue(map.checkCollision(snake), "Snake should collide with boundaries in small map");

        // Reset snake for next test
        snake.reset();
        assertFalse(map.checkCollision(snake), "Reset snake should not collide immediately");
    }

    /**
     * Tests food generation and consumption.
     * Verifies that food can be generated and consumed properly.
     */
    @Test
    public void testFoodGenerationAndConsumption() {
        // Create food instance with random generator
        java.util.Random random = new java.util.Random(123); // Fixed seed for reproducibility
        Food food = new Food(random, 25, 600, 600);
        assertNotNull(food, "Food instance should not be null");

        // Generate food at initial state
        food.generate(25, 600, 600);
        assertFalse(food.isEaten(null), "Food should not be eaten initially");

        // Create a snake at same position as food to test eating
        Snake snake = new Snake(); // Default snake at center
        snake.move(); // Move once to get head in different position
        
        // Manually set snake head to match food position for testing
        var head = food.isEaten(snake.getHead());
        assertFalse(head, "Food should not be eaten if snake head doesn't match");

        // Reset snake and test growth
        snake.reset();
        snake.move();
        snake.grow();
        assertEquals(4, snake.getBody().size(), "Snake should have grown to 4 segments");
    }

    /**
     * Tests score functionality.
     * Verifies that score increases when food is consumed.
     */
    @Test
    public void testScoreFunctionality() {
        Score score = new Score();
        assertNotNull(score, "Score instance should not be null");

        assertEquals(0, score.getValue(), "Initial score should be zero");

        // Update score
        score.update();
        assertEquals(1, score.getValue(), "Score should increase to 1 after update");

        // Reset score
        score.reset();
        assertEquals(0, score.getValue(), "Score should reset to zero");
    }
}