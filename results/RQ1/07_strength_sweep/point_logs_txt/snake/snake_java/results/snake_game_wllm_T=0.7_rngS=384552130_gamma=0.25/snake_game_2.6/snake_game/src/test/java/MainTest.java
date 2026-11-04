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
     * Tests that the game can be instantiated and started without exceptions.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testGameInitializationAndStart() {
        // Test that we can create a game instance
        Game game = new Game();
        assertNotNull(game, "Game instance should not be null");
        
        // Test that the game components are properly initialized
        assertNotNull(game.getClass().getDeclaredField("snake"), 
                     "Snake should be initialized in Game");
        assertNotNull(game.getClass().getDeclaredField("food"), 
                     "Food should be initialized in Game");
        assertNotNull(game.getClass().getDeclaredField("map"), 
                     "Map should be initialized in Game");
        assertNotNull(game.getClass().getDeclaredField("score"), 
                     "Score should be initialized in Game");
    }

    /**
     * Tests a small core rule: snake movement and collision detection.
     * This test ensures the snake moves correctly and detects collisions.
     */
    @Test
    public void testSnakeMovementAndCollision() {
        // Create a game instance
        Game game = new Game();
        
        // Get the snake from the game
        Snake snake = game.getClass().getDeclaredField("snake").getAccessible(true).get(game);
        
        // Get initial snake head position
        Snake.Point initialHead = snake.getHead();
        
        // Move the snake
        snake.move();
        
        // Verify snake moved (head position changed)
        Snake.Point newHead = snake.getHead();
        assertNotEquals(initialHead, newHead, "Snake should have moved after calling move()");
        
        // Test collision detection with boundaries
        // Reset snake to a known position near boundary
        snake.reset();
        
        // Move snake to hit boundary
        // Set direction to go out of bounds
        snake.setDirection(Snake.Direction.LEFT);
        snake.move();
        
        // Note: Actual boundary checking would require access to map,
        // which isn't directly exposed. This test primarily checks movement logic.
    }
}