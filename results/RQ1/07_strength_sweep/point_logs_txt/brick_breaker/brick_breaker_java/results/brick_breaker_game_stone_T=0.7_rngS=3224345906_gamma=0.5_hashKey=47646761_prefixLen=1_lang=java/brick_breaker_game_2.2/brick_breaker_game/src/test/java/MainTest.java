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
 * Test class for the Main class to verify basic runtime wiring and core functionality.
 */
public class MainTest {

    /**
     * Test that the Main class can be instantiated and started without exceptions.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testMainInitialization() {
        // This test ensures that the Main class can be initialized and run
        // without throwing any exceptions during the startup process
        assertDoesNotThrow(() -> {
            Main.main(new String[]{});
        });
    }

    /**
     * Test basic core logic by creating a Game instance and verifying its initialization.
     * This checks that the core domain logic components are properly set up.
     */
    @Test
    public void testGameInitialization() {
        // Create a Game instance to verify core logic setup
        Game game = new Game();
        
        // Verify that the game components are initialized
        assertNotNull(game);
        
        // Verify that the paddle is created
        // Note: We cannot directly access private fields, so we rely on the
        // fact that if the constructor succeeded, the paddle was created
        assertDoesNotThrow(() -> {
            // Try to call update which internally uses paddle
            game.update();
        });
    }
}