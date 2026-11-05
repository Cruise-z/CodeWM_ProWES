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

package com.flappybird;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Protocol-level test for the Flappy Bird game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests that the game can be instantiated and started without throwing exceptions.
     * This validates basic runtime wiring.
     */
    @Test
    public void testGameInstantiationAndStart() {
        // Arrange
        Game game = new Game();
        
        // Act & Assert
        assertNotNull(game, "Game should be instantiated successfully");
        
        // Verify initial game state
        assertFalse(game.isGameOver(), "Game should not be over at start");
        assertEquals(0, game.getScore(), "Initial score should be zero");
    }

    /**
     * Tests a simple core rule: bird movement logic.
     * This validates the basic behavior of the Bird class.
     */
    @Test
    public void testBirdMovement() {
        // Arrange
        Bird bird = new Bird();
        
        // Initial state
        double initialY = bird.getYPosition();
        double initialVelocity = bird.getYVelocity();
        
        // Act
        bird.move();
        
        // Assert
        assertTrue(bird.getYPosition() > initialY, "Bird should move downward after one move");
        assertTrue(bird.getYVelocity() > initialVelocity, "Bird velocity should increase due to gravity");
    }

    /**
     * Tests pipe generation logic.
     * This validates the basic behavior of the Pipe class.
     */
    @Test
    public void testPipeGeneration() {
        // Arrange
        Pipe pipe = new Pipe(400.0);
        
        // Act
        double initialX = pipe.getXPosition();
        double initialTopHeight = pipe.getTopPipeHeight();
        double initialBottomY = pipe.getBottomPipeY();
        
        // Assert
        assertNotNull(pipe, "Pipe should be instantiated successfully");
        assertEquals(400.0, initialX, "Pipe should start at correct x position");
        assertTrue(initialTopHeight >= 50 && initialTopHeight <= 300, 
                   "Top pipe height should be within valid range");
        assertEquals(initialTopHeight + 150, initialBottomY, 
                     "Bottom pipe y position should be calculated correctly");
    }

    /**
     * Tests collision detection logic.
     * This validates the basic behavior of the CollisionDetector class.
     */
    @Test
    public void testCollisionDetection() {
        // Arrange
        Bird bird = new Bird();
        Pipe pipe = new Pipe(100.0);
        CollisionDetector detector = new CollisionDetector();
        
        // Act & Assert
        // Test collision with ground (should collide)
        bird = new Bird(); // Reset bird to initial position
        bird.move(); // Move bird down to ground level
        boolean collisionWithGround = detector.detectCollision(bird, pipe, 500);
        
        assertTrue(collisionWithGround, "Should detect collision with ground");
        
        // Test no collision when bird is in safe zone
        bird = new Bird();
        bird.flap(); // Make bird fly up
        bird.move();
        bird.move();
        boolean collisionWithPipe = detector.detectCollision(bird, pipe, 500);
        
        assertFalse(collisionWithPipe, "Should not detect collision when bird is safe");
    }
}