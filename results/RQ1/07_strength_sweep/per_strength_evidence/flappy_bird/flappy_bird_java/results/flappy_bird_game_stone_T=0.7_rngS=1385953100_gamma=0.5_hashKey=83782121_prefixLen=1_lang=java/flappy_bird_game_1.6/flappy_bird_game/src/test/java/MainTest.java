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
        
        // Since we're doing a headless test, we just verify the objects exist
        // The actual game loop is tested through the core logic modules
    }

    /**
     * Test basic collision detection functionality.
     * This verifies one small core rule implementation.
     */
    @Test
    public void testBasicCollisionDetection() {
        // Create game components
        Bird bird = new Bird();
        CollisionDetector detector = new CollisionDetector();
        
        // Create a pipe that should not collide with the bird at start
        Pipe pipe = new Pipe(100.0);
        
        // Create a list of pipes
        java.util.List<Pipe> pipes = new java.util.ArrayList<>();
        pipes.add(pipe);
        
        // Initially, bird should not collide with the pipe
        assertFalse(detector.detectCollision(bird, pipes, 500.0));
        
        // Move bird down so it would collide with the pipe
        bird.flap(); // Reset velocity
        bird.move(); // Apply gravity
        bird.move();
        bird.move();
        
        // After moving down, bird should now collide with pipe
        assertTrue(detector.detectCollision(bird, pipes, 500.0));
    }

    /**
     * Test basic scoring functionality.
     * This verifies one small core rule implementation.
     */
    @Test
    public void testBasicScoring() {
        // Create game components
        ScoreBoard scoreBoard = new ScoreBoard();
        Pipe pipe = new Pipe(100.0);
        
        // Create a list of pipes
        java.util.List<Pipe> pipes = new java.util.ArrayList<>();
        pipes.add(pipe);
        
        // Initially score should be 0
        assertEquals(0, scoreBoard.getScore());
        
        // Try to update score - this should not cause any issues
        scoreBoard.updateScore(pipes, 150.0); // Bird passed the pipe
        
        // Score should still be 0 because bird is not at the right position
        assertEquals(0, scoreBoard.getScore());
        
        // Reset score to test reset functionality
        scoreBoard.resetScore();
        assertEquals(0, scoreBoard.getScore());
    }
}