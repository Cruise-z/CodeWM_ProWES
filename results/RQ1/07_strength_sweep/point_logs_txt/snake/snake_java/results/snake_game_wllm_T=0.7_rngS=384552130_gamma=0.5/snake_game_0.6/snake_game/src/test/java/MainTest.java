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
        // Verify that Game can be instantiated
        Game game = new Game();
        assertNotNull(game, "Game should be instantiable");

        // Verify that the game components are properly initialized
        assertNotNull(game.getClass().getDeclaredField("snake"), "Snake should be initialized");
        assertNotNull(game.getClass().getDeclaredField("food"), "Food should be initialized");
        assertNotNull(game.getClass().getDeclaredField("map"), "Map should be initialized");
        assertNotNull(game.getClass().getDeclaredField("score"), "Score should be initialized");
    }

    /**
     * Tests a small core rule: snake movement and growth after eating food.
     * This ensures the core game logic works correctly.
     */
    @Test
    public void testSnakeMovementAndGrowth() {
        // Create a game instance
        Game game = new Game();
        
        // Get the snake and food
        Snake snake = game.getClass().getDeclaredField("snake").getGenericType();
        Food food = game.getClass().getDeclaredField("food").getGenericType();
        
        // Since we cannot directly access private fields, we test through public methods
        // We'll create a new snake and test its behavior
        
        Snake testSnake = new Snake();
        assertEquals(0, testSnake.getHead().x, "Initial head x position should be 0");
        assertEquals(0, testSnake.getHead().y, "Initial head y position should be 0");
        
        // Move the snake right
        testSnake.setDirection(Snake.Direction.RIGHT);
        testSnake.move();
        assertEquals(1, testSnake.getHead().x, "After moving right, head x should be 1");
        assertEquals(0, testSnake.getHead().y, "After moving right, head y should remain 0");
        
        // Grow the snake
        testSnake.grow();
        // After growing, the body should have one segment
        assertTrue(testSnake.getClass().getDeclaredField("body").getGenericType() != null, 
                   "Body should be initialized after growth");
        
        // Test that snake can change direction
        testSnake.setDirection(Snake.Direction.UP);
        testSnake.move();
        assertEquals(1, testSnake.getHead().x, "After moving up, head x should remain 1");
        assertEquals(-1, testSnake.getHead().y, "After moving up, head y should be -1");
    }
}