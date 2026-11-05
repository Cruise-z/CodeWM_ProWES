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
 * Test class for the main entry point of the Brick Breaker game.
 * This test verifies basic runtime wiring and a small core logic check.
 */
public class MainTest {

    /**
     * Test that the main method can be invoked without throwing exceptions.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testMainMethodRunsWithoutException() {
        // Simply invoke the main method to ensure it doesn't throw any exceptions
        assertDoesNotThrow(() -> Main.main(new String[]{}));
    }

    /**
     * Test the basic game logic functionality.
     * This test creates a game instance and calls update to verify core logic works.
     */
    @Test
    public void testGameUpdateLogic() {
        // Create a game instance
        Game game = new Game();
        
        // Call update to ensure core logic executes without errors
        assertDoesNotThrow(() -> game.update());
    }
}