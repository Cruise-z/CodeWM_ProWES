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
        
        // Verify that game components are properly initialized
        assertNotNull(game.getBird(), "Bird should be initialized");
        assertNotNull(game.getPipe(), "Pipe should be initialized");
        assertNotNull(game.getScore(), "Score should be initialized");
        
        // Test that flap method can be called without exception
        assertDoesNotThrow(() -> game.flap(), "Flap method should not throw exception");
    }

    /**
     * Test basic collision detection rule.
     * This verifies one small core rule implementation.
     */
    @Test
    public void testCollisionDetectionBasicRule() {
        // Create game components
        Bird bird = new Bird();
        Pipe pipe = new Pipe();
        CollisionDetector collisionDetector = new CollisionDetector();
        
        // Test case 1: Bird collides with top pipe
        bird = new Bird(); // Reset bird position
        pipe = new Pipe(100, 150, 3, 100, 250); // Create pipe with small top pipe
        bird = new Bird();
        bird.setYPosition(50); // Position bird to collide with top pipe
        
        assertTrue(collisionDetector.detectCollision(bird, pipe), 
                  "Bird should collide with top pipe");
        
        // Test case 2: Bird collides with bottom pipe
        bird = new Bird();
        pipe = new Pipe(100, 150, 3, 200, 150); // Create pipe with small bottom pipe
        bird.setYPosition(300); // Position bird to collide with bottom pipe
        bird.setXPosition(100); // Align bird with pipe horizontally
        
        assertTrue(collisionDetector.detectCollision(bird, pipe), 
                  "Bird should collide with bottom pipe");
        
        // Test case 3: Bird hits the ground
        bird = new Bird();
        bird.setYPosition(500); // Position bird at ground level
        assertFalse(collisionDetector.detectCollision(bird, pipe), 
                   "Bird should not collide with pipe when hitting ground");
        
        // Test case 4: Bird hits the ceiling
        bird = new Bird();
        bird.setYPosition(-10); // Position bird above screen
        assertFalse(collisionDetector.detectCollision(bird, pipe), 
                   "Bird should not collide with pipe when hitting ceiling");
    }

    /**
     * Test that score updates correctly when bird passes pipes.
     */
    @Test
    public void testScoreUpdate() {
        // Create game components
        Bird bird = new Bird();
        Pipe pipe = new Pipe();
        ScoreBoard scoreBoard = new ScoreBoard();
        
        // Initial score should be 0
        assertEquals(0, scoreBoard.getScore(), "Initial score should be 0");
        
        // Update score
        scoreBoard.updateScore();
        
        // Score should be 1 after one update
        assertEquals(1, scoreBoard.getScore(), "Score should be 1 after one update");
        
        // Update score again
        scoreBoard.updateScore();
        
        // Score should be 2 after two updates
        assertEquals(2, scoreBoard.getScore(), "Score should be 2 after two updates");
        
        // Reset score
        scoreBoard.resetScore();
        
        // Score should be back to 0
        assertEquals(0, scoreBoard.getScore(), "Score should be 0 after reset");
    }
}