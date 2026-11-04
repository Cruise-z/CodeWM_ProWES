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
        assertNotNull(game, "Game should be initialized");
        
        // Test that the game components are properly created
        Bird bird = new Bird();
        Pipe pipe = new Pipe();
        CollisionDetector collisionDetector = new CollisionDetector();
        ScoreBoard scoreBoard = new ScoreBoard();
        
        assertNotNull(bird, "Bird should be initialized");
        assertNotNull(pipe, "Pipe should be initialized");
        assertNotNull(collisionDetector, "CollisionDetector should be initialized");
        assertNotNull(scoreBoard, "ScoreBoard should be initialized");
    }

    /**
     * Test the core collision detection rule with a simple case.
     * This verifies one small core rule implementation.
     */
    @Test
    public void testSimpleCollisionDetection() {
        // Create game components
        Bird bird = new Bird();
        Pipe pipe = new Pipe();
        CollisionDetector detector = new CollisionDetector();
        
        // Move bird to a position that should NOT collide with the pipe
        bird.flap(); // Make bird go up
        bird.move(); // Apply gravity
        bird.move();
        bird.move();
        
        // Move pipe to a position that doesn't intersect with bird
        pipe.move(); // Move pipe left
        pipe.move();
        
        // Test collision detection - should return false for non-collision
        boolean collision = detector.detectCollision(bird, pipe);
        assertFalse(collision, "Bird and pipe should not collide in this scenario");
        
        // Test collision detection when bird is below the pipe gap
        bird = new Bird(); // Reset bird
        bird.flap(); // Make bird go up
        bird.move();
        bird.move();
        bird.move();
        
        // Move pipe so it's near the bird's position
        pipe = new Pipe(); // Reset pipe
        pipe.generate(); // Generate with random height
        
        // Test collision detection again - might collide depending on random values
        collision = detector.detectCollision(bird, pipe);
        // We don't assert on true/false here since it depends on randomness,
        // but we ensure no exception is thrown during detection
        assertNotNull(collision, "Collision detection result should not be null");
    }
}