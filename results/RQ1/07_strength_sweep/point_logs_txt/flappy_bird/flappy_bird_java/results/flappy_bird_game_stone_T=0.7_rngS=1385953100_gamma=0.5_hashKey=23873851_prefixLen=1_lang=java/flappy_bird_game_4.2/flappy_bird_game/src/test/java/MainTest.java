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
        assertNotNull(main, "Main class should be instantiable");
        
        // Note: We cannot easily test the full startGame() execution
        // without a headless environment, but we verify the class structure
        // and that it doesn't throw during construction
    }

    /**
     * Test the basic functionality of Bird movement.
     * This tests one small core rule: bird physics.
     */
    @Test
    public void testBirdMovement() {
        // Create a new bird instance
        Bird bird = new Bird();
        
        // Verify initial position
        assertEquals(100, bird.getXPosition(), "Bird should start at default x position");
        assertEquals(250, bird.getYPosition(), "Bird should start at default y position");
        
        // Move the bird and verify position changes
        bird.move();
        assertTrue(bird.getYPosition() > 250, "Bird should move downward due to gravity");
        
        // Make the bird flap and verify position change
        int initialY = bird.getYPosition();
        bird.flap();
        assertTrue(bird.getYPosition() < initialY, "Bird should move upward after flapping");
    }

    /**
     * Test the basic functionality of Pipe generation and movement.
     * This tests one small core rule: pipe behavior.
     */
    @Test
    public void testPipeGenerationAndMovement() {
        // Generate a new pipe
        Pipe pipe = Pipe.generate(600);
        
        // Verify pipe properties
        assertNotNull(pipe, "Pipe should be generated");
        assertEquals(400, pipe.getXPosition(), "Pipe should start at default x position");
        assertTrue(pipe.getTopPipeHeight() > 0, "Pipe should have a positive top pipe height");
        
        // Store initial position
        int initialX = pipe.getXPosition();
        
        // Move the pipe
        pipe.move();
        
        // Verify pipe moved left
        assertTrue(pipe.getXPosition() < initialX, "Pipe should move left");
        
        // Verify pipe is not off screen initially
        assertFalse(pipe.isOffScreen(400), "Pipe should not be off screen initially");
    }

    /**
     * Test the basic functionality of CollisionDetector.
     * This tests one small core rule: collision detection.
     */
    @Test
    public void testCollisionDetection() {
        // Create objects for testing
        Bird bird = new Bird();
        Pipe pipe = new Pipe(200, 200, 150, 3, 60);
        CollisionDetector detector = new CollisionDetector();
        
        // Verify no collision initially
        assertFalse(detector.detectGroundCollision(bird), "Bird should not collide with ground initially");
        assertFalse(detector.detectCeilingCollision(bird), "Bird should not collide with ceiling initially");
        
        // Position bird at ground level
        bird.setYPosition(570); // Close to ground level (600 - 30 for bird height)
        assertTrue(detector.detectGroundCollision(bird), "Bird should collide with ground");
        
        // Reset bird position
        bird.setYPosition(50);
        assertFalse(detector.detectGroundCollision(bird), "Bird should not collide with ground");
        
        // Position bird at ceiling
        bird.setYPosition(-10);
        assertTrue(detector.detectCeilingCollision(bird), "Bird should collide with ceiling");
        
        // Reset bird position
        bird.setYPosition(250);
        assertFalse(detector.detectCeilingCollision(bird), "Bird should not collide with ceiling");
    }

    /**
     * Test the basic functionality of ScoreBoard.
     * This tests one small core rule: scoring.
     */
    @Test
    public void testScoreBoard() {
        // Create a new scoreboard
        ScoreBoard scoreBoard = new ScoreBoard();
        
        // Verify initial score
        assertEquals(0, scoreBoard.getScore(), "Score should start at zero");
        
        // Update score and verify
        scoreBoard.updateScore();
        assertEquals(1, scoreBoard.getScore(), "Score should increase by 1");
        
        // Update score again and verify
        scoreBoard.updateScore();
        assertEquals(2, scoreBoard.getScore(), "Score should increase by another 1");
        
        // Reset score and verify
        scoreBoard.resetScore();
        assertEquals(0, scoreBoard.getScore(), "Score should reset to zero");
    }
}