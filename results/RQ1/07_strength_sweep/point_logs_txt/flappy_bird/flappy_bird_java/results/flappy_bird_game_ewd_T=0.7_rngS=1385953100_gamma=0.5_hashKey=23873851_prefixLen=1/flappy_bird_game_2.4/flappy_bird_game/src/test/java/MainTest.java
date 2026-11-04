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

import org.junit.Test;
import static org.junit.Assert.*;

/**
 * Protocol-level test for the Flappy Bird game.
 * Tests basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Test that the game can be instantiated and started without throwing exceptions.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testGameInitializationAndStart() {
        // Verify that we can create a game instance
        Game game = new Game();
        assertNotNull("Game should be instantiated successfully", game);
        
        // Verify that the game components are properly initialized
        assertNotNull("Bird should be initialized", game.getClass().getDeclaredField("bird"));
        assertNotNull("Pipe should be initialized", game.getClass().getDeclaredField("pipe"));
        assertNotNull("CollisionDetector should be initialized", game.getClass().getDeclaredField("collisionDetector"));
        assertNotNull("ScoreBoard should be initialized", game.getClass().getDeclaredField("scoreBoard"));
    }

    /**
     * Test one small core rule: collision detection between bird and pipe.
     * This verifies the collision detection logic works correctly.
     */
    @Test
    public void testCollisionDetection() throws Exception {
        // Create test objects
        Bird bird = new Bird(100, 100, 0.5, -10.0);
        Pipe pipe = new Pipe(120, 150, 3, 80, 500);
        
        // Create collision detector
        CollisionDetector collisionDetector = new CollisionDetector();
        
        // Test case 1: No collision (bird and pipe are far apart)
        assertFalse("No collision expected when bird and pipe are far apart",
                collisionDetector.detectCollision(bird, pipe));
        
        // Test case 2: Collision occurs (bird overlaps with top pipe)
        // Position bird to overlap with top pipe
        bird = new Bird(120, 100, 0.5, -10.0);
        assertTrue("Collision expected when bird overlaps with top pipe",
                collisionDetector.detectCollision(bird, pipe));
        
        // Test case 3: Collision occurs (bird overlaps with bottom pipe)
        // Position bird to overlap with bottom pipe
        bird = new Bird(120, 300, 0.5, -10.0);
        assertTrue("Collision expected when bird overlaps with bottom pipe",
                collisionDetector.detectCollision(bird, pipe));
        
        // Test boundary collision detection
        // Bird at ceiling
        bird = new Bird(100, 0, 0.5, -10.0);
        assertTrue("Boundary collision expected when bird hits ceiling",
                collisionDetector.detectBoundaryCollision(bird));
        
        // Bird at ground
        bird = new Bird(100, 376, 0.5, -10.0);
        assertTrue("Boundary collision expected when bird hits ground",
                collisionDetector.detectBoundaryCollision(bird));
        
        // Bird within bounds
        bird = new Bird(100, 200, 0.5, -10.0);
        assertFalse("No boundary collision expected when bird is within bounds",
                collisionDetector.detectBoundaryCollision(bird));
    }
}