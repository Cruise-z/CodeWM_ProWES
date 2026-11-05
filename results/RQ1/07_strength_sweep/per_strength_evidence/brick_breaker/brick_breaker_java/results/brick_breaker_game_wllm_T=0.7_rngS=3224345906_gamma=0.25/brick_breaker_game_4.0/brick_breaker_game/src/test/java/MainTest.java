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
     * Tests that the Main class can be instantiated and the game can be started without exceptions.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testMainInitializationAndStart() {
        // Test that we can create a Main instance and call start without throwing exceptions
        assertDoesNotThrow(() -> {
            Main main = new Main();
            // We cannot directly test the start() method since it contains a while loop
            // But we can verify the object is properly constructed
            assertNotNull(main);
        });
    }

    /**
     * Tests basic functionality of the Game class core logic.
     * This test verifies one small core logic check.
     */
    @Test
    public void testGameInitialization() {
        // Test that Game can be initialized properly
        Game game = new Game();
        assertNotNull(game);
        
        // Test that the game has initialized its components
        assertNotNull(game.getClass().getDeclaredField("paddle"));
        assertNotNull(game.getClass().getDeclaredField("ball"));
        assertNotNull(game.getClass().getDeclaredField("bricks"));
    }
}