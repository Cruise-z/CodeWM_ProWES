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
 * This test verifies basic runtime wiring and a small core logic check.
 */
public class MainTest {

    /**
     * Test that the Main class can be instantiated and run without throwing exceptions.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testMainClassInstantiation() {
        // Simply test that the Main class can be loaded and main method can be called
        // without throwing exceptions. This is a basic runtime wiring test.
        assertDoesNotThrow(() -> {
            Main.main(new String[]{});
        });
    }

    /**
     * Test the basic functionality of the Game class.
     * This verifies one small core logic check by testing that a Game instance
     * can be created and its methods can be invoked.
     */
    @Test
    public void testGameBasicFunctionality() {
        // Create a Game instance
        Game game = new Game();
        
        // Verify that the game was created successfully
        assertNotNull(game, "Game instance should not be null");
        
        // Test that the game can be started without throwing exceptions
        assertDoesNotThrow(() -> {
            game.start();
        });
        
        // Test that the game can be updated without throwing exceptions
        assertDoesNotThrow(() -> {
            game.update();
        });
    }
}