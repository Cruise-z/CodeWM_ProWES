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
 * Test class for the Main class to verify basic runtime wiring and core functionality.
 */
public class MainTest {

    /**
     * Test that the Main class can be instantiated and the game starts without exceptions.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testMainInitializationAndStart() {
        // This test verifies that the Main class can be executed without throwing exceptions
        // and that the game starts properly
        
        assertDoesNotThrow(() -> {
            // Create an instance of Main (this will create and start the game)
            Main.main(new String[]{});
        }, "Main class should start without throwing exceptions");
    }

    /**
     * Test basic core logic by checking if Game can be instantiated and its methods can be called.
     * This verifies one small core logic check.
     */
    @Test
    public void testGameBasicFunctionality() {
        // Verify that Game can be instantiated
        Game game = new Game();
        assertNotNull(game, "Game instance should not be null");
        
        // Verify that the game can be started (no exception should be thrown)
        assertDoesNotThrow(() -> {
            game.start();
        }, "Game start should not throw exceptions");
        
        // Verify that update method can be called
        assertDoesNotThrow(() -> {
            game.update();
        }, "Game update should not throw exceptions");
    }
}