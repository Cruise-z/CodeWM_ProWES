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
     * Test that the Main class can be instantiated and the game starts without exceptions.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testMainInitializationAndStart() {
        // This test ensures that the Main class can be initialized and start()
        // executes without throwing any exceptions. It doesn't test the actual game
        // logic, which is covered in other tests, but confirms that the basic
        // runtime setup works correctly.
        assertDoesNotThrow(() -> {
            Main.main(new String[]{});
        });
    }

    /**
     * Test basic core logic in the Game class.
     * Verifies that the game initializes properly and has the expected number of bricks.
     */
    @Test
    public void testGameInitialization() {
        // Create a game instance to test core initialization
        Game game = new Game();
        
        // Verify that the game has the correct number of bricks
        // According to the Game class constants:
        // BRICKS_PER_ROW = 10
        // BRICK_ROWS = 5
        // So total bricks should be 10 * 5 = 50
        assertEquals(50, game.getBricks().length, 
            "Game should have 50 bricks initialized");
        
        // Verify that the paddle and ball are properly initialized
        assertNotNull(game.getPaddle(), "Game should have a paddle");
        assertNotNull(game.getBall(), "Game should have a ball");
    }
}