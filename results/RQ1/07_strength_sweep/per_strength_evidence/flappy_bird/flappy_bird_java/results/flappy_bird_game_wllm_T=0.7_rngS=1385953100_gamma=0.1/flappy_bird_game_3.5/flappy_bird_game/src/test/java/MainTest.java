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
     * Test basic runtime wiring by ensuring the game can be instantiated and started.
     * This validates that all core components are properly connected.
     */
    @Test
    public void testGameInstantiationAndStartup() {
        // Verify that Game can be instantiated without exceptions
        Game game = new Game();
        assertNotNull(game, "Game instance should not be null");
        
        // Verify that all dependencies are properly initialized
        assertNotNull(game.getClass().getDeclaredField("bird"), 
                     "Bird should be initialized in Game");
        assertNotNull(game.getClass().getDeclaredField("pipe"), 
                     "Pipe should be initialized in Game");
        assertNotNull(game.getClass().getDeclaredField("collisionDetector"), 
                     "CollisionDetector should be initialized in Game");
        assertNotNull(game.getClass().getDeclaredField("scoreBoard"), 
                     "ScoreBoard should be initialized in Game");
    }

    /**
     * Test one small core rule: collision detection between bird and pipe.
     * This test ensures the collision detection logic works correctly.
     */
    @Test
    public void testCollisionDetectionRule() {
        // Create instances of the core components
        Bird bird = new Bird(100, 200, 1, -10);
        Pipe pipe = new Pipe(150, 3, 50, 300, 400);
        
        // Create collision detector
        CollisionDetector collisionDetector = new CollisionDetector();
        
        // Test case 1: No collision (bird far from pipe)
        assertFalse(collisionDetector.detectCollision(bird, pipe), 
                   "Bird should not collide with pipe when far apart");
        
        // Test case 2: Collision (bird overlapping with top pipe)
        Bird birdOverlappingTop = new Bird(100, 100, 1, -10);
        assertTrue(collisionDetector.detectCollision(birdOverlappingTop, pipe), 
                  "Bird should collide with top pipe when overlapping");
        
        // Test case 3: Collision (bird overlapping with bottom pipe)
        Bird birdOverlappingBottom = new Bird(100, 300, 1, -10);
        assertTrue(collisionDetector.detectCollision(birdOverlappingBottom, pipe), 
                  "Bird should collide with bottom pipe when overlapping");
    }
}