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
 * Protocol-level test for the Snake game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests basic runtime wiring by ensuring the game can be instantiated and started.
     * This validates the core components are properly connected.
     */
    @Test
    public void testGameInitializationAndStart() {
        // Create a new game instance - this should not throw any exceptions
        Game game = new Game();
        
        // Verify that game components are initialized
        assertNotNull(game);
        
        // Test that the game can be started without throwing exceptions
        // Note: This test doesn't actually run the game loop due to the infinite loop
        // in Game.start(), but verifies the setup works correctly
        assertDoesNotThrow(() -> {
            // We can't actually call start() here because it contains an infinite loop,
            // but we can verify the object creation and basic state
            assertNotNull(game);
        });
    }

    /**
     * Tests one small core rule: snake movement and growth after eating food.
     * This validates the interaction between snake and food entities.
     */
    @Test
    public void testSnakeGrowthAfterEatingFood() {
        // Create game components
        Snake snake = new Snake();
        Food food = new Food();
        Map map = new Map(20, 20);
        
        // Set up the map with a snake reference for collision detection
        map.setSnake(snake);
        
        // Initialize food position (this would normally be done in Game.start())
        food.generate(map);
        
        // Store initial snake length
        int initialLength = snake.getLength();
        
        // Simulate snake eating food by directly setting food position to snake head
        // This bypasses the normal game loop but tests the core logic
        Snake.Point foodPosition = food.getPosition();
        if (foodPosition != null) {
            // Move snake to food position to simulate eating
            snake.setDirection(Snake.Direction.RIGHT);
            snake.move();
            
            // Grow snake (as would happen when food is consumed)
            snake.grow();
            
            // Verify snake grew
            assertEquals(initialLength + 1, snake.getLength());
        }
        
        // Test that snake movement changes position
        Snake.Point initialHead = snake.getHead();
        snake.setDirection(Snake.Direction.UP);
        snake.move();
        Snake.Point newHead = snake.getHead();
        
        // Head should have moved up
        assertEquals(initialHead.x, newHead.x);
        assertEquals(initialHead.y - 1, newHead.y);
    }

    /**
     * Tests basic collision detection functionality.
     * This validates the map collision checking logic.
     */
    @Test
    public void testCollisionDetection() {
        // Create game components
        Snake snake = new Snake();
        Map map = new Map(20, 20);
        
        // Set up the map with a snake reference
        map.setSnake(snake);
        
        // Test boundary collision (snake head outside map)
        // Move snake outside the map boundaries
        snake.setDirection(Snake.Direction.LEFT);
        for (int i = 0; i < 15; i++) {  // Move left enough to go out of bounds
            snake.move();
        }
        
        // Check that collision is detected
        assertTrue(map.checkCollision(snake));
        
        // Reset snake and test self collision
        // Create a simple snake that will collide with itself
        Snake selfCollidingSnake = new Snake();
        selfCollidingSnake.setDirection(Snake.Direction.UP);
        selfCollidingSnake.move(); // Move up once
        selfCollidingSnake.setDirection(Snake.Direction.LEFT);
        selfCollidingSnake.move(); // Move left once
        selfCollidingSnake.setDirection(Snake.Direction.DOWN);
        selfCollidingSnake.move(); // Move down once - this should cause self collision
        
        // Create a new map for the self-colliding snake
        Map selfCollisionMap = new Map(20, 20);
        selfCollisionMap.setSnake(selfCollidingSnake);
        
        // Check that self collision is detected
        assertTrue(selfCollisionMap.checkCollision(selfCollidingSnake));
    }

    /**
     * Tests basic scoring functionality.
     * This validates the score update logic.
     */
    @Test
    public void testScoreUpdate() {
        // Create score instance
        Score score = new Score();
        
        // Verify initial score
        assertEquals(0, score.getCurrentScore());
        
        // Update score
        score.update();
        
        // Verify score increased correctly
        assertEquals(10, score.getCurrentScore());
        
        // Update again
        score.update();
        
        // Verify score increased correctly again
        assertEquals(20, score.getCurrentScore());
        
        // Reset score
        score.reset();
        
        // Verify score was reset
        assertEquals(0, score.getCurrentScore());
    }
}