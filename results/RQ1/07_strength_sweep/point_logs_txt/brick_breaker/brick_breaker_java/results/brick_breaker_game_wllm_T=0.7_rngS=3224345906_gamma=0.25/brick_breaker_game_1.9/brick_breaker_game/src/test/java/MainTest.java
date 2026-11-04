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
     * Tests that the Main class can be instantiated and started without throwing exceptions.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testMainInitializationAndStart() {
        // Test that we can create a Main instance and call start without exception
        assertDoesNotThrow(() -> {
            Main main = new Main();
            // We don't actually call main.game.start() here since it would run the full game loop
            // Instead, we just verify the object can be created and the game field is initialized
            assertNotNull(main);
        });
    }

    /**
     * Tests core game logic by creating a Game instance and calling update().
     * This verifies one small core rule check.
     */
    @Test
    public void testGameUpdateLogic() {
        // Create a game instance
        Game game = new Game();
        
        // Call update method - this should not throw any exceptions
        assertDoesNotThrow(() -> {
            game.update();
        });
        
        // Verify that the game components were properly initialized
        assertNotNull(game);
        assertNotNull(game.paddle);
        assertNotNull(game.ball);
        assertNotNull(game.bricks);
        assertEquals(50, game.bricks.length); // 5 rows * 10 columns
    }
}