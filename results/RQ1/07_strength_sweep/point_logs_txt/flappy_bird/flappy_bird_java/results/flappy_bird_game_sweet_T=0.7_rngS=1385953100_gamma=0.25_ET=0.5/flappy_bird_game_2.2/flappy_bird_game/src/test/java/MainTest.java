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
     * Tests that the game can be instantiated and started without throwing exceptions.
     * This validates the basic runtime wiring of the game components.
     */
    @Test
    public void testGameInitializationAndStart() {
        // Create a new game instance - this should not throw any exceptions
        Game game = new Game();
        
        // Verify that all components are properly initialized
        assertNotNull(game);
        
        // Since we cannot easily test the full game loop without UI,
        // we'll at least verify that the objects are correctly created
        Bird bird = new Bird();
        Pipe pipe = new Pipe();
        CollisionDetector collisionDetector = new CollisionDetector();
        ScoreBoard scoreBoard = new ScoreBoard();
        
        // Verify individual component initialization
        assertNotNull(bird);
        assertNotNull(pipe);
        assertNotNull(collisionDetector);
        assertNotNull(scoreBoard);
        
        // Test basic bird functionality
        assertEquals(100, bird.getXPosition());
        assertEquals(300, bird.getYPosition());
        assertEquals(0, bird.getVelocity());
        
        // Test basic pipe functionality
        assertEquals(400, pipe.getXPosition());
        assertEquals(200, pipe.getTopPipeHeight());
        assertEquals(200, pipe.getBottomPipeHeight());
        assertEquals(150, pipe.getGapSize());
        assertEquals(3, pipe.getSpeed());
        
        // Test basic collision detection setup
        assertFalse(collisionDetector.detectCollision(bird, pipe));
        
        // Test basic score board functionality
        assertEquals(0, scoreBoard.getScore());
    }

    /**
     * Tests a small core rule: collision detection between bird and pipe.
     * This test ensures that the collision detection logic works correctly
     * with specific known values.
     */
    @Test
    public void testCollisionDetectionRule() {
        // Create test instances
        Bird bird = new Bird();
        Pipe pipe = new Pipe();
        CollisionDetector detector = new CollisionDetector();
        
        // Test case 1: Bird and pipe are not colliding
        // Bird at default position (100, 300), pipe at default position (400, ...)
        assertFalse(detector.detectCollision(bird, pipe));
        
        // Test case 2: Bird collides with top pipe
        // Move bird to position where it would hit top pipe
        bird = new Bird();
        bird.jump(); // Make bird go up first
        bird.move(); // Apply gravity once
        bird.move(); // Apply gravity again
        // Now bird is at y=290 (300 - 10 + 1 + 1 = 300 - 8 = 292, but due to integer math it's likely 290)
        // Let's set a more precise test case
        bird = new Bird();
        bird.jump(); // velocity = -10
        bird.move(); // velocity = -9, y = 300 + (-9) = 291
        bird.move(); // velocity = -8, y = 291 + (-8) = 283
        bird.move(); // velocity = -7, y = 283 + (-7) = 276
        
        // Create a pipe with top pipe height that would cause collision
        pipe = new Pipe(120, 280, 200, 150, 3); // x=120, top=280, gap=150
        assertTrue(detector.detectCollision(bird, pipe));
        
        // Test case 3: Bird collides with bottom pipe
        bird = new Bird();
        bird.jump(); // velocity = -10
        bird.move(); // velocity = -9, y = 300 + (-9) = 291
        bird.move(); // velocity = -8, y = 291 + (-8) = 283
        bird.move(); // velocity = -7, y = 283 + (-7) = 276
        
        // Create a pipe with bottom pipe starting low enough to cause collision
        pipe = new Pipe(120, 200, 250, 150, 3); // x=120, top=200, gap=150, bottom=250
        // Bird y position is around 276, top pipe height is 200, gap is 150
        // So bottom pipe starts at y = 200 + 150 = 350, but actually
        // Bottom pipe y position starts at y = topPipeHeight + gapSize = 200 + 150 = 350
        // Bird is at y = 276, so bird is above bottom pipe start
        // Let's create a scenario where bird hits bottom pipe
        bird = new Bird();
        bird.jump(); // velocity = -10
        bird.move(); // y = 300 - 10 + 1 = 291
        bird.move(); // y = 291 - 9 + 1 = 283
        bird.move(); // y = 283 - 8 + 1 = 276
        
        pipe = new Pipe(120, 100, 300, 150, 3); // x=120, top=100, gap=150, bottom=300
        // Bird y = 276, pipe bottom starts at y = 100 + 150 = 250, but we need to adjust
        // Actual bottom pipe y position starts at y = topPipeHeight + gapSize = 100 + 150 = 250
        // Bird y = 276, so bird is below the start of bottom pipe
        // Bird height is 30, so bird bottom is at y = 276 + 30 = 306
        // Bottom pipe starts at y = 250, so bird bottom (306) > pipe start (250) => collision
        assertTrue(detector.detectCollision(bird, pipe));
    }
}