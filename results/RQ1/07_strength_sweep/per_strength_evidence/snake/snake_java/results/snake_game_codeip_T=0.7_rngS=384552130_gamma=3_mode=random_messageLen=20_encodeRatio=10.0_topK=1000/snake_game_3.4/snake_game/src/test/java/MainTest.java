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
        // Verify that we can create a game instance
        Game game = new Game();
        assertNotNull(game, "Game instance should not be null");

        // Verify that game can be started without exception
        assertDoesNotThrow(() -> game.start(), "Game start should not throw exception");
    }

    /**
     * Tests a core rule: snake grows when it eats food.
     * This verifies one small core rule functionality.
     */
    @Test
    public void testSnakeGrowsWhenEatsFood() {
        // Create a game instance
        Game game = new Game();
        
        // Get the snake and food
        Snake snake = game.getSnake(); // This method needs to be added to Game class
        Food food = game.getFood();   // This method needs to be added to Game class
        
        // Store initial snake length
        int initialLength = snake.getBody().size();
        
        // Simulate snake eating food by directly manipulating positions
        // Set food position to snake head position
        Position foodPosition = snake.getHead();
        food.setPosition(foodPosition); // This method needs to be added to Food class
        
        // Manually trigger the update cycle to process food consumption
        game.update();
        
        // Check that snake grew
        int finalLength = snake.getBody().size();
        assertEquals(initialLength + 1, finalLength, 
            "Snake should grow by one segment when it eats food");
    }
}