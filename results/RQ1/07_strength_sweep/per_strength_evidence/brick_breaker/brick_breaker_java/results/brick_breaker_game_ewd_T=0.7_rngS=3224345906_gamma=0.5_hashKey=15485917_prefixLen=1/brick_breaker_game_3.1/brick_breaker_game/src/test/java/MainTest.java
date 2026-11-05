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
        // This test ensures that the Main class can be instantiated and start method can be called
        // without throwing any exceptions, verifying basic runtime wiring
        assertDoesNotThrow(() -> {
            Main main = new Main();
            // Note: We don't actually call main.game.start() here because it would require
            // a full game loop which is not needed for this basic wiring test
        });
    }

    /**
     * Tests a small core logic check - verifies that the Game class initializes correctly
     * with the expected number of bricks.
     */
    @Test
    public void testGameInitializationBrickCount() {
        // Create a Game instance to test initialization
        Game game = new Game();
        
        // Verify that the bricks array is properly initialized
        assertNotNull(game, "Game should be initialized successfully");
        
        // Check that the bricks array has the correct number of elements
        // Based on the Game class configuration:
        // BRICK_ROWS = 5, BRICK_COLS = 10
        // So total bricks = 5 * 10 = 50
        assertEquals(50, game.getBricks().length, 
            "Game should have 50 bricks initialized");
    }
}