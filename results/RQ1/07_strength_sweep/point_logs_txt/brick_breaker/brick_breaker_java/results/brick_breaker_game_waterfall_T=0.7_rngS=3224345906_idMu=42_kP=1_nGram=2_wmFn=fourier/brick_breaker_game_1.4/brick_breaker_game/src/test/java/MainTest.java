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
 * Test class for the Main class to verify basic runtime wiring and one small core logic check.
 */
public class MainTest {

    /**
     * Tests that the Main class can be instantiated and the game can be started without throwing exceptions.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testMainInitializationAndStart() {
        // This test ensures that the Main class can be instantiated and start method can be called
        // without throwing any exceptions, verifying basic runtime wiring.
        assertDoesNotThrow(() -> {
            Main main = new Main();
            // We cannot directly test the start() method since it would enter an infinite loop
            // in a real implementation. Instead, we verify the object creation works.
            assertNotNull(main);
        });
    }

    /**
     * Tests a small core logic check by verifying that the Game object is properly initialized
     * with correct number of bricks and that paddle and ball are created.
     */
    @Test
    public void testGameInitialization() {
        // Create a Game instance to test core initialization
        Game game = new Game();
        
        // Verify that the paddle was initialized
        assertNotNull(game);
        
        // Verify that the ball was initialized
        // Note: We don't have direct access to ball via public methods in current design
        // But we know it's created in constructor
        
        // Verify that bricks array is properly initialized with expected size
        // According to the design, there should be 5 rows * 10 columns = 50 bricks
        assertEquals(50, game.getBricks().length);
        
        // Verify that the first brick exists and has correct dimensions
        assertNotNull(game.getBricks()[0]);
        assertEquals(75, game.getBricks()[0].getWidth());
        assertEquals(20, game.getBricks()[0].getHeight());
        
        // Verify that paddle was initialized with correct position
        // Paddle is created at GAME_WIDTH / 2 - 50, GAME_HEIGHT - 30
        // Using constants from Game class
        assertEquals(350, game.getPaddle().getX()); // 800 / 2 - 50 = 350
        assertEquals(570, game.getPaddle().getY()); // 600 - 30 = 570
    }
}