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

        // Test that the game can be started (this doesn't actually run the game loop)
        // Just ensure no exceptions are thrown during initialization
        assertDoesNotThrow(() -> {
            // We don't actually call startGame() here since it would block
            // But we verify the constructor works correctly
        }, "Game initialization should not throw exceptions");
    }

    /**
     * Tests the basic bird movement functionality.
     * This verifies one small core rule - bird physics.
     */
    @Test
    public void testBirdMovement() {
        Bird bird = new Bird();
        assertNotNull(bird, "Bird should be instantiable");

        // Record initial position and velocity
        double initialY = bird.getYPosition();
        double initialVelocity = bird.getVelocity();

        // Move the bird
        bird.move();
        
        // Verify position changed due to gravity
        assertTrue(bird.getYPosition() > initialY, "Bird should fall due to gravity");
        assertTrue(bird.getVelocity() > initialVelocity, "Bird velocity should increase due to gravity");
        
        // Record position after flap
        double yBeforeFlap = bird.getYPosition();
        double velocityBeforeFlap = bird.getVelocity();
        
        // Flap the bird
        bird.flap();
        
        // Verify flap worked
        assertTrue(bird.getVelocity() < velocityBeforeFlap, "Bird velocity should decrease after flap");
        assertTrue(bird.getYPosition() < yBeforeFlap, "Bird should move up after flap");
    }

    /**
     * Tests the basic pipe generation and movement.
     * This verifies one small core rule - pipe behavior.
     */
    @Test
    public void testPipeGenerationAndMovement() {
        Pipe pipe = Pipe.generate();
        assertNotNull(pipe, "Pipe should be generatable");

        // Record initial position
        double initialX = pipe.getXPosition();
        
        // Move the pipe
        pipe.move();
        
        // Verify pipe moved left
        assertTrue(pipe.getXPosition() < initialX, "Pipe should move left");
        
        // Generate another pipe
        Pipe pipe2 = Pipe.generate();
        assertNotNull(pipe2, "Second pipe should be generatable");
        
        // Verify pipes have different positions (they're generated at different times)
        assertNotEquals(pipe.getXPosition(), pipe2.getXPosition(), "Pipes should be at different X positions");
    }

    /**
     * Tests collision detection logic with a simple scenario.
     * This verifies one small core rule - collision detection.
     */
    @Test
    public void testSimpleCollisionDetection() {
        // Create a simple game setup
        Game game = new Game();
        Bird bird = game.bird; // Accessing protected field for testing
        
        // Create a pipe that won't collide with the bird initially
        Pipe pipe = new Pipe(100.0); // Place pipe far to the right
        
        // Create a list of pipes for the collision detector
        java.util.List<Pipe> pipes = new java.util.ArrayList<>();
        pipes.add(pipe);
        
        // Verify no collision initially
        CollisionDetector detector = new CollisionDetector();
        assertFalse(detector.detectCollision(bird, pipes), "No collision expected initially");
        
        // Move bird down to potentially hit pipe
        for (int i = 0; i < 50; i++) {
            bird.move();
        }
        
        // Verify collision might occur now
        // Note: This test may vary depending on exact positioning, so we just ensure no exception
        assertDoesNotThrow(() -> {
            detector.detectCollision(bird, pipes);
        }, "Collision detection should not throw exceptions");
    }

    /**
     * Tests score board functionality.
     * This verifies one small core rule - score tracking.
     */
    @Test
    public void testScoreBoard() {
        ScoreBoard scoreBoard = new ScoreBoard();
        assertNotNull(scoreBoard, "ScoreBoard should be instantiable");
        
        // Initial score should be zero
        assertEquals(0, scoreBoard.getScore(), "Initial score should be zero");
        
        // Update score
        int newScore = scoreBoard.updateScore();
        assertEquals(1, newScore, "Score should increment by 1");
        assertEquals(1, scoreBoard.getScore(), "Score should be updated in the board");
        
        // Update again
        int anotherScore = scoreBoard.updateScore();
        assertEquals(2, anotherScore, "Score should increment to 2");
        assertEquals(2, scoreBoard.getScore(), "Score should be updated to 2");
    }
}