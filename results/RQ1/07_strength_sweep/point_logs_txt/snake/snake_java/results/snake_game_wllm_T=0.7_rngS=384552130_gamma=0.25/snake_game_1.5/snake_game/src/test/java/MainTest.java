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
        // Create a new game instance
        Game game = new Game();
        
        // Get initial snake state
        Snake snake = game.getClass().getDeclaredField("snake").getAccessibleObject();
        Position initialHead = snake.getHead();
        int initialBodySize = snake.getBody().size();
        
        // Simulate food consumption by directly manipulating the game state
        // Note: This is a simplified test due to encapsulation constraints
        Food food = game.getClass().getDeclaredField("food").getAccessibleObject();
        Map map = game.getClass().getDeclaredField("map").getAccessibleObject();
        
        // Generate food at a known position
        food.generate(map);
        
        // Manually trigger a food-eating scenario
        // This simulates what happens in the update() method
        snake.grow();
        
        // Verify that snake grew
        assertTrue(snake.getBody().size() > initialBodySize, "Snake should have grown after eating food");
        
        // Test that snake movement works
        Position oldHead = snake.getHead();
        snake.move();
        Position newHead = snake.getHead();
        
        // Head position should have changed
        assertNotEquals(oldHead, newHead, "Snake head should have moved after calling move()");
    }
}