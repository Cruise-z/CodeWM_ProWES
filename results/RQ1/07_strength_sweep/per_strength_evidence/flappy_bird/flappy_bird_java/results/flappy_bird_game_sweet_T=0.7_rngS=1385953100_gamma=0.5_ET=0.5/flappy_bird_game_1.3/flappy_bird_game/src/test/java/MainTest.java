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
        // Create a new game instance - this should not throw any exceptions
        Game game = new Game();
        
        // Verify that all components are properly initialized
        assertNotNull(game);
        
        // Try to start the game - this should not throw any exceptions
        // Note: This test doesn't actually run the game loop, just verifies
        // that the startGame method can be called without throwing exceptions
        assertDoesNotThrow(() -> {
            game.startGame();
        });
    }

    /**
     * Test the core collision detection rule with a simple scenario.
     * Verifies that collision detection works correctly for a basic case.
     */
    @Test
    public void testSimpleCollisionDetection() {
        // Create game components
        Bird bird = new Bird();
        Pipe pipe = new Pipe();
        CollisionDetector collisionDetector = new CollisionDetector();
        
        // Move the bird to a position where it should not collide initially
        bird.move(); // Apply gravity
        assertEquals(300, bird.getYPosition()); // Initial position should be 300
        
        // Move the pipe to a position where it should not collide with bird
        pipe.move();
        assertTrue(pipe.getXPosition() < 400); // Pipe should have moved
        
        // Test that no collision occurs in this scenario
        assertFalse(collisionDetector.detectCollision(bird, pipe));
        
        // Move bird to ground level to trigger ground collision
        bird.flap(); // Reset velocity to jump force
        for (int i = 0; i < 50; i++) { // Apply enough gravity to reach ground
            bird.move();
        }
        
        // Now bird should be near ground level
        assertTrue(bird.getYPosition() > 550); // Should be close to ground level
        
        // Test collision with ground
        assertTrue(collisionDetector.detectCollision(bird, pipe));
    }

    /**
     * Test that the score board updates correctly.
     * This verifies one small core rule related to scoring.
     */
    @Test
    public void testScoreBoardUpdate() {
        // Create score board
        ScoreBoard scoreBoard = new ScoreBoard();
        
        // Verify initial score
        assertEquals(0, scoreBoard.getScore());
        
        // Update score multiple times
        scoreBoard.updateScore();
        assertEquals(1, scoreBoard.getScore());
        
        scoreBoard.updateScore();
        assertEquals(2, scoreBoard.getScore());
        
        // Verify score persistence
        assertEquals(2, scoreBoard.getScore());
    }
}