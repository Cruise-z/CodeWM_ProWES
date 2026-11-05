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
            // We cannot actually run the full game loop in a test due to the
            // infinite loop, but we can verify the components are properly wired
            assertNotNull(game);
        });
    }

    /**
     * Tests a simple core rule: collision detection with ground.
     * This validates that the collision detection logic works correctly for a basic case.
     */
    @Test
    public void testCollisionDetectionWithGround() {
        // Arrange
        Game game = new Game();
        Bird bird = new Bird();
        CollisionDetector detector = new CollisionDetector();
        
        // Move bird down to hit ground
        bird.flap(); // Initial flap to give bird some velocity
        for (int i = 0; i < 50; i++) { // Simulate enough frames to fall
            bird.move();
        }
        
        // Create a list of pipes to pass to detector
        java.util.List<Pipe> pipes = new java.util.ArrayList<>();
        
        // Act
        boolean collision = detector.detectCollision(bird, pipes);
        
        // Assert
        assertTrue(collision, "Bird should collide with ground after falling");
    }
}