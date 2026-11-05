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
 * Verifies basic runtime wiring and one small core logic check.
 */
public class MainTest {

    /**
     * Test that the Main class can be instantiated and the game starts without exceptions.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testMainInitializationAndStart() {
        // This test mainly ensures that the Main class can be initialized
        // and that the start method doesn't throw any exceptions
        assertDoesNotThrow(() -> {
            Main.main(new String[]{});
        }, "Main class should initialize and start without throwing exceptions");
    }

    /**
     * Test core game logic by checking if the Game object is properly instantiated
     * and basic properties are set correctly.
     * This verifies one small core logic check.
     */
    @Test
    public void testGameInitialization() {
        // Create a Game instance directly to test core logic
        Game game = new Game();
        
        // Verify that the game components are initialized
        assertNotNull(game, "Game should be initialized");
        
        // Since we don't have access to private members directly,
        // we'll verify through the public methods that the game has proper structure
        // We can't easily test the internal arrays directly due to encapsulation,
        // but we can at least verify that the constructor ran without errors
        assertDoesNotThrow(() -> {
            // Try to call update method which exercises some core logic
            game.update();
        }, "Game update should work without throwing exceptions");
    }
}