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
     * Test that the Main class can be instantiated and the game starts without exceptions.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testMainInitializationAndStart() {
        // This test ensures that the Main class can be initialized and start()
        // method can be called without throwing exceptions
        assertDoesNotThrow(() -> {
            Main.main(new String[]{});
        }, "Main class should start without exceptions");
    }

    /**
     * Test basic core logic by creating a Game instance and calling update().
     * This verifies that core game logic can run without exceptions.
     */
    @Test
    public void testGameUpdateLogic() {
        // Create a Game instance
        Game game = new Game();
        
        // Call update method - this should not throw any exceptions
        assertDoesNotThrow(() -> {
            game.update();
        }, "Game update method should execute without exceptions");
    }
}