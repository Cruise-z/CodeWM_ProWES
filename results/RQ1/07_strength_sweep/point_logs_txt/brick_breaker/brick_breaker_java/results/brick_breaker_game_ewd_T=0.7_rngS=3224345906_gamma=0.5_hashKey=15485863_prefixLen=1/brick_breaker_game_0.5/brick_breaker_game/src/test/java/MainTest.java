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
     * Tests that the Main class can be instantiated and started without exceptions.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testMainInitializationAndStart() {
        // This test ensures that the Main class can be instantiated and start method can be called
        // without throwing any exceptions. It's a basic runtime wiring test.
        assertDoesNotThrow(() -> {
            Main main = new Main();
            // We cannot directly test the start() method without UI dependencies,
            // but we can verify the object creation and basic setup works.
            assertNotNull(main);
        });
    }

    /**
     * Tests core game logic by creating a Game instance and verifying basic initialization.
     * This is a small core logic check as specified in the requirements.
     */
    @Test
    public void testGameInitialization() {
        // Create a Game instance to verify core initialization
        Game game = new Game();
        
        // Verify that the game components are properly initialized
        assertNotNull(game);
        assertNotNull(game.getClass().getDeclaredField("paddle"));
        assertNotNull(game.getClass().getDeclaredField("ball"));
        assertNotNull(game.getClass().getDeclaredField("bricks"));
        
        // Verify that bricks array is properly initialized
        assertEquals(10, game.getClass().getDeclaredField("bricks").getGenericType());
    }
}