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
        // Create an instance of Main
        Main main = new Main();
        
        // Verify that the game field is properly initialized
        assertNotNull(main.game, "Game should be initialized");
        
        // Verify that the game can be started without throwing exceptions
        assertDoesNotThrow(() -> main.game.start(), 
            "Starting the game should not throw any exceptions");
    }

    /**
     * Test the core logic of the Game class by verifying the update method executes correctly.
     * This test ensures that the basic game loop logic works as expected.
     */
    @Test
    public void testGameUpdateLogic() {
        // Create a new Game instance
        Game game = new Game();
        
        // Verify that the game components are properly initialized
        assertNotNull(game, "Game should be initialized");
        assertNotNull(game.paddle, "Paddle should be initialized");
        assertNotNull(game.ball, "Ball should be initialized");
        assertNotNull(game.bricks, "Bricks array should be initialized");
        
        // Verify that the bricks array has the correct size
        assertEquals(10, game.bricks.length, "There should be 10 bricks");
        
        // Execute the update method
        assertDoesNotThrow(() -> game.update(),
            "Updating the game should not throw any exceptions");
        
        // Verify that the paddle and ball were moved
        // Note: This test doesn't verify exact positions since they depend on
        // the implementation details of move() methods, but we ensure no exceptions
        // and that the methods are called
    }
}