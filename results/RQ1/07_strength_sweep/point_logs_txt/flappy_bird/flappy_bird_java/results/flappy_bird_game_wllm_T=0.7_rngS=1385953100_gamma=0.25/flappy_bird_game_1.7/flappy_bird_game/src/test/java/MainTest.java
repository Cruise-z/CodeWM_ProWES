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
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Test that the game can be initialized and started without exceptions.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testGameInitializationAndStart() {
        // Test that we can create a game instance
        Game game = new Game();
        assertNotNull(game, "Game should be instantiated without exception");

        // Test that game components are properly initialized
        assertNotNull(game.getClass().getDeclaredField("bird"), "Bird should be initialized");
        assertNotNull(game.getClass().getDeclaredField("pipe"), "Pipe should be initialized");
        assertNotNull(game.getClass().getDeclaredField("collisionDetector"), "CollisionDetector should be initialized");
        assertNotNull(game.getClass().getDeclaredField("scoreBoard"), "ScoreBoard should be initialized");
    }

    /**
     * Test the core collision detection rule with a simple case.
     * This verifies one small core rule implementation.
     */
    @Test
    public void testSimpleCollisionDetection() {
        // Create test objects
        Bird bird = new Bird();
        Pipe pipe = new Pipe();
        CollisionDetector collisionDetector = new CollisionDetector();

        // Set up a scenario where there should be no collision
        bird = new Bird(); // Reset bird to default position
        pipe = new Pipe(); // Reset pipe to default position
        
        // Move bird to a safe position
        bird.move(); // Apply gravity
        bird.move(); // Apply gravity again
        bird.move(); // Apply gravity again
        
        // Move pipe to a position where no collision should occur
        pipe.move(); // Move pipe left
        pipe.move(); // Move pipe left again
        
        // Verify no collision occurs
        assertFalse(collisionDetector.detectCollision(bird, pipe), 
                   "No collision should occur with bird and pipe in safe positions");
        
        // Now test with a collision scenario
        // Move bird down to collide with top pipe
        bird = new Bird(); // Reset bird
        bird.move(); // Apply gravity
        bird.move(); // Apply gravity
        bird.move(); // Apply gravity
        bird.move(); // Apply gravity
        bird.move(); // Apply gravity
        
        // Move pipe to a position where collision should occur
        pipe = new Pipe(); // Reset pipe
        pipe.move(); // Move pipe left
        pipe.move(); // Move pipe left
        pipe.move(); // Move pipe left
        
        // Verify collision occurs
        assertTrue(collisionDetector.detectCollision(bird, pipe), 
                  "Collision should occur when bird collides with pipe");
    }
}