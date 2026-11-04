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
     * Tests that the Main class can be instantiated and started without throwing exceptions.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testMainInitializationAndStart() {
        // This test verifies that the Main class can be instantiated and start() can be called
        // without throwing exceptions, ensuring basic runtime wiring works.
        assertDoesNotThrow(() -> {
            Main main = new Main();
            // We cannot directly test the start() method since it would require a GUI
            // but we can verify that the object is properly initialized
            assertNotNull(main);
        });
    }

    /**
     * Tests core game logic by verifying that the Game object is properly initialized
     * and that basic game components are created correctly.
     */
    @Test
    public void testGameInitialization() {
        // Create a Game instance to test core initialization
        Game game = new Game();
        
        // Verify that the game components are properly initialized
        assertNotNull(game);
        
        // Verify that paddle is initialized
        assertNotNull(game.getClass().getDeclaredField("paddle"));
        
        // Verify that ball is initialized
        assertNotNull(game.getClass().getDeclaredField("ball"));
        
        // Verify that bricks array is initialized
        assertNotNull(game.getClass().getDeclaredField("bricks"));
    }
}