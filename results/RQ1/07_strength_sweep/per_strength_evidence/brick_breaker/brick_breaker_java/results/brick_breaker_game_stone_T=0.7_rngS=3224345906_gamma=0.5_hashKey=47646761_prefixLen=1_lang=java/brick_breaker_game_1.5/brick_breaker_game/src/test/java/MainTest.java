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
 * Test class for the Main class to verify basic runtime wiring and a small core logic check.
 */
public class MainTest {

    /**
     * Test that the Main class can be instantiated and the game starts without throwing exceptions.
     */
    @Test
    public void testMainInitializationAndStart() {
        // This test verifies that the Main class can be initialized and start the game
        // without throwing any exceptions. It's a basic runtime wiring test.
        assertDoesNotThrow(() -> {
            Main.main(new String[]{});
        });
    }

    /**
     * Test the basic functionality of the Game class.
     * This test checks that the Game object can be created and that its core methods
     * can be called without throwing exceptions.
     */
    @Test
    public void testGameBasicFunctionality() {
        // Create a Game instance
        Game game = new Game();
        
        // Verify that the game can be updated without throwing exceptions
        assertDoesNotThrow(() -> {
            game.update();
        });
        
        // Verify that the game has the expected number of bricks
        assertEquals(50, game.getBricks().length, "Game should have 50 bricks");
    }
}