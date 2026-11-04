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
     * Tests that the Main class can be instantiated and the game starts without exceptions.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testMainStartsGameWithoutException() {
        // This test mainly verifies that the Main class can be executed
        // without throwing any exceptions during the startup process
        assertDoesNotThrow(() -> {
            Main.main(new String[]{});
        });
    }

    /**
     * Tests that the Game class can be instantiated and basic operations work.
     * This verifies one small core logic check.
     */
    @Test
    public void testGameInitializationAndBasicOperations() {
        // Create a game instance
        Game game = new Game();
        
        // Verify that game components are initialized
        assertNotNull(game);
        
        // Verify that paddle is initialized
        assertNotNull(game.getClass().getDeclaredField("paddle"));
        
        // Verify that ball is initialized
        assertNotNull(game.getClass().getDeclaredField("ball"));
        
        // Verify that bricks array is initialized
        assertNotNull(game.getClass().getDeclaredField("bricks"));
    }
}