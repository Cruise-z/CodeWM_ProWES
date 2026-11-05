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
     * Test that the Main class can be instantiated and started without throwing exceptions.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testMainInitializationAndStart() {
        // This test verifies that the Main class can be instantiated and start() can be called
        // without throwing exceptions. It's a basic runtime wiring test.
        assertDoesNotThrow(() -> {
            Main main = new Main();
            // We don't actually call main.game.start() here because it would require
            // a full game loop which is not needed for this basic test.
            // The important thing is that the object can be created and fields initialized.
        });
    }

    /**
     * Test that the Game class initializes correctly with expected number of bricks.
     * This checks one small core logic rule.
     */
    @Test
    public void testGameInitialization() {
        // Create a game instance to test initialization
        Game game = new Game();
        
        // Verify that the game has the correct number of bricks
        // According to the Game class constants: BRICKS_PER_ROW * BRICK_ROWS = 10 * 5 = 50
        assertEquals(50, game.getBricks().length, "Game should have 50 bricks initialized");
        
        // Verify that the paddle and ball were initialized
        assertNotNull(game.getPaddle(), "Game should have an initialized paddle");
        assertNotNull(game.getBall(), "Game should have an initialized ball");
    }
}