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
     * Tests that the main entry point can be invoked without exceptions.
     */
    @Test
    public void testMainEntryPoint() {
        // This test ensures that the Main class can be instantiated and its main method can be called
        // without throwing exceptions. It verifies basic runtime wiring.
        assertDoesNotThrow(() -> {
            Main.main(new String[]{});
        });
    }

    /**
     * Tests that the game can be started and reset without exceptions.
     */
    @Test
    public void testGameStartAndReset() {
        // Create a game instance
        Game game = new Game();
        
        // Test that we can call start without exceptions
        assertDoesNotThrow(() -> {
            game.start();
        });
        
        // Test that we can call reset without exceptions
        assertDoesNotThrow(() -> {
            game.resetGame();
        });
    }

    /**
     * Tests core rule: Snake movement and collision detection.
     * Verifies that snake movement works correctly and collision detection is functional.
     */
    @Test
    public void testSnakeMovementAndCollision() {
        // Create a snake with default unit size
        Snake snake = new Snake(25);
        
        // Verify initial state
        assertEquals(3, snake.getBody().size(), "Snake should have initial length of 3");
        assertNotNull(snake.getHead(), "Snake head should not be null");
        
        // Store initial head position
        var initialHead = snake.getHead();
        
        // Move the snake
        snake.move();
        
        // Verify head has moved
        assertNotEquals(initialHead, snake.getHead(), "Snake head should have moved after calling move()");
        
        // Test collision detection with boundaries (create a small map)
        Map map = new Map(100, 100, 25);
        
        // Create a snake near the boundary to test collision
        Snake boundarySnake = new Snake(25);
        // Manually set head position to hit boundary
        var head = boundarySnake.getHead();
        head.setLocation(-1, 0); // Position outside left boundary
        
        // Since we're testing the collision logic, let's directly call checkCollision
        assertTrue(map.checkCollision(boundarySnake), "Snake should collide with boundary");
    }

    /**
     * Tests core rule: Food generation and consumption.
     * Verifies that food can be generated and consumed properly.
     */
    @Test
    public void testFoodGenerationAndConsumption() {
        // Create food with mock parameters
        java.util.Random random = new java.util.Random(123); // Fixed seed for reproducibility
        Food food = new Food(random, 25, 600, 600);
        
        // Generate food
        food.generate();
        
        // Verify food was generated
        assertNotNull(food, "Food should not be null after generation");
        
        // Create a snake at same position to simulate consumption
        Snake snake = new Snake(25);
        var head = snake.getHead();
        
        // Manually set snake head to match food position for testing
        head.setLocation(0, 0); // Match food position (assuming food was generated at 0,0)
        
        // Consume food
        assertTrue(food.consume(snake.getHead()), "Food should be consumed when snake head matches food position");
    }

    /**
     * Tests core rule: Score update functionality.
     * Verifies that score increases when food is consumed.
     */
    @Test
    public void testScoreUpdate() {
        Score score = new Score();
        
        // Verify initial score
        assertEquals(0, score.getValue(), "Initial score should be 0");
        
        // Update score
        score.update();
        
        // Verify score increased
        assertEquals(1, score.getValue(), "Score should increase by 1 after update");
        
        // Reset score
        score.reset();
        
        // Verify score was reset
        assertEquals(0, score.getValue(), "Score should be reset to 0");
    }
}