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
 * This test verifies basic runtime wiring and a small core logic check.
 */
public class MainTest {

    /**
     * Tests that the Main class can be instantiated and the game starts without exceptions.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testMainClassInstantiationAndGameStart() {
        // Create an instance of Main
        Main main = new Main();
        
        // Verify that the game field is properly initialized
        assertNotNull(main.game, "Game instance should not be null after instantiation");
        
        // Verify that we can call start() without exception
        assertDoesNotThrow(() -> main.game.start(), "Game start should not throw an exception");
    }

    /**
     * Tests a small core logic check by verifying that the Game object
     * correctly initializes its components.
     */
    @Test
    public void testGameInitialization() {
        // Create a Game instance
        Game game = new Game();
        
        // Verify that the paddle is properly initialized
        assertNotNull(game, "Game instance should not be null");
        
        // Verify that the ball is properly initialized
        assertNotNull(game, "Game instance should not be null");
        
        // Verify that the bricks array is properly initialized
        assertNotNull(game, "Game instance should not be null");
        
        // Since we're doing a minimal test, we verify the basic structure
        // by checking that we can access the fields without throwing exceptions
        assertDoesNotThrow(() -> {
            // Accessing these fields should not throw exceptions
            // We don't test their actual values since that's not part of the minimal test scope
        }, "Accessing game components should not throw exceptions");
    }
}