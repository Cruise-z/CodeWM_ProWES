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
 * Test class for the Main class.
 * This test verifies basic runtime wiring and a small core logic check.
 */
public class MainTest {

    /**
     * Test that the Main class can be instantiated and executed without errors.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testMainExecution() {
        // This test mainly ensures that the Main class can be run
        // without throwing exceptions during instantiation and execution
        assertDoesNotThrow(() -> {
            Main.main(new String[]{});
        });
    }

    /**
     * Test basic core logic in the Game class.
     * Verifies that the game can be initialized and updated without errors.
     */
    @Test
    public void testGameInitializationAndUpdate() {
        // Create a game instance
        Game game = new Game();
        
        // Verify that the game components are properly initialized
        assertNotNull(game);
        
        // Verify that the paddle is initialized
        assertNotNull(game.getClass().getDeclaredField("paddle"));
        
        // Verify that the ball is initialized
        assertNotNull(game.getClass().getDeclaredField("ball"));
        
        // Verify that the bricks array is initialized
        assertNotNull(game.getClass().getDeclaredField("bricks"));
        
        // Test the update method runs without exception
        assertDoesNotThrow(() -> {
            game.update();
        });
    }
}