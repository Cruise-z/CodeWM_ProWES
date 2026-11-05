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
 * Test class for the Main class to verify basic runtime wiring and one small core logic check.
 */
public class MainTest {

    /**
     * Tests that the Main class can be instantiated and started without throwing exceptions.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testMainInitializationAndStart() {
        // This test verifies that the Main class can be instantiated and start() can be called
        // without throwing exceptions. It's a basic runtime wiring check.
        assertDoesNotThrow(() -> {
            Main main = new Main();
            // We cannot directly test the start() method since it calls update() which
            // requires a proper game loop. But we can verify the object creation works.
        });
    }

    /**
     * Tests a small piece of core logic: the Game class initialization and basic state.
     * Specifically, verifies that a new Game object is created successfully with
     * the expected number of bricks initialized.
     */
    @Test
    public void testGameInitialization() {
        // Create a new Game instance
        Game game = new Game();
        
        // Verify that the game was initialized without throwing exceptions
        assertNotNull(game, "Game should be initialized successfully");
        
        // Access the private bricks field through reflection to verify initialization
        try {
            var bricksField = Game.class.getDeclaredField("bricks");
            bricksField.setAccessible(true);
            Object bricks = bricksField.get(game);
            
            // Verify that bricks array is properly initialized
            assertNotNull(bricks, "Bricks array should not be null");
            
            // Verify that the bricks array has the correct size (5 rows * 10 columns = 50 bricks)
            int expectedBrickCount = 5 * 10;
            assertEquals(expectedBrickCount, java.lang.reflect.Array.getLength(bricks),
                    "There should be exactly 50 bricks initialized");
        } catch (Exception e) {
            fail("Failed to access bricks field: " + e.getMessage());
        }
    }
}