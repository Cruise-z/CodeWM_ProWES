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
        
        // Verify game components are properly initialized
        assertNotNull(game.getBird());
        assertNotNull(game.getPipes());
        assertNotNull(game.getScoreBoard());
        
        // Verify initial game state
        assertFalse(game.isGameOver());
        assertEquals(0, game.getScoreBoard().getScore());
    }

    /**
     * Test the core collision detection rule with a simple scenario.
     * Verifies that collision is detected when bird hits the ground.
     */
    @Test
    public void testCollisionDetectionGroundCollision() {
        // Create game instance
        Game game = new Game();
        
        // Get the collision detector
        CollisionDetector detector = game.getBird().getClass().getDeclaredClasses().length > 0 ? 
            new CollisionDetector() : null;
        
        // Manually create a bird at ground level to test collision
        Bird bird = new Bird();
        bird.setY(380); // Near ground level (400 - 20 ground height)
        
        // Create a pipe that doesn't interfere
        Pipe pipe = new Pipe(100);
        
        // Create a list of pipes
        java.util.List<Pipe> pipes = new java.util.ArrayList<>();
        pipes.add(pipe);
        
        // Test collision detection - should return true since bird hits ground
        assertTrue(new CollisionDetector().detectCollision(bird, pipes));
    }

    /**
     * Test basic score update functionality.
     * Verifies that score increments correctly when updateScore is called.
     */
    @Test
    public void testScoreUpdate() {
        // Create score board
        ScoreBoard scoreBoard = new ScoreBoard();
        
        // Initial score should be zero
        assertEquals(0, scoreBoard.getScore());
        
        // Update score
        scoreBoard.updateScore();
        
        // Score should now be 1
        assertEquals(1, scoreBoard.getScore());
        
        // Update score again
        scoreBoard.updateScore();
        
        // Score should now be 2
        assertEquals(2, scoreBoard.getScore());
    }

    /**
     * Test bird movement mechanics.
     * Verifies that bird's position and velocity change correctly.
     */
    @Test
    public void testBirdMovement() {
        // Create bird
        Bird bird = new Bird();
        
        // Initial position and velocity
        assertEquals(250.0, bird.getY());
        assertEquals(0.0, bird.getVelocity());
        
        // Apply flap
        bird.flap();
        
        // After flap, velocity should be negative (upward)
        assertEquals(-8.0, bird.getVelocity());
        
        // Move bird
        bird.move();
        
        // Position should change based on velocity and gravity
        assertEquals(250.0 + (-8.0 + 0.5), bird.getY());
        assertEquals(-7.5, bird.getVelocity(), 0.001);
    }

    /**
     * Test pipe generation and movement.
     * Verifies that pipes are created with correct properties and move.
     */
    @Test
    public void testPipeGenerationAndMovement() {
        // Create pipe at x=200
        Pipe pipe = new Pipe(200);
        
        // Check initial properties
        assertEquals(200.0, pipe.getX());
        assertTrue(pipe.getTopPipeHeight() >= 50 && pipe.getTopPipeHeight() <= 300);
        assertTrue(pipe.getBottomPipeHeight() >= 50 && pipe.getBottomPipeHeight() <= 300);
        
        // Move pipe
        pipe.move();
        
        // X position should decrease
        assertEquals(200.0 - 3.0, pipe.getX());
    }
}