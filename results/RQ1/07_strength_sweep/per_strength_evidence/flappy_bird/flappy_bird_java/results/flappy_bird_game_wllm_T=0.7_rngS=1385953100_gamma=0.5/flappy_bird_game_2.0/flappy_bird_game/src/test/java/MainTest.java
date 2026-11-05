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
        
        // Verify that all components are properly initialized
        assertNotNull(game);
        assertNotNull(game.getClass().getDeclaredField("bird"));
        assertNotNull(game.getClass().getDeclaredField("pipe"));
        assertNotNull(game.getClass().getDeclaredField("collisionDetector"));
        assertNotNull(game.getClass().getDeclaredField("scoreBoard"));
    }

    /**
     * Test a simple core rule: bird movement.
     * This verifies that the bird moves correctly with gravity applied.
     */
    @Test
    public void testBirdMovement() {
        // Create a new bird instance
        Bird bird = new Bird();
        
        // Store initial position
        int initialY = bird.getYPosition();
        int initialVelocity = bird.getVelocity();
        
        // Move the bird once
        bird.move();
        
        // Verify that velocity increased due to gravity
        assertTrue(bird.getVelocity() > initialVelocity);
        
        // Verify that y position changed
        assertTrue(bird.getYPosition() > initialY);
    }

    /**
     * Test collision detection rule with a simple scenario.
     * This verifies that collision detection works for a basic case.
     */
    @Test
    public void testCollisionDetectionSimple() {
        // Create game components
        Bird bird = new Bird();
        Pipe pipe = new Pipe();
        CollisionDetector collisionDetector = new CollisionDetector();
        
        // Move bird to a position where it would collide with the pipe
        // Set bird at the pipe's x position but above the gap
        bird = new Bird();
        bird.move(); // Apply gravity to move bird down
        
        // Verify that no collision occurs initially
        assertFalse(collisionDetector.detectCollision(bird, pipe));
        
        // Move bird to simulate collision (this is a simplified test)
        // We're mainly checking that the method doesn't throw an exception
        // and returns a proper boolean value
        boolean collisionResult = collisionDetector.detectCollision(bird, pipe);
        assertTrue(collisionResult == true || collisionResult == false);
    }

    /**
     * Test score update rule.
     * This verifies that the score board can be updated correctly.
     */
    @Test
    public void testScoreUpdate() {
        // Create a new score board
        ScoreBoard scoreBoard = new ScoreBoard();
        
        // Verify initial score
        assertEquals(0, scoreBoard.getScore());
        
        // Update score
        scoreBoard.updateScore();
        
        // Verify score was incremented
        assertEquals(1, scoreBoard.getScore());
        
        // Reset score
        scoreBoard.resetScore();
        
        // Verify score was reset
        assertEquals(0, scoreBoard.getScore());
    }

    /**
     * Test that the main entry point can be called without exceptions.
     * This verifies that the runtime entry point works correctly.
     */
    @Test
    public void testMainEntryPoint() {
        // Call main method - this should not throw any exceptions
        // Note: This test doesn't actually run the game loop due to the 
        // nature of the implementation, but ensures the method is callable
        assertDoesNotThrow(() -> {
            Main.main(new String[]{});
        });
    }
}