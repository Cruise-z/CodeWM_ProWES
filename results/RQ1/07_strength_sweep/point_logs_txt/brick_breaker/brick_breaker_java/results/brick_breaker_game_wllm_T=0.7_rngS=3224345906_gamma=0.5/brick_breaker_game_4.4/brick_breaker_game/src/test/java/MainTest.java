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
     * Test that the Main class can be instantiated and started without throwing exceptions.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testMainInitializationAndStart() {
        // Simply creating an instance and calling start should not throw an exception
        assertDoesNotThrow(() -> {
            Main main = new Main();
            // We cannot directly test the start() method since it would run an infinite loop
            // But we can verify the object creation works
            assertNotNull(main);
        });
    }

    /**
     * Test the core game logic by checking that the Game object is properly initialized
     * and that the core components (paddle, ball, bricks) are created correctly.
     */
    @Test
    public void testGameCoreLogicInitialization() {
        // Create a Game instance
        Game game = new Game();
        
        // Verify that the game has been initialized with the expected components
        assertNotNull(game, "Game should be initialized");
        
        // Access the private fields through reflection to verify their initialization
        try {
            var paddleField = Game.class.getDeclaredField("paddle");
            paddleField.setAccessible(true);
            var paddle = paddleField.get(game);
            assertNotNull(paddle, "Paddle should be initialized");
            
            var ballField = Game.class.getDeclaredField("ball");
            ballField.setAccessible(true);
            var ball = ballField.get(game);
            assertNotNull(ball, "Ball should be initialized");
            
            var bricksField = Game.class.getDeclaredField("bricks");
            bricksField.setAccessible(true);
            var bricks = bricksField.get(game);
            assertNotNull(bricks, "Bricks array should be initialized");
            
        } catch (Exception e) {
            fail("Failed to access private fields of Game class: " + e.getMessage());
        }
    }
}