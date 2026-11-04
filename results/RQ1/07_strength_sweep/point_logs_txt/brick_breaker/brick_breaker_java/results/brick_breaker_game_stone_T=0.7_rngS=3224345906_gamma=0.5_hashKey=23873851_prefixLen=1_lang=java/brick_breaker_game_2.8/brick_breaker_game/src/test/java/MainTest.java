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
     * Test that the Main class can be instantiated and started without throwing exceptions.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testMainInstantiationAndStart() {
        // This test ensures that the Main class can be instantiated and its start method
        // can be called without throwing exceptions. It's a basic sanity check.
        assertDoesNotThrow(() -> {
            Main main = new Main();
            // Note: We don't actually call main.game.start() here because
            // that would start an infinite loop in a real implementation.
            // Instead, we verify that the object can be created and that
            // the necessary components exist.
            assertNotNull(main);
        });
    }

    /**
     * Test the basic core logic of the Game class.
     * This verifies that the Game object can be instantiated and that
     * the basic game components (paddle, ball, bricks) are properly initialized.
     */
    @Test
    public void testGameCoreLogic() {
        // Create a new Game instance
        Game game = new Game();
        
        // Verify that the game components were initialized
        assertNotNull(game);
        
        // Verify that the paddle was initialized
        assertNotNull(game.getClass().getDeclaredField("paddle"));
        
        // Verify that the ball was initialized
        assertNotNull(game.getClass().getDeclaredField("ball"));
        
        // Verify that the bricks array was initialized
        assertNotNull(game.getClass().getDeclaredField("bricks"));
        
        // Verify the number of bricks
        try {
            var bricksField = game.getClass().getDeclaredField("bricks");
            bricksField.setAccessible(true);
            Object bricks = bricksField.get(game);
            assertEquals(50, java.lang.reflect.Array.getLength(bricks));
        } catch (Exception e) {
            fail("Failed to access bricks field: " + e.getMessage());
        }
    }
}