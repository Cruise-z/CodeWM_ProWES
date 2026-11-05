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
        assertNotNull(main, "Main should be instantiable");
        
        // Note: We cannot easily test the full startGame() execution here
        // because it contains an infinite loop. This test ensures the
        // runtime setup works correctly.
    }

    /**
     * Test the basic functionality of the Bird class.
     * Verifies core domain entity behavior.
     */
    @Test
    public void testBirdMovement() {
        // Create a new bird
        Bird bird = new Bird();
        
        // Verify initial position
        assertEquals(100, bird.getXPosition(), "Initial X position should be 100");
        assertEquals(250, bird.getYPosition(), "Initial Y position should be 250");
        
        // Move the bird
        bird.move();
        
        // After moving, position should change due to gravity
        assertTrue(bird.getYPosition() > 250, "Bird should move downward due to gravity");
        
        // Make the bird flap
        int initialY = bird.getYPosition();
        bird.flap();
        
        // After flapping, position should change upward
        assertTrue(bird.getYPosition() < initialY, "Bird should move upward after flapping");
    }

    /**
     * Test the basic functionality of the Pipe class.
     * Verifies core domain entity behavior.
     */
    @Test
    public void testPipeMovementAndGeneration() {
        // Create a new pipe
        Pipe pipe = new Pipe();
        
        // Verify initial properties
        assertEquals(400, pipe.getXPosition(), "Initial X position should be 400");
        assertEquals(300, pipe.getTopPipeHeight(), "Default top pipe height should be 300");
        assertEquals(150, pipe.getGap(), "Default gap should be 150");
        assertEquals(3, pipe.getSpeed(), "Default speed should be 3");
        assertEquals(60, pipe.getWidth(), "Default width should be 60");
        
        // Move the pipe
        int initialX = pipe.getXPosition();
        pipe.move();
        
        // After moving, X position should decrease
        assertTrue(pipe.getXPosition() < initialX, "Pipe should move leftward");
        
        // Generate a new pipe
        Pipe generatedPipe = Pipe.generate(600);
        assertNotNull(generatedPipe, "Generated pipe should not be null");
        
        // Verify generated pipe properties
        assertEquals(400, generatedPipe.getXPosition(), "Generated pipe X position should be 400");
        assertTrue(generatedPipe.getTopPipeHeight() > 0, "Generated pipe height should be positive");
        assertTrue(generatedPipe.getTopPipeHeight() < 400, "Generated pipe height should be less than max");
    }

    /**
     * Test the basic functionality of the CollisionDetector class.
     * Verifies pure rule behavior.
     */
    @Test
    public void testCollisionDetection() {
        // Create a collision detector
        CollisionDetector detector = new CollisionDetector();
        
        // Create a bird and some pipes
        Bird bird = new Bird();
        Pipe pipe = new Pipe(200, 200, 150, 3, 60);
        
        // Create a list of pipes
        java.util.List<Pipe> pipes = new java.util.ArrayList<>();
        pipes.add(pipe);
        
        // Test collision with ground (bird at ground level)
        bird.setYPosition(550); // Ground level
        assertTrue(detector.detectCollision(bird, pipes), "Should detect collision with ground");
        
        // Reset bird position
        bird.setYPosition(250);
        
        // Test collision with ceiling
        bird.setYPosition(0);
        assertTrue(detector.detectCollision(bird, pipes), "Should detect collision with ceiling");
        
        // Reset bird position
        bird.setYPosition(250);
        
        // Test no collision
        assertFalse(detector.detectCollision(bird, pipes), "Should not detect collision when bird is safe");
    }

    /**
     * Test the basic functionality of the ScoreBoard class.
     * Verifies pure rule behavior.
     */
    @Test
    public void testScoreBoard() {
        // Create a score board
        ScoreBoard scoreBoard = new ScoreBoard();
        
        // Verify initial score
        assertEquals(0, scoreBoard.getScore(), "Initial score should be 0");
        
        // Update score
        scoreBoard.updateScore();
        assertEquals(1, scoreBoard.getScore(), "Score should be 1 after update");
        
        // Update score again
        scoreBoard.updateScore();
        assertEquals(2, scoreBoard.getScore(), "Score should be 2 after second update");
        
        // Reset score
        scoreBoard.resetScore();
        assertEquals(0, scoreBoard.getScore(), "Score should be reset to 0");
    }

    /**
     * Test the basic functionality of the Game class.
     * Verifies core orchestration behavior.
     */
    @Test
    public void testGameOrchestration() {
        // Create a game
        Game game = new Game();
        
        // Verify initial state
        assertEquals(0, game.getScore(), "Initial score should be 0");
        
        // Verify bird and pipes exist
        assertNotNull(game.getBird(), "Bird should not be null");
        assertNotNull(game.getPipes(), "Pipes list should not be null");
        
        // Verify game components are properly initialized
        assertNotNull(game.getBird(), "Bird should be initialized");
        assertNotNull(game.getPipes(), "Pipes should be initialized");
        assertNotNull(game.getCollisionDetector(), "CollisionDetector should be initialized");
        assertNotNull(game.getScoreBoard(), "ScoreBoard should be initialized");
    }
}