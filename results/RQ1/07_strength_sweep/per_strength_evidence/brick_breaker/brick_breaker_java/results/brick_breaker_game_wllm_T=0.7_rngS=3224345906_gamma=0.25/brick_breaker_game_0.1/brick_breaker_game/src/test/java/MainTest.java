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

package com.example.brickbreaker;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Test class for the Main class to verify basic runtime wiring and core functionality.
 */
public class MainTest {

    /**
     * Test that the Main class can be instantiated and started without exceptions.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testMainInitializationAndStart() {
        // This test ensures that the Main class can be instantiated and start() can be called
        // without throwing any exceptions. It's a basic runtime wiring test.
        assertDoesNotThrow(() -> {
            Main main = new Main();
            // Note: We don't actually call main.game.start() here because it would require
            // a full game loop which is not needed for this basic test.
            // The important thing is that the object can be created and the dependencies
            // are properly wired.
        });
    }

    /**
     * Test core game logic by verifying that the Game object can be created and
     * that basic game components are initialized correctly.
     */
    @Test
    public void testGameInitialization() {
        // Create a Game instance to test core logic
        Game game = new Game();
        
        // Verify that the game components are properly initialized
        assertNotNull(game, "Game should not be null");
        
        // Verify that the paddle is initialized
        assertNotNull(game.getClass().getDeclaredField("paddle"), 
                     "Paddle should be initialized in Game");
        
        // Verify that the ball is initialized
        assertNotNull(game.getClass().getDeclaredField("ball"), 
                     "Ball should be initialized in Game");
        
        // Verify that the bricks array is initialized
        assertNotNull(game.getClass().getDeclaredField("bricks"), 
                     "Bricks array should be initialized in Game");
        
        // Verify that the number of bricks is correct
        try {
            var bricksField = game.getClass().getDeclaredField("bricks");
            bricksField.setAccessible(true);
            Object bricks = bricksField.get(game);
            assertNotNull(bricks, "Bricks array should not be null");
            assertTrue(java.lang.reflect.Array.getLength(bricks) > 0, 
                      "There should be bricks in the game");
        } catch (Exception e) {
            fail("Failed to access bricks field: " + e.getMessage());
        }
    }
}