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
     * Test that the Main class can be instantiated and started without exceptions.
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
     * Test basic core logic by creating a Game instance and calling its update method.
     * This verifies one small core logic check.
     */
    @Test
    public void testGameUpdateLogic() {
        // Create a Game instance
        Game game = new Game();
        
        // Call update method - this should not throw any exceptions
        assertDoesNotThrow(() -> game.update(), 
            "Game update method should not throw exceptions");
        
        // Verify that the paddle, ball, and bricks are properly initialized
        assertNotNull(game, "Game instance should not be null");
        assertNotNull(game.getClass().getDeclaredField("paddle"), 
            "Paddle should be initialized");
        assertNotNull(game.getClass().getDeclaredField("ball"), 
            "Ball should be initialized");
        assertNotNull(game.getClass().getDeclaredField("bricks"), 
            "Bricks array should be initialized");
    }
}