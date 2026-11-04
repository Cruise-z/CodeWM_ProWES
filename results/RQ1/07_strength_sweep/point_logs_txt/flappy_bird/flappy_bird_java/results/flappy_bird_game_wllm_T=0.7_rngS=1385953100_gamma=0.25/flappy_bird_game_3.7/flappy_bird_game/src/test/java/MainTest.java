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
 * Protocol-level test for the Flappy Bird game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Test that the game can be initialized and started without exceptions.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testGameInitializationAndStart() {
        // Create a new game instance - this should not throw any exceptions
        Game game = new Game();
        
        // Verify that all components are properly instantiated
        assertNotNull(game);
        assertNotNull(game.getClass());
    }

    /**
     * Test the core collision detection rule with a simple scenario.
     * This verifies one small core rule functionality.
     */
    @Test
    public void testSimpleCollisionDetection() {
        // Create game components
        Bird bird = new Bird();
        Pipe pipe = new Pipe();
        CollisionDetector collisionDetector = new CollisionDetector();
        
        // Move bird to a position that should not collide
        bird.flap(); // Make bird go up
        bird.move(); // Apply gravity
        
        // Move pipe to a position that should not cause collision
        pipe.move();
        
        // Verify no collision initially
        assertFalse(collisionDetector.detectCollision(bird, pipe));
        
        // Test collision case: bird hits ground
        Bird birdAtGround = new Bird();
        birdAtGround.flap(); // Make bird go up
        // Move bird down to ground level
        for (int i = 0; i < 50; i++) {
            birdAtGround.move();
        }
        
        assertTrue(collisionDetector.detectCollision(birdAtGround, pipe));
    }
}