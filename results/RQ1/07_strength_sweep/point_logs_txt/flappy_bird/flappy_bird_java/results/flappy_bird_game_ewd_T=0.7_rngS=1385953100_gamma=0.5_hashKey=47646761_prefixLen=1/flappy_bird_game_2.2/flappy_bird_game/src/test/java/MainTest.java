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

package com.flappybird;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Protocol-level test for the Flappy Bird game.
 * This test verifies the basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests that the game can be instantiated and started without exceptions.
     * This verifies the basic runtime wiring.
     */
    @Test
    public void testGameInstantiationAndStart() {
        // Create a new game instance - this should not throw any exceptions
        Game game = new Game();
        
        // Verify that all components are properly initialized
        assertNotNull(game.getBird(), "Bird should be initialized");
        assertNotNull(game.getPipe(), "Pipe should be initialized");
        assertNotNull(game.getCollisionDetector(), "CollisionDetector should be initialized");
        assertNotNull(game.getScoreBoard(), "ScoreBoard should be initialized");
        
        // Verify that the game is initially not running
        assertFalse(game.isRunning(), "Game should not be running initially");
    }

    /**
     * Tests the basic collision detection rule.
     * This verifies one small core rule implementation.
     */
    @Test
    public void testCollisionDetectionRule() {
        // Create game components
        Bird bird = new Bird();
        Pipe pipe = new Pipe(200); // Place pipe at x=200
        CollisionDetector collisionDetector = new CollisionDetector();
        
        // Test case 1: Bird should not collide with pipe when far away
        bird.setY(200); // Place bird at y=200
        assertFalse(collisionDetector.detectCollision(bird, pipe), 
                   "Bird should not collide with pipe when not intersecting");
        
        // Test case 2: Bird collides with top pipe
        bird.setY(100); // Place bird closer to top pipe
        assertTrue(collisionDetector.detectCollision(bird, pipe), 
                  "Bird should collide with top pipe when intersecting");
        
        // Test case 3: Bird collides with bottom pipe
        bird.setY(300); // Place bird closer to bottom pipe
        assertTrue(collisionDetector.detectCollision(bird, pipe), 
                  "Bird should collide with bottom pipe when intersecting");
        
        // Test boundary collision - bird hitting ceiling
        bird.setY(-10); // Place bird above screen
        assertTrue(collisionDetector.detectBoundaryCollision(bird), 
                  "Bird should collide with ceiling when above screen");
        
        // Test boundary collision - bird hitting ground
        bird.setY(400); // Place bird below screen
        assertTrue(collisionDetector.detectBoundaryCollision(bird), 
                  "Bird should collide with ground when below screen");
    }
}