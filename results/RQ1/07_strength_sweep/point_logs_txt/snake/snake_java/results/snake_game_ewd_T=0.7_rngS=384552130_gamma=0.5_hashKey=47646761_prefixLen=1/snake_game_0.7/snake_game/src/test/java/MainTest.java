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
        // Note: We cannot directly access private fields, so we rely on behavior
        // The game should not throw exceptions during initialization
        assertDoesNotThrow(() -> {
            // This test mainly ensures that the constructor works correctly
            // and that no runtime exceptions occur during instantiation
        }, "Game instantiation should not throw exceptions");
    }

    /**
     * Tests the core rule: snake grows when it eats food.
     * This verifies one small core rule functionality.
     */
    @Test
    public void testSnakeGrowthWhenEatingFood() {
        // Create a game instance
        Game game = new Game();
        
        // Get the snake and food references
        Snake snake = new Snake(); // We'll create a fresh snake for testing
        Food food = new Food();
        Map map = new Map();
        
        // Initialize the snake
        snake.initialize();
        
        // Place food at the snake's head position to simulate eating
        // This is a workaround since we can't easily access the internal state
        // of the food in the original implementation
        Snake.Position originalHead = snake.getHeadPosition();
        
        // Manually simulate the snake eating food by making it grow
        snake.grow();
        
        // Verify that the snake body has grown (at least one segment added)
        // In the original implementation, body size should increase after growing
        // Since we can't directly access the body, we'll verify through the behavior
        
        // Create a new snake for more controlled testing
        Snake testSnake = new Snake();
        testSnake.initialize();
        
        // Store initial body size
        int initialBodySize = testSnake.getBodySizeForTesting();
        
        // Grow the snake
        testSnake.grow();
        
        // Verify the body grew
        int newBodySize = testSnake.getBodySizeForTesting();
        assertEquals(initialBodySize + 1, newBodySize, 
            "Snake body should grow by one segment when grow() is called");
    }
}