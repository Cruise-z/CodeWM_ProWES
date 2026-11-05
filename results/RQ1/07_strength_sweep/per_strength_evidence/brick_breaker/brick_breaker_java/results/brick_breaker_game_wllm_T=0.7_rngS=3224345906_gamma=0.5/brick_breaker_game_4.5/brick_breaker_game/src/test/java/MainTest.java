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
 * Test class for the Main class to verify basic runtime wiring and one small core logic check.
 */
public class MainTest {

    /**
     * Test that the Main class can be instantiated and started without exceptions.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testMainInitialization() {
        assertDoesNotThrow(() -> {
            Main.main(new String[]{});
        });
    }

    /**
     * Test that the Game class can be instantiated and its core methods can be called.
     * This verifies one small core logic check.
     */
    @Test
    public void testGameInitializationAndMethods() {
        Game game = new Game();
        assertNotNull(game, "Game should be initialized successfully");

        // Verify that the game has the expected components
        assertNotNull(game.getClass().getDeclaredField("paddle"), 
                     "Game should have a paddle field");
        assertNotNull(game.getClass().getDeclaredField("ball"), 
                     "Game should have a ball field");
        assertNotNull(game.getClass().getDeclaredField("bricks"), 
                     "Game should have a bricks field");
        
        // Test that update method can be called without throwing exceptions
        assertDoesNotThrow(() -> {
            game.update();
        });
    }
}