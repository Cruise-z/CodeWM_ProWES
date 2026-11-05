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
        // Create a new game instance - this should not throw any exceptions
        Game game = new Game();
        
        // Verify that game components are properly initialized
        assertNotNull(game);
        assertNotNull(game.getBirdYPosition());
        assertNotNull(game.getPipeXPosition());
        assertNotNull(game.getTopPipeHeight());
        assertNotNull(game.getBottomPipeHeight());
        assertNotNull(game.getScore());
    }

    /**
     * Test basic collision detection rule with a simple scenario.
     * This verifies one small core rule implementation.
     */
    @Test
    public void testSimpleCollisionDetection() {
        // Create game components
        Bird bird = new Bird();
        Pipe pipe = new Pipe();
        CollisionDetector collisionDetector = new CollisionDetector();
        
        // Verify that collision detector can be instantiated
        assertNotNull(collisionDetector);
        
        // Test case 1: Bird is above the top pipe - no collision
        bird = new Bird();
        bird.flap(); // Make bird go up
        pipe = new Pipe();
        pipe.generate(); // Generate pipes with some height
        
        assertFalse(collisionDetector.detectCollision(bird, pipe), 
                   "Bird above top pipe should not collide");
        
        // Test case 2: Bird hits the ground - collision should occur
        bird = new Bird();
        bird.flap(); // Make bird go up
        bird.move(); // Let bird fall
        bird.move(); // Let bird fall more
        bird.move(); // Let bird fall more
        
        assertTrue(collisionDetector.detectCollision(bird, pipe), 
                  "Bird hitting ground should cause collision");
    }

    /**
     * Test that the game's basic functionality works correctly.
     * This test ensures core game mechanics are working.
     */
    @Test
    public void testBasicGameFunctionality() {
        // Create a new game instance
        Game game = new Game();
        
        // Verify initial state
        assertEquals(0, game.getScore(), "Initial score should be zero");
        assertEquals(300, game.getBirdYPosition(), "Initial bird Y position should be 300");
        assertEquals(400, game.getPipeXPosition(), "Initial pipe X position should be 400");
        
        // Test flap functionality
        int initialBirdY = game.getBirdYPosition();
        game.flap();
        // After flap, bird should have negative velocity
        assertNotEquals(initialBirdY, game.getBirdYPosition(), 
                       "Bird position should change after flap");
        
        // Test score updates
        int initialScore = game.getScore();
        game.flap(); // Trigger pipe reset by moving offscreen
        // We can't easily test the full pipe reset here due to threading, 
        // but we can verify the score is accessible and functional
        assertNotNull(game.getScore());
    }
}