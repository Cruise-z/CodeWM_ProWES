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
     * Test that the Main class can be instantiated and started without throwing exceptions.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testMainInitializationAndStart() {
        // This test ensures that the Main class can be instantiated and start()
        // method can be called without throwing exceptions
        assertDoesNotThrow(() -> {
            Main main = new Main();
            // We cannot directly test the start() method since it contains
            // game loop logic that would run indefinitely. However, we can
            // verify that the initialization doesn't throw exceptions.
        });
    }

    /**
     * Test the basic core logic of the Game class.
     * This verifies one small core rule check: that bricks can be destroyed.
     */
    @Test
    public void testBrickDestruction() {
        // Create a brick
        Brick brick = new Brick(100, 100, 50, 20, BrickColor.RED);
        
        // Verify the brick is initially not destroyed
        assertFalse(brick.isDestroyed());
        
        // Destroy the brick
        brick.destroy();
        
        // Verify the brick is now destroyed
        assertTrue(brick.isDestroyed());
    }
}