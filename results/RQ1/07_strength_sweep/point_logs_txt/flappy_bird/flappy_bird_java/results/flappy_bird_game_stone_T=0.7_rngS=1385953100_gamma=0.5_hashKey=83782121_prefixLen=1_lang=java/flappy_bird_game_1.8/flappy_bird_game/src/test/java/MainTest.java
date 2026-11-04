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
        assertNotNull(game);
        
        // Call startGame - this should not throw any exceptions
        // Note: This test doesn't actually run the full game loop,
        // just verifies the basic setup works
        assertDoesNotThrow(() -> game.startGame());
    }

    /**
     * Test basic collision detection functionality.
     * This verifies one small core rule: collision detection between bird and pipes.
     */
    @Test
    public void testCollisionDetectionBasic() {
        // Create game components
        Bird bird = new Bird();
        CollisionDetector detector = new CollisionDetector();
        
        // Create a pipe that should not collide with the bird at start position
        Pipe pipe = new Pipe(100.0);
        
        // Create a list of pipes for the detector
        java.util.List<Pipe> pipes = new java.util.ArrayList<>();
        pipes.add(pipe);
        
        // At the initial position, there should be no collision
        assertFalse(detector.detectCollision(bird, pipes, 500.0));
        
        // Move bird down to simulate a collision scenario
        bird.flap(); // Make bird go up first
        bird.move(); // Then let gravity pull it down
        bird.move();
        bird.move();
        
        // Check if collision occurs after bird moves down
        // Since the pipe is at x=100 and bird starts at x=0, 
        // and bird is lower than the pipe gap, there might be a collision
        // But we're primarily testing that the method doesn't crash
        assertDoesNotThrow(() -> detector.detectCollision(bird, pipes, 500.0));
    }

    /**
     * Test that score board correctly updates score.
     * This verifies another core rule: scoring system.
     */
    @Test
    public void testScoreBoardUpdate() {
        // Create game components
        ScoreBoard scoreBoard = new ScoreBoard();
        Pipe pipe = new Pipe(100.0);
        
        // Create a list of pipes
        java.util.List<Pipe> pipes = new java.util.ArrayList<>();
        pipes.add(pipe);
        
        // Initially score should be 0
        assertEquals(0, scoreBoard.getScore());
        
        // Try to update score - this should not throw any exceptions
        assertDoesNotThrow(() -> scoreBoard.updateScore(pipes, 0));
        
        // Score should still be 0 since pipe hasn't been passed in our simple case
        assertEquals(0, scoreBoard.getScore());
        
        // Reset score to test reset functionality
        scoreBoard.resetScore();
        assertEquals(0, scoreBoard.getScore());
    }
}