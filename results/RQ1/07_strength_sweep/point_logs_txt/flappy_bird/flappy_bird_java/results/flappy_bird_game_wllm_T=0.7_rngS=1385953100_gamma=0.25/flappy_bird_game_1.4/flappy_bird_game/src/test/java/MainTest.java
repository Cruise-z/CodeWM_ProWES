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
        // Create a new game instance
        Game game = new Game();
        
        // Verify that the game components are properly initialized
        assertNotNull(game.getBird());
        assertNotNull(game.getPipe());
        assertNotNull(game);
        
        // Test that we can call flap without issues
        game.flap();
        
        // Test that we can get the initial score
        assertEquals(0, game.getScore());
    }

    /**
     * Test the core rule: bird movement physics.
     * This test verifies that the bird responds correctly to gravity and flapping.
     */
    @Test
    public void testBirdMovementPhysics() {
        // Create a new bird instance
        Bird bird = new Bird();
        
        // Verify initial position and velocity
        assertEquals(100, bird.getXPosition());
        assertEquals(250, bird.getYPosition());
        assertEquals(0, bird.getVelocity());
        
        // Simulate a flap
        bird.flap();
        
        // After flapping, velocity should be negative (upward)
        assertEquals(-10, bird.getVelocity());
        
        // Move the bird to see gravity in action
        bird.move();
        
        // Velocity should have increased due to gravity
        assertEquals(-9, bird.getVelocity());
        
        // Y position should have decreased due to upward velocity
        assertEquals(241, bird.getYPosition());
    }

    /**
     * Test the core rule: pipe generation and movement.
     * This test verifies that pipes are generated with correct properties
     * and move correctly.
     */
    @Test
    public void testPipeGenerationAndMovement() {
        // Create a new pipe instance
        Pipe pipe = new Pipe();
        
        // Verify initial position and dimensions
        assertEquals(400, pipe.getXPosition());
        assertEquals(150, pipe.getGapSize());
        assertEquals(3, pipe.getMovementSpeed());
        assertEquals(200, pipe.getTopPipeHeight());
        assertEquals(200, pipe.getBottomPipeHeight());
        
        // Move the pipe
        pipe.move();
        
        // Position should have decreased
        assertEquals(397, pipe.getXPosition());
        
        // Generate a new pipe
        pipe.generate();
        
        // Position should be reset to default
        assertEquals(400, pipe.getXPosition());
        
        // Heights should be different (randomly generated)
        assertTrue(pipe.getTopPipeHeight() >= 50 && pipe.getTopPipeHeight() <= 250);
        assertTrue(pipe.getBottomPipeHeight() >= 50 && pipe.getBottomPipeHeight() <= 250);
    }

    /**
     * Test the core rule: collision detection.
     * This test verifies that collision detection works correctly for various scenarios.
     */
    @Test
    public void testCollisionDetection() {
        // Create game components
        Bird bird = new Bird();
        Pipe pipe = new Pipe();
        CollisionDetector collisionDetector = new CollisionDetector();
        
        // Test collision when bird hits the ground
        bird.setYPosition(0);
        assertTrue(collisionDetector.detectCollision(bird, pipe));
        
        // Test no collision when bird is in safe position
        bird.setYPosition(200);
        assertFalse(collisionDetector.detectCollision(bird, pipe));
        
        // Test collision when bird hits top pipe
        bird.setYPosition(100);
        bird.setXPosition(380); // Close to pipe
        pipe.setTopPipeHeight(150);
        pipe.setBottomPipeHeight(150);
        pipe.setXPosition(350);
        assertTrue(collisionDetector.detectCollision(bird, pipe));
        
        // Test collision when bird hits bottom pipe
        bird.setYPosition(250);
        bird.setXPosition(380); // Close to pipe
        pipe.setTopPipeHeight(150);
        pipe.setBottomPipeHeight(150);
        pipe.setXPosition(350);
        assertTrue(collisionDetector.detectCollision(bird, pipe));
    }

    /**
     * Test the core rule: scoring system.
     * This test verifies that score is updated correctly when bird passes pipes.
     */
    @Test
    public void testScoringSystem() {
        // Create game components
        Bird bird = new Bird();
        Pipe pipe = new Pipe();
        ScoreBoard scoreBoard = new ScoreBoard();
        
        // Verify initial score
        assertEquals(0, scoreBoard.getScore());
        
        // Update score
        scoreBoard.updateScore();
        
        // Score should be incremented
        assertEquals(1, scoreBoard.getScore());
        
        // Reset score
        scoreBoard.resetScore();
        
        // Score should be back to zero
        assertEquals(0, scoreBoard.getScore());
    }
}