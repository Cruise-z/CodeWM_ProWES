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
     * Test that the Main class can be instantiated and the game starts without exceptions.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testMainInitializationAndStart() {
        // This test ensures that the Main class can be initialized and start()
        // executes without throwing any exceptions. It doesn't test the actual game
        // logic, which is tested separately.
        assertDoesNotThrow(() -> {
            Main.main(new String[]{});
        }, "Main class should start without exceptions");
    }

    /**
     * Test basic core logic by creating a Game instance and verifying its initialization.
     * This checks that the core game components are properly created and initialized.
     */
    @Test
    public void testGameInitialization() {
        // Create a Game instance to test core initialization
        Game game = new Game();
        
        // Verify that the game components are properly initialized
        assertNotNull(game, "Game should be initialized");
        
        // Note: We cannot directly access private members, but we can verify
        // that the game can be instantiated and methods can be called
        // without throwing exceptions related to improper initialization
        assertDoesNotThrow(() -> {
            game.update();
        }, "Game update should not throw exceptions on initialization");
    }
}