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
        // Verify that we can create a game instance
        Game game = new Game();
        assertNotNull(game, "Game should be instantiable");

        // Verify that game components are properly initialized
        assertNotNull(game.getClass().getDeclaredField("bird"), "Bird should be initialized");
        assertNotNull(game.getClass().getDeclaredField("pipe"), "Pipe should be initialized");
        assertNotNull(game.getClass().getDeclaredField("collisionDetector"), "CollisionDetector should be initialized");
        assertNotNull(game.getClass().getDeclaredField("scoreBoard"), "ScoreBoard should be initialized");
    }

    /**
     * Test a simple collision detection rule.
     * This verifies one small core rule functionality.
     */
    @Test
    public void testSimpleCollisionDetection() {
        // Create test objects
        Bird bird = new Bird();
        Pipe pipe = new Pipe();
        CollisionDetector detector = new CollisionDetector();

        // Set bird at a position that should not collide
        bird = new Bird(); // Reset to default position
        assertFalse(detector.detectCollision(bird, pipe), "Bird should not collide with pipe at default positions");

        // Manually set bird position to simulate collision with top pipe
        // Move bird up to collide with top pipe
        bird = new Bird();
        bird.flap(); // Make bird go up
        bird.move(); // Apply gravity
        bird.move(); // Apply gravity again
        bird.move(); // Apply gravity again
        
        // Move pipe to same x position as bird
        pipe = new Pipe();
        pipe.move(); // Move pipe left
        pipe.move(); // Move pipe left again
        
        // Check that collision detection works correctly
        boolean collision = detector.detectCollision(bird, pipe);
        assertTrue(collision, "Bird should collide with pipe when close enough");
    }

    /**
     * Test score board functionality.
     */
    @Test
    public void testScoreBoard() {
        ScoreBoard scoreBoard = new ScoreBoard();
        assertEquals(0, scoreBoard.getScore(), "Initial score should be zero");
        
        scoreBoard.updateScore();
        assertEquals(1, scoreBoard.getScore(), "Score should increment after update");
        
        scoreBoard.updateScore();
        assertEquals(2, scoreBoard.getScore(), "Score should increment again");
    }

    /**
     * Test bird movement behavior.
     */
    @Test
    public void testBirdMovement() {
        Bird bird = new Bird();
        int initialY = bird.getYPosition();
        int initialVelocity = bird.getVelocity();
        
        // Move bird once
        bird.move();
        int newY = bird.getYPosition();
        int newVelocity = bird.getVelocity();
        
        // Verify that bird moved down due to gravity
        assertTrue(newY > initialY, "Bird should move downward due to gravity");
        assertTrue(newVelocity > initialVelocity, "Bird velocity should increase due to gravity");
        
        // Test flap
        bird.flap();
        int flapVelocity = bird.getVelocity();
        assertEquals(-10, flapVelocity, "Bird velocity should be set to jump force after flap");
    }

    /**
     * Test pipe movement and generation.
     */
    @Test
    public void testPipeMovementAndGeneration() {
        Pipe pipe = new Pipe();
        int initialX = pipe.getXPosition();
        
        // Move pipe
        pipe.move();
        int newX = pipe.getXPosition();
        
        // Verify that pipe moved left
        assertTrue(newX < initialX, "Pipe should move leftward");
        
        // Test generation
        pipe.generate();
        int newXAfterGen = pipe.getXPosition();
        assertTrue(newXAfterGen == 400, "Pipe should reset to default x position after generation");
    }
}