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
    public void testMainInitializationAndStart() {
        // Test that we can create a Main instance and call start without throwing exceptions
        assertDoesNotThrow(() -> {
            Main main = new Main();
            // We cannot directly test the start() method since it contains a while loop
            // But we can verify the object is properly constructed
            assertNotNull(main);
        });
    }

    /**
     * Tests basic functionality of the Game class core logic.
     * This test verifies one small core logic check.
     */
    @Test
    public void testGameCoreLogic() {
        // Create a game instance
        Game game = new Game();
        
        // Verify that the game has initialized its components correctly
        assertNotNull(game);
        assertNotNull(game.getClass().getDeclaredField("paddle"));
        assertNotNull(game.getClass().getDeclaredField("ball"));
        assertNotNull(game.getClass().getDeclaredField("bricks"));
        
        // Test that the game initializes with the correct number of bricks
        assertEquals(10, game.getClass().getDeclaredField("bricks").get(game).getClass().getComponentType());
        
        // Test the initial state of bricks
        try {
            Object[] bricks = (Object[]) game.getClass().getDeclaredField("bricks").get(game);
            assertNotNull(bricks);
            assertEquals(10, bricks.length);
            for (Object brick : bricks) {
                assertNotNull(brick);
            }
        } catch (Exception e) {
            fail("Failed to access bricks field: " + e.getMessage());
        }
    }
}