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
 * Test class for the Main application.
 * This class verifies basic runtime wiring and a small core logic check.
 */
public class MainTest {

    /**
     * Tests that the Main class can be instantiated and executed without errors.
     * This ensures basic runtime wiring is working correctly.
     */
    @Test
    public void testMainExecution() {
        // Simply calling main method to ensure no exceptions occur
        assertDoesNotThrow(() -> Main.main(new String[]{}));
    }

    /**
     * Tests core game logic by creating a Game instance and verifying
     * that it initializes properly and can perform a basic update cycle.
     */
    @Test
    public void testGameInitializationAndUpdate() {
        // Create a game instance
        Game game = new Game();
        
        // Verify that game components are initialized
        assertNotNull(game);
        
        // Perform a single update cycle
        assertDoesNotThrow(() -> game.update());
    }
}