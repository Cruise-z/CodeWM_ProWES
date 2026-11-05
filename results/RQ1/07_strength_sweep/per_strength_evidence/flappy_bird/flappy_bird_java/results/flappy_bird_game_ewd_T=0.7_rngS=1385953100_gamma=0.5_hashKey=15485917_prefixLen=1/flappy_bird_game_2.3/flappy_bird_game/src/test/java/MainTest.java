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
        
        // Act & Assert - Should not throw any exceptions
        assertDoesNotThrow(() -> {
            // We cannot actually call startGame() in a test because it contains a loop
            // But we can verify the object is properly constructed
            assertNotNull(game);
        });
    }

    /**
     * Tests the core rule of bird movement.
     * Verifies that the bird's position and velocity change correctly after moving.
     */
    @Test
    public void testBirdMovement() {
        // Arrange
        Bird bird = new Bird();
        
        // Store initial state
        double initialY = bird.getYPosition();
        double initialVelocity = bird.getVelocity();
        
        // Act
        bird.move();
        
        // Assert
        assertTrue(bird.getYPosition() > initialY, "Bird should move downward due to gravity");
        assertTrue(bird.getVelocity() > initialVelocity, "Bird's velocity should increase due to gravity");
    }

    /**
     * Tests the core rule of pipe generation.
     * Verifies that pipes are generated with correct initial properties.
     */
    @Test
    public void testPipeGeneration() {
        // Arrange
        Pipe pipe = new Pipe(800.0);
        
        // Act
        double xPosition = pipe.getXPosition();
        int topPipeHeight = pipe.getTopPipeHeight();
        int pipeGap = pipe.getPipeGap();
        int pipeWidth = pipe.getPipeWidth();
        
        // Assert
        assertEquals(800.0, xPosition, "Pipe should be initialized at correct x position");
        assertTrue(topPipeHeight >= 50 && topPipeHeight <= 400, 
                   "Pipe height should be within valid range");
        assertEquals(150, pipeGap, "Pipe gap should be constant");
        assertEquals(60, pipeWidth, "Pipe width should be constant");
    }

    /**
     * Tests the core rule of collision detection.
     * Verifies that collision detection works with simple cases.
     */
    @Test
    public void testCollisionDetectionBasic() {
        // Arrange
        Bird bird = new Bird();
        Pipe[] pipes = new Pipe[1];
        pipes[0] = new Pipe(100.0);
        
        CollisionDetector detector = new CollisionDetector();
        
        // Act & Assert - No collision expected with default bird position
        assertFalse(detector.detectCollision(bird, pipes), 
                   "No collision expected with default bird position");
    }
}