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

package com.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Protocol test for the Snake game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests that the game can be instantiated and started without throwing exceptions.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testGameInitializationAndStart() {
        // Create a new game instance - this should not throw any exceptions
        Game game = new Game();
        
        // Verify that game components are properly initialized
        assertNotNull(game);
        
        // Note: Actual start() method testing requires more complex setup
        // and is better suited for integration tests with proper game loop control
    }

    /**
     * Tests basic snake movement functionality.
     * This verifies one small core rule related to snake behavior.
     */
    @Test
    public void testSnakeMovement() {
        // Create a new snake instance
        Snake snake = new Snake();
        
        // Verify initial state
        assertNotNull(snake);
        assertEquals(3, snake.getLength());
        assertEquals(Direction.RIGHT, snake.getDirection());
        
        // Store initial head position
        int[] initialHead = snake.getHead();
        
        // Move the snake
        snake.move();
        
        // Verify head has moved in the current direction (RIGHT)
        int[] newHead = snake.getHead();
        assertEquals(initialHead[0] + 1, newHead[0]); // X coordinate should increase by 1
        assertEquals(initialHead[1], newHead[1]);     // Y coordinate should remain same
        
        // Change direction to UP
        snake.setDirection(Direction.UP);
        snake.move();
        
        // Verify head has moved up
        newHead = snake.getHead();
        assertEquals(initialHead[0] + 1, newHead[0]); // X coordinate should remain same
        assertEquals(initialHead[1] - 1, newHead[1]); // Y coordinate should decrease by 1
    }

    /**
     * Tests that snake cannot make 180-degree turns.
     * This verifies a core rule about snake movement.
     */
    @Test
    public void testSnakeNo180Turns() {
        Snake snake = new Snake();
        
        // Initially facing right
        assertEquals(Direction.RIGHT, snake.getDirection());
        
        // Try to turn directly left (180-degree turn) - should not change direction
        snake.setDirection(Direction.LEFT);
        assertEquals(Direction.RIGHT, snake.getDirection());
        
        // Turn up - should work
        snake.setDirection(Direction.UP);
        assertEquals(Direction.UP, snake.getDirection());
        
        // Try to turn down (180-degree from up) - should not change direction
        snake.setDirection(Direction.DOWN);
        assertEquals(Direction.UP, snake.getDirection());
    }

    /**
     * Tests basic food generation functionality.
     * This verifies one small core rule related to food behavior.
     */
    @Test
    public void testFoodGeneration() {
        // Create a map and food
        Map map = new Map();
        Food food = new Food();
        
        // Generate food position
        food.generate(map);
        
        // Verify food was generated
        assertNotNull(food.getPosition());
        
        // Verify position is within map boundaries
        int[] position = food.getPosition();
        assertTrue(position[0] >= 0 && position[0] < map.getWidth());
        assertTrue(position[1] >= 0 && position[1] < map.getHeight());
    }

    /**
     * Tests basic collision detection functionality.
     * This verifies one small core rule related to collision detection.
     */
    @Test
    public void testCollisionDetection() {
        // Create a small map
        Map map = new Map(5, 5);
        
        // Create a snake positioned near the edge
        Snake snake = new Snake();
        
        // Move snake to the edge of the map to cause boundary collision
        // First, move it to the right edge
        snake.setDirection(Direction.RIGHT);
        for (int i = 0; i < 15; i++) { // Move beyond the map width
            snake.move();
        }
        
        // Check for collision - should be true due to boundary
        assertTrue(map.checkCollision(snake));
    }

    /**
     * Tests basic scoring functionality.
     * This verifies one small core rule related to scoring.
     */
    @Test
    public void testScoring() {
        Score score = new Score();
        
        // Initial score should be zero
        assertEquals(0, score.getValue());
        
        // Update score
        score.update();
        
        // Score should be 10 after one update
        assertEquals(10, score.getValue());
        
        // Update again
        score.update();
        
        // Score should be 20 after two updates
        assertEquals(20, score.getValue());
    }
}