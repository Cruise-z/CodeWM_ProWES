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
     * Tests that the Main class can be instantiated and started without exceptions.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testMainInitializationAndStart() {
        // Create an instance of Main
        Main main = new Main();
        
        // Verify that the game field is properly initialized
        assertNotNull(main.game, "Game instance should be initialized");
        
        // Verify that the game is of the correct type
        assertTrue(main.game instanceof Game, "Game instance should be of type Game");
    }

    /**
     * Tests basic core logic by creating a Game instance and calling update().
     * This verifies one small core rule check.
     */
    @Test
    public void testGameUpdate() {
        // Create a new Game instance
        Game game = new Game();
        
        // Call update method - this should not throw any exceptions
        assertDoesNotThrow(() -> game.update(), "Update method should not throw exceptions");
        
        // Verify that the game components are properly initialized
        assertNotNull(game.paddle, "Paddle should be initialized");
        assertNotNull(game.ball, "Ball should be initialized");
        assertNotNull(game.bricks, "Bricks array should be initialized");
        
        // Verify that the bricks array has the expected number of elements
        assertEquals(50, game.bricks.length, "Bricks array should contain 50 elements");
        
        // Verify that the initial ball position is correct
        assertEquals(400.0, game.ball.getX(), "Ball X position should be initialized correctly");
        assertEquals(300.0, game.ball.getY(), "Ball Y position should be initialized correctly");
        
        // Verify that the initial paddle position is correct
        assertEquals(350.0, game.paddle.getX(), "Paddle X position should be initialized correctly");
        assertEquals(550.0, game.paddle.getY(), "Paddle Y position should be initialized correctly");
    }
}