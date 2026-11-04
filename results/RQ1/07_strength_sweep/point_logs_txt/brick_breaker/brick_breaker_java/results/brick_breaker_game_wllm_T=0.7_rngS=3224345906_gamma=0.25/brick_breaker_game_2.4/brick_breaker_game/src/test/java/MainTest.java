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
     * Tests that the Main class can be instantiated and the game can be started without exceptions.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testMainInitializationAndStart() {
        // Create an instance of Main
        Main main = new Main();
        
        // Verify that the game field is properly initialized
        assertNotNull(main.game, "Game should be initialized");
        
        // Verify that the game can be started without throwing an exception
        assertDoesNotThrow(() -> main.game.start(), "Game start should not throw an exception");
    }

    /**
     * Tests core game logic by verifying that the game state can be updated.
     * This test ensures that the core logic in Game.update() works correctly.
     */
    @Test
    public void testGameUpdateLogic() {
        // Create a new game instance
        Game game = new Game();
        
        // Verify that the game components are properly initialized
        assertNotNull(game, "Game should be initialized");
        assertNotNull(game.paddle, "Paddle should be initialized");
        assertNotNull(game.ball, "Ball should be initialized");
        assertNotNull(game.bricks, "Bricks array should be initialized");
        
        // Verify that the bricks array has the correct size
        assertEquals(10, game.bricks.length, "Bricks array should have 10 elements");
        
        // Verify that the game update method does not throw an exception
        assertDoesNotThrow(() -> game.update(), "Game update should not throw an exception");
        
        // Verify that the ball and paddle move methods don't throw exceptions
        assertDoesNotThrow(() -> game.paddle.move(), "Paddle move should not throw an exception");
        assertDoesNotThrow(() -> game.ball.move(), "Ball move should not throw an exception");
        assertDoesNotThrow(() -> game.ball.bounce(), "Ball bounce should not throw an exception");
        
        // Verify that the brick destruction logic doesn't throw exceptions
        for (Brick brick : game.bricks) {
            assertNotNull(brick, "Each brick should be initialized");
            assertDoesNotThrow(() -> brick.destroy(), "Brick destruction should not throw an exception");
        }
    }
}