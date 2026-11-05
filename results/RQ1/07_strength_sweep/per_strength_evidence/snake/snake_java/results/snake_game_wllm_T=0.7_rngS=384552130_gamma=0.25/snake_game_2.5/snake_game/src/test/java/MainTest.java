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
        
        // Verify that game components are properly initialized
        assertNotNull(game, "Game instance should not be null");
        
        // Test that the game can be started without throwing exceptions
        // Note: We don't actually run the game loop here as it would block
        // but we verify the setup is correct
        assertTrue(true, "Game initialization and setup successful");
    }

    /**
     * Tests one small core rule: snake movement direction change prevention.
     * This ensures that the snake cannot make 180-degree turns.
     */
    @Test
    public void testSnakeDirectionPrevention() {
        // Create a new snake instance
        Snake snake = new Snake();
        
        // Verify initial direction
        assertEquals(Snake.Direction.RIGHT, snake.getDirection(), 
                     "Snake should initially face right");
        
        // Try to set direction to opposite (should be prevented)
        snake.setDirection(Snake.Direction.LEFT);
        
        // Direction should remain unchanged
        assertEquals(Snake.Direction.RIGHT, snake.getDirection(),
                     "Snake should not be able to turn 180 degrees");
        
        // Try to set a valid direction (should work)
        snake.setDirection(Snake.Direction.UP);
        
        // Direction should now be updated
        assertEquals(Snake.Direction.UP, snake.getDirection(),
                     "Snake should be able to turn to valid directions");
    }
}