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
     * Test the basic functionality of the Bird class.
     * This verifies one small core rule: bird movement with gravity.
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
        int initialY = bird.getYPosition();
        assertTrue(initialY > 250, "Bird should fall due to gravity");
        
        // Make the bird flap
        bird.flap();
        double initialVelocity = bird.getYPosition() - initialY;
        assertEquals(-8.0, initialVelocity, 0.1, "Bird should have jump force applied");
        
        // Move again and verify continued movement
        bird.move();
        int newY = bird.getYPosition();
        assertTrue(newY > initialY, "Bird should continue falling after flap");
    }

    /**
     * Test the basic functionality of the Pipe class.
     * This verifies one small core rule: pipe generation with random heights.
     */
    @Test
    public void testPipeGeneration() {
        // Generate a pipe with default settings
        Pipe pipe = Pipe.generate(600);
        
        // Verify default properties
        assertEquals(400, pipe.getXPosition(), "Pipe should start at default x position");
        assertEquals(60, pipe.getWidth(), "Pipe should have default width");
        assertEquals(150, pipe.getGap(), "Pipe should have default gap");
        assertEquals(3, pipe.getSpeed(), "Pipe should have default speed");
        
        // Verify pipe dimensions are reasonable
        assertTrue(pipe.getTopPipeHeight() >= 50, "Top pipe height should be at least 50");
        assertTrue(pipe.getTopPipeHeight() <= 400, "Top pipe height should be at most 400 (600 - 150 - 50)");
        assertTrue(pipe.getBottomPipeHeight() >= 50, "Bottom pipe height should be at least 50");
        assertTrue(pipe.getBottomPipeHeight() <= 400, "Bottom pipe height should be at most 400 (600 - 150 - 50)");
    }

    /**
     * Test the basic functionality of the CollisionDetector class.
     * This verifies one small core rule: collision detection with ground.
     */
    @Test
    public void testGroundCollisionDetection() {
        // Create a bird near the ground
        Bird bird = new Bird();
        bird.setYPosition(580); // Near ground level
        
        // Create a collision detector
        CollisionDetector detector = new CollisionDetector();
        
        // Verify collision with ground
        assertTrue(detector.detectGroundCollision(bird), "Bird should collide with ground");
        
        // Move bird above ground
        bird.setYPosition(500);
        assertFalse(detector.detectGroundCollision(bird), "Bird should not collide with ground");
        
        // Test ceiling collision
        bird.setYPosition(-10);
        assertTrue(detector.detectCeilingCollision(bird), "Bird should collide with ceiling");
    }

    /**
     * Test the basic functionality of the ScoreBoard class.
     * This verifies one small core rule: score updates.
     */
    @Test
    public void testScoreUpdate() {
        // Create a score board
        ScoreBoard scoreBoard = new ScoreBoard();
        
        // Verify initial score
        assertEquals(0, scoreBoard.getScore(), "Score should start at 0");
        
        // Update score
        scoreBoard.updateScore();
        assertEquals(1, scoreBoard.getScore(), "Score should increase by 1");
        
        // Update score again
        scoreBoard.updateScore();
        assertEquals(2, scoreBoard.getScore(), "Score should increase by another 1");
        
        // Reset score
        scoreBoard.resetScore();
        assertEquals(0, scoreBoard.getScore(), "Score should be reset to 0");
    }
}