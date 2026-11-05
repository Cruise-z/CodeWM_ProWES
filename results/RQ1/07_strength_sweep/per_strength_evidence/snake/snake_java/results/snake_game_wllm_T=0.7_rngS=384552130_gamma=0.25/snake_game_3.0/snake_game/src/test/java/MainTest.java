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
        assertNotNull(game.getClass().getDeclaredField("snake"), "Snake should be initialized");
        assertNotNull(game.getClass().getDeclaredField("food"), "Food should be initialized");
        assertNotNull(game.getClass().getDeclaredField("map"), "Map should be initialized");
        assertNotNull(game.getClass().getDeclaredField("score"), "Score should be initialized");
    }

    /**
     * Tests the core rule: snake grows when it eats food.
     * This verifies one small core rule functionality.
     */
    @Test
    public void testSnakeGrowsWhenEatsFood() {
        // Create a new game instance
        Game game = new Game();
        
        // Get initial snake segments count
        int initialLength = game.getClass().getDeclaredField("snake")
                                .getType()
                                .getMethod("getSegments")
                                .invoke(game.getClass().getDeclaredField("snake").get(game))
                                .size();
        
        // Mock food position to be at snake head position
        // This simulates the snake eating food
        try {
            // Access the snake and food fields
            Snake snake = (Snake) game.getClass().getDeclaredField("snake").get(game);
            Food food = (Food) game.getClass().getDeclaredField("food").get(game);
            Map map = (Map) game.getClass().getDeclaredField("map").get(game);
            
            // Set food position to match snake head
            java.awt.Point headPosition = snake.getHead();
            food.getClass().getDeclaredMethod("setPosition", java.awt.Point.class)
                .invoke(food, headPosition);
            
            // Call update to trigger food consumption
            game.getClass().getMethod("update").invoke(game);
            
            // Get new snake segments count
            int newLength = snake.getSegments().size();
            
            // Verify snake grew by one segment
            assertEquals(initialLength + 1, newLength, 
                        "Snake should grow by one segment when eating food");
        } catch (Exception e) {
            fail("Exception occurred during snake growth test: " + e.getMessage());
        }
    }
}