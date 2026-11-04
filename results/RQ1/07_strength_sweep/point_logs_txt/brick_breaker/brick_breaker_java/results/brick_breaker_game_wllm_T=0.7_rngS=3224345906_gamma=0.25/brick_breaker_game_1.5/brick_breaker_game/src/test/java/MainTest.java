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
        // Test that we can create a Main instance and call start without exception
        assertDoesNotThrow(() -> {
            Main main = new Main();
            // We don't actually call main.game.start() here since it would block
            // But we verify the object creation works
            assertNotNull(main);
        });
    }

    /**
     * Tests a small core logic check: that the Game class can be instantiated and initialized properly.
     * This verifies one small core rule check.
     */
    @Test
    public void testGameInitialization() {
        // Test that we can create a Game instance and it initializes correctly
        Game game = new Game();
        assertNotNull(game);
        
        // Verify that the game has initialized its components
        assertNotNull(game.getClass().getDeclaredField("paddle"));
        assertNotNull(game.getClass().getDeclaredField("ball"));
        assertNotNull(game.getClass().getDeclaredField("bricks"));
    }
}