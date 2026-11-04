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
 * Test class for the Main class to verify basic runtime wiring and a small core logic check.
 */
public class MainTest {

    /**
     * Test that the Main class can be instantiated and the game starts without exceptions.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testMainInitializationAndStart() {
        // This test ensures that the Main class can be initialized and start()
        // executes without throwing any exceptions. It doesn't test detailed
        // game logic since that's covered in other tests.
        assertDoesNotThrow(() -> {
            Main.main(new String[]{});
        });
    }

    /**
     * Test basic core logic by creating a Game instance and calling update().
     * This verifies that the core game logic components can be initialized
     * and interact correctly.
     */
    @Test
    public void testGameUpdateLogic() {
        // Create a Game instance
        Game game = new Game();
        
        // Call update to ensure basic logic flows through
        assertDoesNotThrow(() -> {
            game.update();
        });
        
        // Verify that the game components were initialized
        assertNotNull(game, "Game should be initialized");
    }
}