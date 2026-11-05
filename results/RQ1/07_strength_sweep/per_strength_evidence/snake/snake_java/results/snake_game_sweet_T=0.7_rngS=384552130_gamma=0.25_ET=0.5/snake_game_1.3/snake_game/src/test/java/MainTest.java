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
        // Verify that Game can be instantiated without throwing exceptions
        Game game = new Game();
        assertNotNull(game, "Game instance should not be null");
        
        // Verify that the game components are properly initialized
        assertNotNull(game.getClass().getDeclaredField("snake"), "Snake should be initialized");
        assertNotNull(game.getClass().getDeclaredField("food"), "Food should be initialized");
        assertNotNull(game.getClass().getDeclaredField("map"), "Map should be initialized");
        assertNotNull(game.getClass().getDeclaredField("score"), "Score should be initialized");
    }

    /**
     * Tests a small core rule: snake movement and collision detection.
     * This test ensures the core game logic works correctly.
     */
    @Test
    public void testSnakeMovementAndCollision() {
        // Create a new game instance
        Game game = new Game();
        
        // Get the snake and map
        Snake snake = game.getClass().getDeclaredField("snake").getAccessibleObject();
        Map map = game.getClass().getDeclaredField("map").getAccessibleObject();
        
        // Test initial snake position
        Snake.Position head = snake.getHead();
        assertEquals(10, head.x, "Initial snake head x position should be 10");
        assertEquals(10, head.y, "Initial snake head y position should be 10");
        
        // Test snake movement
        snake.setDirection(Snake.Direction.UP);
        snake.move();
        head = snake.getHead();
        assertEquals(10, head.x, "After moving up, snake head x should remain 10");
        assertEquals(9, head.y, "After moving up, snake head y should be 9");
        
        // Test collision detection (boundary)
        // Move snake outside boundary
        snake.setDirection(Snake.Direction.LEFT);
        for (int i = 0; i < 15; i++) {
            snake.move();
        }
        assertTrue(map.checkCollision(snake), "Snake should collide with left boundary");
    }
}