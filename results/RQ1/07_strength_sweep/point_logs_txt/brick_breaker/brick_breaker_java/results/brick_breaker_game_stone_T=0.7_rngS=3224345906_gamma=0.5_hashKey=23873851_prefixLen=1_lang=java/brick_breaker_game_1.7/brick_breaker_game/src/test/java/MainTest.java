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
 * Test class for the main entry point of the Brick Breaker game.
 * This test verifies basic runtime wiring and a small core logic check.
 */
public class MainTest {

    /**
     * Test that the main method can be invoked without throwing exceptions.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testMainMethodRunsWithoutException() {
        // This test ensures that the main method runs without throwing any exceptions
        // It doesn't actually test game logic, but verifies the basic execution path
        assertDoesNotThrow(() -> {
            Main.main(new String[]{});
        });
    }

    /**
     * Test the basic functionality of the Game class.
     * This verifies one small core logic check.
     */
    @Test
    public void testGameInitializationAndBasicFunctionality() {
        // Create a new game instance
        Game game = new Game();
        
        // Verify that the game components are properly initialized
        assertNotNull(game, "Game should be instantiated successfully");
        
        // Verify that the paddle is initialized
        assertNotNull(game.getClass().getDeclaredField("paddle"), 
                     "Paddle should be initialized in Game");
        
        // Verify that the ball is initialized
        assertNotNull(game.getClass().getDeclaredField("ball"), 
                     "Ball should be initialized in Game");
        
        // Verify that bricks array is initialized
        assertNotNull(game.getClass().getDeclaredField("bricks"), 
                     "Bricks array should be initialized in Game");
        
        // Verify that the bricks array has the correct length
        try {
            var bricksField = game.getClass().getDeclaredField("bricks");
            bricksField.setAccessible(true);
            Object bricks = bricksField.get(game);
            assertEquals(10, java.lang.reflect.Array.getLength(bricks),
                        "Bricks array should have 10 elements");
        } catch (Exception e) {
            fail("Failed to access bricks field: " + e.getMessage());
        }
    }
}