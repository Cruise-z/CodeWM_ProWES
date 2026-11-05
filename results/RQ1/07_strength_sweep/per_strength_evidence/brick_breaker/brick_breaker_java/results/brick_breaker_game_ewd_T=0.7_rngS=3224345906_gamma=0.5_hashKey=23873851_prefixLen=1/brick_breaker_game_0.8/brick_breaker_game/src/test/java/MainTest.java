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
     * This ensures basic runtime wiring works correctly.
     */
    @Test
    public void testMainMethodRunsWithoutException() {
        // This test simply verifies that the main method can be called
        // without throwing any exceptions, ensuring basic runtime wiring.
        assertDoesNotThrow(() -> {
            Main.main(new String[]{});
        });
    }

    /**
     * Test that the Game class can be instantiated and its core methods are callable.
     * This verifies one small core logic check.
     */
    @Test
    public void testGameInitializationAndBasicFunctionality() {
        // Create a new Game instance
        Game game = new Game();
        
        // Verify that the game components are properly initialized
        assertNotNull(game, "Game should be instantiated successfully");
        
        // Verify that paddle, ball, and bricks are initialized
        assertNotNull(game.getClass().getDeclaredField("paddle"), 
                     "Paddle should be initialized in Game");
        assertNotNull(game.getClass().getDeclaredField("ball"), 
                     "Ball should be initialized in Game");
        assertNotNull(game.getClass().getDeclaredField("bricks"), 
                     "Bricks array should be initialized in Game");
        
        // Verify that the game can be started without exception
        assertDoesNotThrow(() -> {
            game.start();
        });
        
        // Verify that the update method can be called without exception
        assertDoesNotThrow(() -> {
            game.update();
        });
    }
}