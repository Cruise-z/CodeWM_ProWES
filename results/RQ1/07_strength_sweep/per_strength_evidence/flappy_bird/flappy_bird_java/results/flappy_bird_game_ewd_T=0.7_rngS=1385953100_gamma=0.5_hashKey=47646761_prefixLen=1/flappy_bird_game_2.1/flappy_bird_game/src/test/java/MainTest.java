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
        assertNotNull(game.getBird());
        assertNotNull(game.getPipe());
        assertNotNull(game.getCollisionDetector());
        assertNotNull(game.getScoreBoard());
        
        // Verify initial game state
        assertFalse(game.isRunning());
    }

    /**
     * Tests the basic collision detection rule.
     * This verifies one small core rule functionality.
     */
    @Test
    public void testBasicCollisionDetection() {
        // Create game components
        Bird bird = new Bird();
        Pipe pipe = new Pipe(100);
        CollisionDetector detector = new CollisionDetector();
        
        // Test case 1: Bird should not collide with pipe at initial position
        assertFalse(detector.detectCollision(bird, pipe), 
                   "Bird should not collide with pipe at initial position");
        
        // Test case 2: Bird should not collide with boundary at initial position
        assertFalse(detector.detectBoundaryCollision(bird),
                   "Bird should not collide with boundaries at initial position");
        
        // Move bird down to simulate collision with ground
        bird.setY(400); // Bird's bottom reaches the ground
        
        // Test case 3: Bird should collide with ground
        assertTrue(detector.detectBoundaryCollision(bird),
                  "Bird should collide with ground");
        
        // Move bird up to simulate collision with ceiling
        bird.setY(-10); // Bird's top goes above ceiling
        
        // Test case 4: Bird should collide with ceiling
        assertTrue(detector.detectBoundaryCollision(bird),
                  "Bird should collide with ceiling");
    }
}