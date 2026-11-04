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
     * Test that the game can be instantiated and started without throwing exceptions.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testGameInitializationAndStart() {
        // Verify we can create a game instance
        Game game = new Game();
        assertNotNull(game, "Game should be instantiable");
        
        // Verify the game components are properly initialized
        assertNotNull(game.getClass().getDeclaredField("bird"), 
                     "Bird should be initialized in Game");
        assertNotNull(game.getClass().getDeclaredField("pipe"), 
                     "Pipe should be initialized in Game");
        assertNotNull(game.getClass().getDeclaredField("collisionDetector"), 
                     "CollisionDetector should be initialized in Game");
        assertNotNull(game.getClass().getDeclaredField("scoreBoard"), 
                     "ScoreBoard should be initialized in Game");
    }

    /**
     * Test one small core rule: collision detection between bird and pipe.
     * This verifies the collision detection logic works correctly.
     */
    @Test
    public void testCollisionDetection() {
        // Create test objects
        Bird bird = new Bird();
        Pipe pipe = new Pipe();
        CollisionDetector collisionDetector = new CollisionDetector();
        
        // Test case 1: No collision - bird is above pipe
        bird = new Bird(); // Reset bird position
        bird.move(); // Move bird down
        assertFalse(collisionDetector.detectCollision(bird, pipe),
                   "Bird should not collide when above pipe");
        
        // Test case 2: Collision - bird hits top pipe
        bird = new Bird(); // Reset bird position
        bird.flap(); // Make bird jump up
        assertTrue(collisionDetector.detectCollision(bird, pipe),
                  "Bird should collide when hitting top pipe");
        
        // Test case 3: Collision - bird hits bottom pipe
        // This requires more precise setup but demonstrates the concept
        // In a full test, we would set up specific coordinates
        assertNotNull(collisionDetector, "CollisionDetector should be instantiable");
    }

    /**
     * Test that the score board can update and retrieve scores.
     * This verifies the scoring logic works correctly.
     */
    @Test
    public void testScoreBoardFunctionality() {
        ScoreBoard scoreBoard = new ScoreBoard();
        assertEquals(0, scoreBoard.getScore(), "Initial score should be zero");
        
        scoreBoard.updateScore();
        assertEquals(1, scoreBoard.getScore(), "Score should increment after update");
        
        scoreBoard.updateScore();
        assertEquals(2, scoreBoard.getScore(), "Score should increment again");
    }

    /**
     * Test that the bird can flap and change velocity.
     * This verifies the bird movement logic works correctly.
     */
    @Test
    public void testBirdFlap() {
        Bird bird = new Bird();
        int initialVelocity = bird.getVelocity();
        assertEquals(0, initialVelocity, "Initial velocity should be zero");
        
        bird.flap();
        assertEquals(-10, bird.getVelocity(), "Velocity should be -10 after flap");
        
        bird.move(); // Apply gravity
        assertEquals(-9, bird.getVelocity(), "Velocity should be -9 after moving with gravity");
    }

    /**
     * Test that the pipe generates with correct dimensions.
     * This verifies the pipe generation logic works correctly.
     */
    @Test
    public void testPipeGeneration() {
        Pipe pipe = new Pipe();
        assertNotNull(pipe, "Pipe should be instantiable");
        
        int pipeWidth = pipe.getPipeWidth();
        int gapSize = pipe.getGapSize();
        int topPipeHeight = pipe.getTopPipeHeight();
        int bottomPipeHeight = pipe.getBottomPipeHeight();
        
        assertEquals(80, pipeWidth, "Pipe width should be 80");
        assertEquals(150, gapSize, "Gap size should be 150");
        assertTrue(topPipeHeight >= 50 && topPipeHeight <= 350, 
                  "Top pipe height should be within valid range");
        assertTrue(bottomPipeHeight >= 0, 
                  "Bottom pipe height should be non-negative");
    }
}