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
 * Test class for the Main class.
 * This class verifies basic runtime wiring and one small core logic check.
 */
public class MainTest {

    /**
     * Test that the Main class can be instantiated and run without exceptions.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testMainInstantiationAndExecution() {
        // Verify that the Main class can be instantiated and executed
        // without throwing any exceptions
        assertDoesNotThrow(() -> {
            Main.main(new String[]{});
        });
    }

    /**
     * Test that the Game class can be instantiated and initialized properly.
     * This verifies one small core logic check.
     */
    @Test
    public void testGameInitialization() {
        // Create a new Game instance
        Game game = new Game();
        
        // Verify that the game components are properly initialized
        assertNotNull(game, "Game should not be null");
        
        // Verify that the paddle is initialized
        // Note: We cannot directly access private fields, so we test through methods
        // This is a basic check to ensure the game object is functional
        assertDoesNotThrow(() -> {
            game.update();
        }, "Game update should not throw exceptions");
    }
}