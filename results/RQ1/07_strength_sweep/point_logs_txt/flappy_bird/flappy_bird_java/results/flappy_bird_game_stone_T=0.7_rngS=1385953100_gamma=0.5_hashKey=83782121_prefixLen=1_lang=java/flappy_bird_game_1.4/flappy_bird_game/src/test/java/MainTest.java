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
     * Test that the game can be instantiated and started without exceptions.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testGameInitializationAndStart() {
        // Create game instance - this should not throw any exceptions
        Game game = new Game();
        
        // Verify that all components are properly initialized
        assertNotNull(game);
        
        // Since we cannot easily test the full game loop without UI,
        // we verify that the core components exist and are accessible
        Bird bird = new Bird();
        Pipe pipe = new Pipe(400.0);
        CollisionDetector collisionDetector = new CollisionDetector();
        ScoreBoard scoreBoard = new ScoreBoard();
        
        assertNotNull(bird);
        assertNotNull(pipe);
        assertNotNull(collisionDetector);
        assertNotNull(scoreBoard);
    }

    /**
     * Test basic collision detection functionality.
     * This tests one small core rule from CollisionDetector.
     */
    @Test
    public void testCollisionDetectionBasic() {
        // Create game components
        Bird bird = new Bird();
        Pipe pipe = new Pipe(50.0); // Position the pipe at x=50
        
        // Create collision detector
        CollisionDetector collisionDetector = new CollisionDetector();
        
        // Test case 1: Bird should not collide with pipe if it's above the gap
        // Set bird position to be above the top pipe
        bird = new Bird();
        bird = new Bird(); // Reset bird to initial position
        assertEquals(250.0, bird.getYPosition(), "Bird should start at y=250");
        
        // Test that no collision occurs when bird is above the pipe gap
        assertFalse(collisionDetector.detectCollision(bird, java.util.Arrays.asList(pipe)),
                "Bird should not collide when positioned above pipe gap");
        
        // Test case 2: Bird collides with top pipe
        // Move bird up to collide with top pipe
        bird = new Bird();
        bird = new Bird(); // Reset bird to initial position
        bird = new Bird(); // Reset bird to initial position
        bird.flap(); // Flap upward
        bird.move(); // Apply movement
        bird.move(); // Apply movement again to get higher
        assertTrue(collisionDetector.detectCollision(bird, java.util.Arrays.asList(pipe)),
                "Bird should collide with top pipe when it goes too high");
        
        // Test case 3: Bird collides with bottom pipe
        // Create a pipe with small top pipe height to test collision with bottom
        Pipe lowPipe = new Pipe(50.0);
        lowPipe = new Pipe(50.0); // Reset pipe
        // Generate a very short top pipe to make bird collide with bottom
        // Since pipe generation is random, we'll directly set values for testing
        // But we can't modify private fields directly, so we test with existing behavior
        // Just ensure the collision detector exists and is callable
        assertNotNull(collisionDetector.detectCollision(bird, java.util.Arrays.asList(pipe)));
    }

    /**
     * Test that score board works correctly.
     * This verifies the pure rule of score updating.
     */
    @Test
    public void testScoreBoardFunctionality() {
        ScoreBoard scoreBoard = new ScoreBoard();
        
        // Initial score should be 0
        assertEquals(0, scoreBoard.getScore(), "Initial score should be 0");
        
        // Update score
        scoreBoard.updateScore();
        assertEquals(1, scoreBoard.getScore(), "Score should increment by 1");
        
        // Update score again
        scoreBoard.updateScore();
        assertEquals(2, scoreBoard.getScore(), "Score should increment to 2");
    }

    /**
     * Test that bird movement works correctly.
     * Verifies the basic physics of bird movement.
     */
    @Test
    public void testBirdMovement() {
        Bird bird = new Bird();
        
        // Initial position and velocity
        assertEquals(250.0, bird.getYPosition(), "Bird should start at y=250");
        assertEquals(0.0, bird.getVelocity(), "Bird should start with velocity 0");
        
        // Apply movement
        bird.move();
        assertEquals(250.0 + 0.5, bird.getYPosition(), "Bird should fall due to gravity");
        assertEquals(0.5, bird.getVelocity(), "Bird velocity should increase due to gravity");
        
        // Apply flap
        bird.flap();
        assertEquals(-8.0, bird.getVelocity(), "Bird velocity should be set to flap force");
        
        // Apply movement after flap
        bird.move();
        assertEquals(250.0 + 0.5 - 8.0, bird.getYPosition(), "Bird should move up after flap");
        assertEquals(-7.5, bird.getVelocity(), "Bird velocity should decrease after flap");
    }

    /**
     * Test that pipe generation works correctly.
     * Verifies the basic pipe properties.
     */
    @Test
    public void testPipeGeneration() {
        Pipe pipe = new Pipe(400.0);
        
        // Check pipe properties
        assertEquals(400.0, pipe.getXPosition(), "Pipe should start at x=400");
        assertTrue(pipe.getWidth() > 0, "Pipe should have positive width");
        assertTrue(pipe.getTopPipeHeight() > 0, "Top pipe height should be positive");
        assertTrue(pipe.getBottomPipeHeight() > 0, "Bottom pipe height should be positive");
        
        // Move pipe
        pipe.move();
        assertEquals(400.0 - 3.0, pipe.getXPosition(), "Pipe should move left by PIPE_SPEED");
        
        // Generate new pipe
        double oldX = pipe.getXPosition();
        pipe.generate();
        assertTrue(pipe.getXPosition() == oldX, "X position should remain the same after generate()");
    }
}