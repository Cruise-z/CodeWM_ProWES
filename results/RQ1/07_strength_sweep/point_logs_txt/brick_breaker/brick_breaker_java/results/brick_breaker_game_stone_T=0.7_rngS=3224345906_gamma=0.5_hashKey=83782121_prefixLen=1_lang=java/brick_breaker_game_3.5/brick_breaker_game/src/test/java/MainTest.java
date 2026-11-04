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
     * Tests that the Main class can be instantiated and the game can be started without exceptions.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testMainInstantiationAndStart() {
        assertDoesNotThrow(() -> {
            Main main = new Main();
            // Since Game.start() doesn't contain actual game loop in this implementation,
            // we're just verifying that it doesn't throw an exception
            main.game = new Game();
            main.game.start();
        });
    }

    /**
     * Tests a small core logic check: that the Game class properly initializes its bricks.
     * Verifies that the bricks array is correctly populated with the expected number of bricks.
     */
    @Test
    public void testGameInitialization() {
        Game game = new Game();
        
        // Verify that the bricks array is initialized
        assertNotNull(game);
        
        // Verify that there are the correct number of bricks (5 rows * 10 columns = 50)
        assertEquals(50, game.getBricks().length);
        
        // Verify that all bricks are initially not destroyed
        for (Brick brick : game.getBricks()) {
            assertNotNull(brick);
            assertFalse(brick.isDestroyed());
        }
    }
}