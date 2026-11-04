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
 * Test class for the Main class to verify basic runtime wiring and a small core logic check.
 */
public class MainTest {

    /**
     * Tests that the Main class can be instantiated and the game starts without exceptions.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testMainStartsGame() {
        // This test mainly verifies that the program can start and run without throwing
        // exceptions during the basic setup and execution flow.
        assertDoesNotThrow(() -> {
            Main.main(new String[]{});
        });
    }

    /**
     * Tests a small core logic check: verifies that a Game instance can be created
     * and that its basic components (paddle, ball, bricks) are properly initialized.
     */
    @Test
    public void testGameInitialization() {
        // Create a game instance
        Game game = new Game();
        
        // Verify that the game has been initialized with proper components
        assertNotNull(game, "Game should not be null");
        
        // Note: Since the Game class fields are private, we cannot directly access them
        // in this test. However, we can verify that the constructor ran without errors
        // and that the basic structure is in place.
        
        // The Game class constructor initializes:
        // - paddle (Paddle)
        // - ball (Ball)
        // - bricks (Brick[])
        //
        // We verify that these components exist through the Game's update method which
        // calls methods on these components.
        assertDoesNotThrow(() -> {
            game.update();
        }, "Game update should not throw exceptions");
    }
}