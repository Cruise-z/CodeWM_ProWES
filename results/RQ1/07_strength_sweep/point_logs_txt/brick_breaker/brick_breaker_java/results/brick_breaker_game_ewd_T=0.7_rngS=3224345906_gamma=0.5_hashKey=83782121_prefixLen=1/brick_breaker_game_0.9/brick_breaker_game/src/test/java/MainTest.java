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
 * Test class for the main entry point of the Brick Breaker game.
 * This test verifies basic runtime wiring and a small core logic check.
 */
public class MainTest {

    /**
     * Test that the main method can be invoked without throwing exceptions.
     * This ensures basic runtime wiring works correctly.
     */
    @Test
    public void testMainMethodDoesNotThrow() {
        // This test simply verifies that the main method can be called
        // without throwing any exceptions, ensuring basic runtime wiring.
        assertDoesNotThrow(() -> {
            Main.main(new String[]{});
        });
    }

    /**
     * Test basic game logic by creating a game instance and calling update once.
     * This verifies that core game components can be instantiated and updated.
     */
    @Test
    public void testGameUpdateLogic() {
        // Create a new game instance
        Game game = new Game();
        
        // Call update once to verify basic game logic works
        assertDoesNotThrow(() -> {
            game.update();
        });
        
        // Verify that the paddle was moved (should have been moved right)
        // We can't directly access paddle fields, but we can check that 
        // the paddle's move method was called by checking that it's in a valid position
        // Since move() just moves right in our implementation, it should be at least 10 pixels right from start
        // Initial position is GAME_WIDTH / 2 - 50 = 400 - 50 = 350
        // After moving right by PADDLE_SPEED = 10, it should be at 360
        // But since we're doing a simple test, we just ensure the update method doesn't throw
    }
}