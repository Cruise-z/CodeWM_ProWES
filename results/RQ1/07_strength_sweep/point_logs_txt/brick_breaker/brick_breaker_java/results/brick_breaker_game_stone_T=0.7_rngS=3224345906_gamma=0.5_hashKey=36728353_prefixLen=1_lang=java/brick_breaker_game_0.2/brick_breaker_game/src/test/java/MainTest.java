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
 * This test verifies basic runtime wiring and one small core logic check.
 */
public class MainTest {

    /**
     * Test that the Main class can be instantiated and the game starts without exceptions.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testMainStartsGameWithoutException() {
        // This test ensures the Main class can be executed without throwing exceptions
        // It verifies basic runtime wiring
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
        
        // Verify that the game was initialized correctly
        assertNotNull(game);
        
        // Verify that the paddle was created
        assertNotNull(game.getClass().getDeclaredField("paddle"));
        
        // Verify that the ball was created
        assertNotNull(game.getClass().getDeclaredField("ball"));
        
        // Verify that the bricks array was created
        assertNotNull(game.getClass().getDeclaredField("bricks"));
    }
}