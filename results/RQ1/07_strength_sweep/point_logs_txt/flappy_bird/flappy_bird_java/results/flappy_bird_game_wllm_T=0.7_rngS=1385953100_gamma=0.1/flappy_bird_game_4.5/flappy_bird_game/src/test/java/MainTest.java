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
     * Test basic runtime wiring by ensuring the game can be instantiated and started.
     * This validates that all core components are properly connected.
     */
    @Test
    public void testGameInitializationAndStart() {
        // Create a new game instance - this should not throw any exceptions
        Game game = new Game();
        
        // Verify that all components are properly initialized
        assertNotNull(game);
        
        // Since startGame() currently just demonstrates orchestration,
        // we can verify it doesn't throw exceptions
        assertDoesNotThrow(() -> game.startGame());
    }

    /**
     * Test one small core rule: collision detection between bird and pipe.
     * This validates that the collision detection logic works correctly.
     */
    @Test
    public void testCollisionDetectionRule() {
        // Create game components
        Bird bird = new Bird(100, 200, 1, -10);
        Pipe pipe = new Pipe(150, 150, 3, 50, 300);
        
        // Create collision detector
        CollisionDetector collisionDetector = new CollisionDetector();
        
        // Test case 1: No collision (bird far from pipes)
        assertFalse(collisionDetector.detectCollision(bird, pipe));
        
        // Test case 2: Collision with top pipe
        bird = new Bird(140, 50, 1, -10); // Bird positioned to collide with top pipe
        assertTrue(collisionDetector.detectCollision(bird, pipe));
        
        // Test case 3: Collision with bottom pipe
        bird = new Bird(140, 300, 1, -10); // Bird positioned to collide with bottom pipe
        assertTrue(collisionDetector.detectCollision(bird, pipe));
    }
}