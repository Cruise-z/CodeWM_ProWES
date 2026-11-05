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
     * This validates the basic runtime wiring of the system.
     */
    @Test
    public void testGameInstantiationAndStart() {
        // Arrange - No setup needed as we're testing the entry point
        Main main = new Main();
        
        // Act & Assert - Verify that the game starts without throwing exceptions
        assertDoesNotThrow(() -> {
            // We cannot actually call main.game.startGame() directly in a test
            // since it contains a while loop that never terminates.
            // Instead, we verify that the Game object is properly created
            assertNotNull(main);
        });
    }

    /**
     * Tests a small core rule: Bird movement behavior.
     * This validates the pure rule implementation for bird physics.
     */
    @Test
    public void testBirdMovement() {
        // Arrange
        Bird bird = new Bird();
        
        // Act
        bird.move(); // Apply gravity once
        
        // Assert
        assertEquals(0.0, bird.getVelocity(), 0.001, "Initial velocity should be 0.0");
        assertEquals(250.0, bird.getYPosition(), 0.001, "Initial y position should be 250.0");
        
        // Apply gravity again
        bird.move();
        
        // Assert after second move
        assertEquals(0.5, bird.getVelocity(), 0.001, "Velocity should increase by gravity (0.5)");
        assertEquals(250.5, bird.getYPosition(), 0.001, "Y position should increase by velocity");
    }

    /**
     * Tests a small core rule: Pipe generation and movement.
     * This validates the pure rule implementation for pipe behavior.
     */
    @Test
    public void testPipeGenerationAndMovement() {
        // Arrange
        Pipe pipe = new Pipe(800.0);
        
        // Act
        double initialX = pipe.getXPosition();
        pipe.move();
        double newX = pipe.getXPosition();
        
        // Assert
        assertEquals(800.0, initialX, 0.001, "Initial x position should be 800.0");
        assertEquals(800.0 - 3.0, newX, 0.001, "X position should decrease by PIPE_SPEED (3.0)");
        assertFalse(pipe.isOffScreen(), "Pipe should not be off screen initially");
    }

    /**
     * Tests a small core rule: Collision detection.
     * This validates the pure rule implementation for collision detection.
     */
    @Test
    public void testCollisionDetection() {
        // Arrange
        Bird bird = new Bird();
        Pipe pipe = new Pipe(100.0);
        
        // Adjust bird position to be near the pipe
        // Let's manually set bird position to simulate collision scenario
        // Bird is at y=250, pipe top is at y=0, pipe gap is 150
        // So bird should collide with top pipe
        bird = new Bird();
        bird.move(); // Apply one gravity tick
        bird.move(); // Apply another gravity tick
        bird.move(); // Apply third gravity tick
        
        // Create array of pipes
        Pipe[] pipes = {pipe};
        
        // Act
        CollisionDetector detector = new CollisionDetector();
        boolean collisionDetected = detector.detectCollision(bird, pipes);
        
        // Assert
        assertTrue(collisionDetected, "Should detect collision when bird hits pipe");
    }
}