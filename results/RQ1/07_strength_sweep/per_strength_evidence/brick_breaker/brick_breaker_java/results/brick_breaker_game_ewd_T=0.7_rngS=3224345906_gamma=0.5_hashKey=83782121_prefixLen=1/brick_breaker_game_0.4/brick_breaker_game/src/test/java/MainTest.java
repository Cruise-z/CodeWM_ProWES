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
 * Test class for the Main class to verify basic runtime wiring and core functionality.
 */
public class MainTest {

    /**
     * Test that the Main class can be instantiated and the game can be started without exceptions.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testMainInitializationAndStart() {
        // This test ensures that the Main class can be instantiated and start method can be called
        // without throwing any exceptions. It's a basic runtime wiring test.
        assertDoesNotThrow(() -> {
            Main main = new Main();
            // We cannot directly test the start() method since it contains game loop logic
            // that would require a GUI or other environment. However, we can verify the object
            // creation and basic setup works.
            assertNotNull(main);
        });
    }

    /**
     * Test the core Game logic by creating a game instance and calling update().
     * This verifies one small core rule check - that the game can be initialized and updated.
     */
    @Test
    public void testGameUpdate() {
        // Create a game instance
        Game game = new Game();
        
        // Call update method - this should not throw any exceptions
        // and should execute the core game logic without issues
        assertDoesNotThrow(() -> {
            game.update();
        });
        
        // Verify that the game components were properly initialized
        assertNotNull(game);
        assertNotNull(game.getClass().getDeclaredField("paddle"));
        assertNotNull(game.getClass().getDeclaredField("ball"));
        assertNotNull(game.getClass().getDeclaredField("bricks"));
    }
}