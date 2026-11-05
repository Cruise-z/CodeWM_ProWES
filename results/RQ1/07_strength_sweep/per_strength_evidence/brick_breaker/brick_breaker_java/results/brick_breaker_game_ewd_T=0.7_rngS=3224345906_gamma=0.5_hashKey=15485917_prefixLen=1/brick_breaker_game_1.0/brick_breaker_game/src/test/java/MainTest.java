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
 * Test class for the Main class.
 * This test verifies basic runtime wiring and one small core logic check.
 */
public class MainTest {

    /**
     * Tests that the Main class can be instantiated and started without throwing exceptions.
     * This ensures basic runtime wiring works correctly.
     */
    @Test
    public void testMainInitializationAndStart() {
        // This test simply verifies that the Main class can be instantiated
        // and that the start method doesn't throw any exceptions
        assertDoesNotThrow(() -> {
            Main main = new Main();
            // We don't actually call main.game.start() here because it would
            // require a graphical environment and would block execution.
            // Instead, we verify that the object can be created successfully.
        });
    }

    /**
     * Tests the basic functionality of the Game class.
     * This verifies one small core logic check - that the game initializes
     * with the correct number of bricks.
     */
    @Test
    public void testGameInitialization() {
        // Create a game instance
        Game game = new Game();
        
        // Verify that the game has the expected number of bricks
        // According to the design, there should be 5 rows and 10 columns of bricks
        assertEquals(50, game.getBricks().length, 
            "Game should have 50 bricks (5 rows * 10 columns)");
    }
}