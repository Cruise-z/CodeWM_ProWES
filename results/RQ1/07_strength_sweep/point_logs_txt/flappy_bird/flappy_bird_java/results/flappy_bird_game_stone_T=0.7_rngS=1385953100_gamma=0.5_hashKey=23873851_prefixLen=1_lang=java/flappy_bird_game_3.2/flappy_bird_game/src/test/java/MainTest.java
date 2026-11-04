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
 * Tests basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Test that the main class can be instantiated and run without errors.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testMainRuntimeWiring() {
        // Verify Main class can be instantiated
        Main main = new Main();
        assertNotNull(main, "Main should be instantiable");
        
        // Note: We cannot easily test the full startGame() execution here
        // because it contains an infinite loop. This test ensures the
        // runtime setup works correctly.
    }

    /**
     * Test the basic functionality of the Bird class.
     * Verifies core domain entity behavior.
     */
    @Test
    public void testBirdMovement() {
        // Create a new bird
        Bird bird = new Bird();
        
        // Verify initial position
        assertEquals(100, bird.getXPosition(), "Initial X position should be 100");
        assertEquals(250, bird.getYPosition(), "Initial Y position should be 250");
        
        // Move the bird
        bird.move();
        
        // After moving, position should change due to gravity
        assertTrue(bird.getYPosition() > 250, "Bird should move downward due to gravity");
        
        // Make the bird flap
        int initialY = bird.getYPosition();
        bird.flap();
        
        // After flapping, position should change upward
        assertTrue(bird.getYPosition() < initialY, "Bird should move upward after flapping");
    }

    /**
     * Test the basic functionality of the Pipe class.
     * Verifies core domain entity behavior.
     */
    @Test
    public void testPipeMovementAndGeneration() {
        // Create a new pipe
        Pipe pipe = new Pipe();
        
        // Verify initial position
        assertEquals(400, pipe.getXPosition(), "Initial X position should be 400");
        assertEquals(300, pipe.getTopPipeHeight(), "Default top pipe height should be 300");
        
        // Move the pipe
        int initialX = pipe.getXPosition();
        pipe.move();
        
        // After moving, position should decrease
        assertTrue(pipe.getXPosition() < initialX, "Pipe should move leftward");
        
        // Generate a new pipe
        Pipe generatedPipe = Pipe.generate(600);
        assertNotNull(generatedPipe, "Generated pipe should not be null");
        
        // Verify generated pipe properties
        assertTrue(generatedPipe.getXPosition() == 400, "Generated pipe X position should be 400");
        assertTrue(generatedPipe.getTopPipeHeight() > 50, "Generated top pipe height should be greater than 50");
        assertTrue(generatedPipe.getTopPipeHeight() < 500, "Generated top pipe height should be less than 500");
    }

    /**
     * Test the basic collision detection rule.
     * Verifies pure rule behavior.
     */
    @Test
    public void testCollisionDetection() {
        // Create a collision detector
        CollisionDetector detector = new CollisionDetector();
        
        // Create a bird at a safe position
        Bird bird = new Bird();
        bird.setYPosition(250); // Safe position
        
        // Create a pipe
        Pipe pipe = new Pipe(200, 200, 150, 3, 60);
        
        // Create a list of pipes
        java.util.List<Pipe> pipes = new java.util.ArrayList<>();
        pipes.add(pipe);
        
        // No collision should occur
        assertFalse(detector.detectCollision(bird, pipes), "No collision should occur at safe position");
        
        // Move bird to collision position
        bird.setYPosition(100); // Bird collides with top pipe
        
        // Collision should occur
        assertTrue(detector.detectCollision(bird, pipes), "Collision should occur when bird hits top pipe");
    }

    /**
     * Test the basic scoring rule.
     * Verifies pure rule behavior.
     */
    @Test
    public void testScoreUpdate() {
        // Create a scoreboard
        ScoreBoard scoreboard = new ScoreBoard();
        
        // Initial score should be 0
        assertEquals(0, scoreboard.getScore(), "Initial score should be 0");
        
        // Update score
        scoreboard.updateScore();
        
        // Score should be 1
        assertEquals(1, scoreboard.getScore(), "Score should be 1 after update");
        
        // Reset score
        scoreboard.resetScore();
        
        // Score should be back to 0
        assertEquals(0, scoreboard.getScore(), "Score should be 0 after reset");
    }
}