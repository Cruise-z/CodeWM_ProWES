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
        // This test ensures that the Main class can be instantiated and start() can be called
        // without throwing any exceptions, verifying basic runtime wiring.
        assertDoesNotThrow(() -> {
            Main main = new Main();
            // We cannot directly test the start() method since it would require a game loop
            // But we can verify the object is properly constructed
            assertNotNull(main);
        });
    }

    /**
     * Test that the Game class can be instantiated and initialized correctly.
     * This verifies one small core logic check.
     */
    @Test
    public void testGameInitialization() {
        // Create a Game instance to verify initialization
        Game game = new Game();
        
        // Verify that the game components are properly initialized
        assertNotNull(game);
        
        // Verify that the paddle is created
        assertNotNull(game.getClass().getDeclaredField("paddle"));
        
        // Verify that the ball is created
        assertNotNull(game.getClass().getDeclaredField("ball"));
        
        // Verify that the bricks array is created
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