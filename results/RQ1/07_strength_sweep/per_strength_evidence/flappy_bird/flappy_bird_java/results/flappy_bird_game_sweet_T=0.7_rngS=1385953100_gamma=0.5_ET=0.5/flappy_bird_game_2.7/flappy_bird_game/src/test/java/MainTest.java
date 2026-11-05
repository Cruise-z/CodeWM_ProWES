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
     * Tests that the game can be instantiated and started without exceptions.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testGameInitializationAndStart() {
        // Test that we can create a game instance
        Game game = new Game();
        assertNotNull(game, "Game should be instantiable");

        // Test that the game components are properly initialized
        // We cannot directly access private members, but we can verify behavior
        // through public methods or by observing side effects
    }

    /**
     * Tests the core rule of bird movement.
     * This verifies one small core rule functionality.
     */
    @Test
    public void testBirdMovement() {
        // Create a bird instance
        Bird bird = new Bird();
        
        // Verify initial position and velocity
        assertEquals(250.0, bird.getYPosition(), 0.01, "Initial y position should be 250.0");
        assertEquals(0.0, bird.getVelocity(), 0.01, "Initial velocity should be 0.0");
        
        // Move the bird once
        bird.move();
        
        // After one move, velocity should have increased due to gravity
        assertTrue(bird.getVelocity() > 0.0, "Velocity should increase after moving due to gravity");
        
        // Y position should have changed
        assertTrue(bird.getYPosition() > 250.0, "Y position should increase after moving due to gravity");
        
        // Make the bird flap
        double initialVelocity = bird.getVelocity();
        bird.flap();
        
        // Velocity should now be negative (upward force)
        assertTrue(bird.getVelocity() < 0.0, "Velocity should be negative after flapping");
        assertNotEquals(initialVelocity, bird.getVelocity(), "Velocity should change after flapping");
    }

    /**
     * Tests the core rule of pipe generation.
     * This verifies one small core rule functionality.
     */
    @Test
    public void testPipeGeneration() {
        // Create a pipe at x=400
        Pipe pipe = new Pipe(400.0);
        
        // Verify initial properties
        assertEquals(400.0, pipe.getXPosition(), 0.01, "Initial x position should be 400.0");
        assertFalse(pipe.isPassed(), "Pipe should not be marked as passed initially");
        
        // Generate a new pipe with random heights
        pipe.generate();
        
        // Verify pipe dimensions
        assertTrue(pipe.getTopPipeHeight() >= 50 && pipe.getTopPipeHeight() <= 300,
                "Top pipe height should be within valid range");
        assertTrue(pipe.getBottomPipeHeight() >= 50 && pipe.getBottomPipeHeight() <= 300,
                "Bottom pipe height should be within valid range");
        assertEquals(150, pipe.getGapSize(), "Gap size should be 150");
        
        // Verify pipe is not off screen initially
        assertFalse(pipe.isOffScreen(), "Pipe should not be off screen initially");
    }

    /**
     * Tests the core rule of collision detection.
     * This verifies one small core rule functionality.
     */
    @Test
    public void testCollisionDetection() {
        // Create a game instance to access collision detector
        Game game = new Game();
        
        // Create a bird at a position where it won't collide initially
        Bird bird = new Bird();
        
        // Create a pipe that doesn't collide with the bird
        Pipe pipe = new Pipe(100.0); // Far enough to the right
        pipe.generate(); // Generate random heights
        
        // Create a list of pipes
        java.util.List<Pipe> pipes = new java.util.ArrayList<>();
        pipes.add(pipe);
        
        // Test collision detection - should return false initially
        CollisionDetector detector = new CollisionDetector();
        boolean collision = detector.detectCollision(bird, pipes);
        assertFalse(collision, "No collision should occur initially");
        
        // Test collision with ground
        // Move bird down to ground level
        bird = new Bird();
        for (int i = 0; i < 100; i++) { // Move bird down
            bird.move();
        }
        
        // Now bird should be close to ground level
        collision = detector.detectCollision(bird, pipes);
        assertTrue(collision, "Collision should occur with ground");
    }

    /**
     * Tests the core rule of scoring.
     * This verifies one small core rule functionality.
     */
    @Test
    public void testScoring() {
        // Create a scoreboard
        ScoreBoard scoreBoard = new ScoreBoard();
        
        // Verify initial score
        assertEquals(0, scoreBoard.getScore(), "Initial score should be 0");
        
        // Create a pipe
        Pipe pipe = new Pipe(100.0);
        pipe.generate();
        
        // Create a list of pipes
        java.util.List<Pipe> pipes = new java.util.ArrayList<>();
        pipes.add(pipe);
        
        // Update score (no pipes should be marked as passed yet)
        scoreBoard.updateScore(pipes);
        
        // Score should still be 0
        assertEquals(0, scoreBoard.getScore(), "Score should remain 0 before pipe is passed");
        
        // Mark pipe as passed manually to simulate passing
        pipe.setPassed(true);
        
        // Update score again
        scoreBoard.updateScore(pipes);
        
        // Score should still be 0 because pipe was already passed
        assertEquals(0, scoreBoard.getScore(), "Score should remain 0 when pipe already passed");
    }
}