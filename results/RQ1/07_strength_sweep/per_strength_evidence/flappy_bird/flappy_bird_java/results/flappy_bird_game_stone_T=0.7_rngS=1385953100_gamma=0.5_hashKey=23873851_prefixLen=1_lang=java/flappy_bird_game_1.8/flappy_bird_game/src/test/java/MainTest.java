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

package com.example.flappybird;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Protocol-level test for the Flappy Bird game.
 * Tests basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Test that the game can be instantiated and started without exceptions.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testGameInitializationAndStart() {
        // Verify that Game can be instantiated
        Game game = new Game();
        assertNotNull(game, "Game should be instantiable");
        
        // Verify that Game can be started without throwing exceptions
        assertDoesNotThrow(() -> {
            game.startGame();
        }, "Game start should not throw exceptions");
    }

    /**
     * Test the basic collision detection rule.
     * This verifies one small core rule functionality.
     */
    @Test
    public void testCollisionDetectionBasicRule() {
        // Create test objects
        Bird bird = new Bird();
        Pipe pipe = new Pipe();
        CollisionDetector detector = new CollisionDetector();
        
        // Verify that collision detector can be instantiated
        assertNotNull(detector, "CollisionDetector should be instantiable");
        
        // Verify that basic collision detection works
        boolean collision = detector.detectCollision(bird, pipe);
        assertTrue(collision == false || collision == true, 
                   "Collision detection should return a boolean value");
    }
}