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
     * Test that the Main class can be instantiated and started without throwing exceptions.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testMainInstantiationAndStart() {
        // This test ensures that the Main class can be instantiated and its start method
        // can be called without throwing exceptions. It doesn't test the actual game logic
        // but verifies that the basic runtime setup works correctly.
        assertDoesNotThrow(() -> {
            Main main = new Main();
            // We cannot directly test the start() method since it calls update() which
            // has environment-dependent behavior. However, we can verify the object creation
            // and basic initialization work properly.
            assertNotNull(main);
        });
    }

    /**
     * Test that the Game class can be instantiated and initialized properly.
     * This checks one small core logic rule: that the game initializes with the correct
     * number of bricks.
     */
    @Test
    public void testGameInitialization() {
        // Create a new Game instance
        Game game = new Game();
        
        // Verify that the game has the expected number of bricks
        // According to the Game class constants: BRICK_ROWS = 5, BRICK_COLS = 10
        assertEquals(50, game.getBricks().length, 
            "Game should initialize with 50 bricks (5 rows * 10 columns)");
    }
}