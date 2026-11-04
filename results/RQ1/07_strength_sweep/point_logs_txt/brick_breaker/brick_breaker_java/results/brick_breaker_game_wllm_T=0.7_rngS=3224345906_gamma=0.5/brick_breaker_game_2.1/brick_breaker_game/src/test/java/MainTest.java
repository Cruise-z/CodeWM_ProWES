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
     * Tests that the Main class can be instantiated and the game can be started without exceptions.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testMainInstantiationAndGameStart() {
        // Create Main instance - this should not throw any exceptions
        Main main = new Main();
        
        // Verify that the game field is properly initialized
        assertNotNull(main.game, "Game should be initialized in Main");
        
        // Verify that the game is of the correct type
        assertTrue(main.game instanceof Game, "Game field should be an instance of Game class");
    }

    /**
     * Tests a small core logic check by verifying that the Game object can be created
     * and that its basic components (paddle, ball, bricks) are initialized correctly.
     */
    @Test
    public void testGameInitialization() {
        // Create a Game instance directly
        Game game = new Game();
        
        // Verify that the paddle is initialized
        assertNotNull(game.paddle, "Paddle should be initialized in Game");
        
        // Verify that the ball is initialized
        assertNotNull(game.ball, "Ball should be initialized in Game");
        
        // Verify that the bricks array is initialized
        assertNotNull(game.bricks, "Bricks array should be initialized in Game");
        
        // Verify that the bricks array has the correct size
        assertEquals(50, game.bricks.length, "Bricks array should have 50 elements (5 rows * 10 columns)");
        
        // Verify that the first brick is initialized (at least one brick should exist)
        assertNotNull(game.bricks[0], "First brick should be initialized");
        
        // Verify that the paddle has correct dimensions
        assertEquals(100, game.paddle.getWidth(), "Paddle width should be 100");
        assertEquals(10, game.paddle.getHeight(), "Paddle height should be 10");
        
        // Verify that the ball has correct radius
        assertEquals(10, game.ball.getRadius(), "Ball radius should be 10");
    }
}