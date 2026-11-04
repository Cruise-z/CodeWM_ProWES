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
     * This verifies the basic runtime wiring.
     */
    @Test
    public void testGameInitializationAndStart() {
        // Create a game instance - this should not throw any exceptions
        Game game = new Game();
        
        // Verify that the game components are properly initialized
        assertNotNull(game.getBird(), "Bird should be initialized");
        assertNotNull(game.getPipes(), "Pipes list should be initialized");
        assertNotNull(game.getScoreBoard(), "ScoreBoard should be initialized");
        
        // Verify initial game state
        assertEquals(Game.GameState.PLAYING, game.getCurrentState(), 
                     "Game should start in PLAYING state");
    }

    /**
     * Test the core collision detection rule with a simple scenario.
     * This verifies one small core rule functionality.
     */
    @Test
    public void testCollisionDetectionSimple() {
        // Create game components
        Bird bird = new Bird();
        Pipe pipe = new Pipe(100); // Place pipe at x=100
        
        // Create collision detector
        CollisionDetector detector = new CollisionDetector();
        
        // Test that bird and pipe don't collide initially (they are far apart)
        assertFalse(detector.detectCollision(bird, pipe), 
                   "Bird and pipe should not collide initially");
        
        // Test boundary collision - bird at ceiling level
        bird.setY(-10); // Place bird above the screen
        assertTrue(detector.detectBoundaryCollision(bird), 
                  "Bird should collide with ceiling");
        
        // Reset bird position
        bird.setY(250);
        
        // Test boundary collision - bird at ground level
        bird.setY(370); // Place bird near ground level
        assertTrue(detector.detectBoundaryCollision(bird), 
                  "Bird should collide with ground");
    }

    /**
     * Test that the score board correctly updates.
     */
    @Test
    public void testScoreBoardUpdate() {
        ScoreBoard scoreBoard = new ScoreBoard();
        
        // Initial score should be 0
        assertEquals(0, scoreBoard.getScore(), "Initial score should be 0");
        
        // Update score
        int newScore = scoreBoard.updateScore();
        assertEquals(1, newScore, "Score should increment by 1");
        assertEquals(1, scoreBoard.getScore(), "Score board should reflect updated score");
        
        // Update score again
        newScore = scoreBoard.updateScore();
        assertEquals(2, newScore, "Score should increment by 1 again");
        assertEquals(2, scoreBoard.getScore(), "Score board should reflect second update");
    }

    /**
     * Test that the bird's movement physics work as expected.
     */
    @Test
    public void testBirdMovement() {
        Bird bird = new Bird();
        
        // Initial state
        assertEquals(250.0, bird.getY(), 0.001, "Initial Y position should be 250");
        assertEquals(0.0, bird.getVelocity(), 0.001, "Initial velocity should be 0");
        
        // Apply flap
        bird.flap();
        assertEquals(-8.0, bird.getVelocity(), 0.001, "After flap, velocity should be -8");
        
        // Move bird (should apply gravity)
        bird.move();
        assertEquals(-8.0 + 0.5, bird.getVelocity(), 0.001, "Velocity should increase by gravity");
        assertEquals(250.0 - 8.0 + 0.5, bird.getY(), 0.001, "Y position should decrease due to velocity");
    }

    /**
     * Test that pipes are generated with correct properties.
     */
    @Test
    public void testPipeGeneration() {
        Pipe pipe = Pipe.generate();
        
        // Check that pipe is created at the right edge (x=800)
        assertEquals(800.0, pipe.getX(), 0.001, "New pipe should start at x=800");
        
        // Check that top height is within valid range
        assertTrue(pipe.getTopHeight() >= 50 && pipe.getTopHeight() <= 350,
                  "Top height should be between 50 and 350");
        
        // Check pipe dimensions
        assertEquals(50, pipe.getWidth(), "Pipe width should be 50");
        assertEquals(150, pipe.getGap(), "Pipe gap should be 150");
    }
}