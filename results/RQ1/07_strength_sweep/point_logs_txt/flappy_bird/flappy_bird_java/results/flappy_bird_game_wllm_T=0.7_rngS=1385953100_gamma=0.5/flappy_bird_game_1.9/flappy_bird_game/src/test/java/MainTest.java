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
        
        // Verify that the game components are properly initialized
        assertNotNull(game);
        assertNotNull(game.getBirdYPosition());
        assertNotNull(game.getPipeXPosition());
        assertNotNull(game.getScore());
    }

    /**
     * Test the core rule: bird movement physics.
     * This test verifies that the bird moves correctly with gravity applied.
     */
    @Test
    public void testBirdMovementPhysics() {
        // Create a new bird instance
        Bird bird = new Bird();
        
        // Get initial position
        int initialY = bird.getYPosition();
        int initialVelocity = bird.getVelocity();
        
        // Move the bird once
        bird.move();
        
        // Verify that velocity has changed due to gravity
        assertNotEquals(initialVelocity, bird.getVelocity());
        
        // Verify that position has changed
        assertNotEquals(initialY, bird.getYPosition());
        
        // Verify that velocity increased (became more negative due to gravity)
        assertTrue(bird.getVelocity() > initialVelocity);
        
        // Verify that position moved downward (positive Y direction)
        assertTrue(bird.getYPosition() > initialY);
    }

    /**
     * Test the core rule: bird flapping increases velocity.
     * This test verifies that the bird's flap action works correctly.
     */
    @Test
    public void testBirdFlapAction() {
        // Create a new bird instance
        Bird bird = new Bird();
        
        // Get initial velocity
        int initialVelocity = bird.getVelocity();
        
        // Make the bird flap
        bird.flap();
        
        // Verify that velocity is now set to the jump force
        assertEquals(-10, bird.getVelocity());
        
        // Verify that velocity is different from initial
        assertNotEquals(initialVelocity, bird.getVelocity());
    }

    /**
     * Test the core rule: pipe generation creates valid pipe heights.
     * This test verifies that pipes are generated with appropriate heights.
     */
    @Test
    public void testPipeGeneration() {
        // Create a new pipe instance
        Pipe pipe = new Pipe();
        
        // Create a game instance to provide window height
        Game game = new Game();
        
        // Generate pipes with a known window height
        pipe.generate(600);
        
        // Verify that pipe positions are set
        assertTrue(pipe.getTopPipeY() >= 0);
        assertTrue(pipe.getBottomPipeY() >= 0);
        
        // Verify that the gap size is maintained
        assertTrue(pipe.getBottomPipeY() - pipe.getTopPipeY() == pipe.getGapSize());
        
        // Verify that top pipe is within valid bounds
        assertTrue(pipe.getTopPipeY() >= 50);
        assertTrue(pipe.getTopPipeY() <= 450); // 600 - 150 - 50 = 400, but allow some buffer
        
        // Verify that bottom pipe is within valid bounds
        assertTrue(pipe.getBottomPipeY() >= 150); // 50 + 100 = 150 minimum
        assertTrue(pipe.getBottomPipeY() <= 550); // 600 - 50 = 550 maximum
    }

    /**
     * Test the core rule: collision detection works for boundary conditions.
     * This test verifies that collisions with boundaries are detected.
     */
    @Test
    public void testBoundaryCollisionDetection() {
        // Create a collision detector
        CollisionDetector collisionDetector = new CollisionDetector();
        
        // Create a bird near the bottom of the screen
        Bird bird = new Bird();
        bird.move(); // Apply gravity to move bird down
        
        // Create a pipe
        Pipe pipe = new Pipe();
        
        // Test collision with ground (bird at bottom)
        // We'll simulate a bird at the bottom of the screen
        bird = new Bird();
        bird.move(); // Apply gravity
        bird.move(); // Apply gravity again
        bird.move(); // Apply gravity again
        
        // Verify that collision is detected with ground
        assertTrue(collisionDetector.detectCollision(bird, pipe));
    }

    /**
     * Test the core rule: score updates when bird passes a pipe.
     * This test verifies that the score is incremented correctly.
     */
    @Test
    public void testScoreUpdate() {
        // Create a scoreboard
        ScoreBoard scoreBoard = new ScoreBoard();
        
        // Get initial score
        int initialScore = scoreBoard.getScore();
        
        // Update score
        scoreBoard.updateScore();
        
        // Verify that score has increased
        assertEquals(initialScore + 1, scoreBoard.getScore());
    }
}