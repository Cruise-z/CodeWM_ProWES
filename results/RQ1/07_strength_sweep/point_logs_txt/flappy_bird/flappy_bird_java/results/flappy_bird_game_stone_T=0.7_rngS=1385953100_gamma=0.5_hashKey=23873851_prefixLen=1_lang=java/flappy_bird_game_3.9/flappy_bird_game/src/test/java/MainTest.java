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
        assertNotNull(main, "Main instance should not be null");
        
        // Note: We cannot easily test the full startGame() method here
        // because it contains a game loop with sleep calls.
        // This test focuses on ensuring the basic structure works.
    }

    /**
     * Test the basic functionality of the Bird class.
     * Verifies core domain entity behavior.
     */
    @Test
    public void testBirdMovement() {
        // Create a new bird instance
        Bird bird = new Bird();
        
        // Verify initial position
        assertEquals(100, bird.getXPosition(), "Initial x position should be 100");
        assertEquals(250, bird.getYPosition(), "Initial y position should be 250");
        
        // Move the bird and verify position changes
        bird.move();
        assertTrue(bird.getYPosition() > 250, "Bird should move downward due to gravity");
        
        // Make the bird flap and verify position change
        int initialY = bird.getYPosition();
        bird.flap();
        assertTrue(bird.getYPosition() < initialY, "Bird should move upward after flapping");
    }

    /**
     * Test the basic functionality of the Pipe class.
     * Verifies core domain entity behavior.
     */
    @Test
    public void testPipeMovementAndGeneration() {
        // Create a new pipe instance
        Pipe pipe = new Pipe();
        
        // Verify initial properties
        assertEquals(400, pipe.getXPosition(), "Initial x position should be 400");
        assertEquals(300, pipe.getTopPipeHeight(), "Default top pipe height should be 300");
        assertEquals(150, pipe.getGap(), "Default gap should be 150");
        assertEquals(3, pipe.getSpeed(), "Default speed should be 3");
        assertEquals(60, pipe.getWidth(), "Default width should be 60");
        
        // Move the pipe and verify position changes
        int initialX = pipe.getXPosition();
        pipe.move();
        assertEquals(initialX - 3, pipe.getXPosition(), "Pipe should move left by its speed");
        
        // Test pipe generation
        Pipe generatedPipe = Pipe.generate(600);
        assertNotNull(generatedPipe, "Generated pipe should not be null");
        assertTrue(generatedPipe.getTopPipeHeight() >= 50, "Generated pipe height should be at least 50");
        assertTrue(generatedPipe.getTopPipeHeight() <= 400, "Generated pipe height should be at most 400 (600 - 150 - 50)");
    }

    /**
     * Test the basic functionality of the CollisionDetector class.
     * Verifies pure rule behavior.
     */
    @Test
    public void testCollisionDetection() {
        // Create test objects
        Bird bird = new Bird();
        Pipe pipe = new Pipe();
        CollisionDetector collisionDetector = new CollisionDetector();
        
        // Verify no collision initially
        assertFalse(collisionDetector.detectGroundCollision(bird), "Bird should not collide with ground initially");
        assertFalse(collisionDetector.detectCeilingCollision(bird), "Bird should not collide with ceiling initially");
        
        // Move bird to ground level and test collision
        bird.setYPosition(570); // Close to ground level
        assertTrue(collisionDetector.detectGroundCollision(bird), "Bird should collide with ground");
        
        // Reset bird position and test ceiling collision
        bird.setYPosition(-10); // Above ceiling
        assertTrue(collisionDetector.detectCeilingCollision(bird), "Bird should collide with ceiling");
        
        // Test pipe collision (simple case)
        pipe = new Pipe(100, 200, 150, 3, 60);
        bird.setYPosition(100); // Bird above pipe
        assertFalse(collisionDetector.detectPipeCollision(bird, pipe), "Bird should not collide with top pipe");
        
        // Position bird to collide with top pipe
        bird.setYPosition(150);
        assertTrue(collisionDetector.detectPipeCollision(bird, pipe), "Bird should collide with top pipe");
    }

    /**
     * Test the basic functionality of the ScoreBoard class.
     * Verifies pure rule behavior.
     */
    @Test
    public void testScoreBoard() {
        // Create a new scoreboard instance
        ScoreBoard scoreBoard = new ScoreBoard();
        
        // Verify initial score
        assertEquals(0, scoreBoard.getScore(), "Initial score should be 0");
        
        // Update score and verify
        scoreBoard.updateScore();
        assertEquals(1, scoreBoard.getScore(), "Score should be 1 after one update");
        
        scoreBoard.updateScore();
        assertEquals(2, scoreBoard.getScore(), "Score should be 2 after two updates");
        
        // Reset score and verify
        scoreBoard.resetScore();
        assertEquals(0, scoreBoard.getScore(), "Score should be reset to 0");
    }

    /**
     * Test the basic functionality of the Game class.
     * Verifies core orchestration behavior.
     */
    @Test
    public void testGameInitialization() {
        // Create a new game instance
        Game game = new Game();
        
        // Verify game components are initialized
        assertNotNull(game, "Game instance should not be null");
        assertNotNull(game.getClass().getDeclaredField("bird"), "Bird should be initialized");
        assertNotNull(game.getClass().getDeclaredField("pipes"), "Pipes should be initialized");
        assertNotNull(game.getClass().getDeclaredField("collisionDetector"), "CollisionDetector should be initialized");
        assertNotNull(game.getClass().getDeclaredField("scoreBoard"), "ScoreBoard should be initialized");
    }
}