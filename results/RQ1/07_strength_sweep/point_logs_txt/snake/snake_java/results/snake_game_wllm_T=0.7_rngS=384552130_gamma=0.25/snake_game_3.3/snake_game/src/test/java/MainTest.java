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
     * Test that the game can be instantiated and started without exceptions.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testGameInitializationAndStart() {
        // Create a new game instance - this should not throw any exceptions
        Game game = new Game();
        
        // Verify that the game components are properly initialized
        assertNotNull(game);
        assertNotNull(game.getClass());
        
        // Verify that the game can be started without throwing exceptions
        assertDoesNotThrow(() -> {
            game.start();
        });
    }

    /**
     * Test the core rule: snake grows when it eats food.
     * This test verifies one small core rule.
     */
    @Test
    public void testSnakeGrowsWhenEatsFood() {
        // Create a new game instance
        Game game = new Game();
        
        // Reset the game to initial state
        game.start();
        
        // Get initial snake body size
        int initialSize = game.snake.getBody().size();
        
        // Manually set food position to match snake head position to trigger eating
        game.food.position = game.snake.getHead();
        
        // Update the game state to process the food consumption
        game.update();
        
        // After eating, snake should have grown by one segment
        int newSize = game.snake.getBody().size();
        assertEquals(initialSize + 1, newSize, 
            "Snake should grow by one segment when it eats food");
    }
}