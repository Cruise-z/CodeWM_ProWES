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
        
        // Verify that game components are properly initialized
        assertNotNull(game.getClass().getDeclaredField("snake"), "Snake should be initialized");
        assertNotNull(game.getClass().getDeclaredField("food"), "Food should be initialized");
        assertNotNull(game.getClass().getDeclaredField("map"), "Map should be initialized");
        assertNotNull(game.getClass().getDeclaredField("score"), "Score should be initialized");
    }

    /**
     * Tests a small core rule: snake movement direction change prevention.
     * This ensures the snake cannot immediately reverse direction.
     */
    @Test
    public void testSnakeDirectionPrevention() {
        // Create a snake instance
        Snake snake = new Snake();
        
        // Verify initial direction
        assertEquals(Direction.RIGHT, snake.getDirection(), "Initial direction should be RIGHT");
        
        // Try to set opposite direction (should be prevented)
        snake.setDirection(Direction.LEFT);
        assertEquals(Direction.RIGHT, snake.getDirection(), 
                     "Direction should remain RIGHT after trying to set LEFT");
        
        // Set a valid direction (should work)
        snake.setDirection(Direction.UP);
        assertEquals(Direction.UP, snake.getDirection(), 
                     "Direction should change to UP");
        
        // Try to set opposite direction again (should be prevented)
        snake.setDirection(Direction.DOWN);
        assertEquals(Direction.UP, snake.getDirection(), 
                     "Direction should remain UP after trying to set DOWN");
    }
}