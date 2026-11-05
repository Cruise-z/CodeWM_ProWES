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
     * Test that the game can be instantiated and started without throwing exceptions.
     * This validates the basic runtime wiring.
     */
    @Test
    public void testGameInitializationAndStart() {
        // Create a new game instance - this should not throw any exceptions
        Game game = new Game();
        
        // Verify that the game components are properly initialized
        assertNotNull(game);
        
        // Test that we can call flap method without issues
        assertDoesNotThrow(() -> game.flap());
        
        // Test that we can get score without issues
        assertDoesNotThrow(() -> game.getScore());
        
        // Test that we can reset game without issues
        assertDoesNotThrow(() -> game.resetGame());
    }

    /**
     * Test one small core rule: collision detection between bird and pipe.
     * This validates that the collision detection logic works correctly.
     */
    @Test
    public void testCollisionDetectionBasic() {
        // Create game components
        Bird bird = new Bird(100, 300, 1, -10);
        Pipe pipe = new Pipe(150, 150, 3, 50, 300);
        CollisionDetector collisionDetector = new CollisionDetector();
        
        // Test case 1: No collision (bird is far from pipe)
        assertFalse(collisionDetector.detectCollision(bird, pipe));
        
        // Test case 2: Collision with top pipe
        // Move bird to position that would collide with top pipe
        bird = new Bird(150, 100, 1, -10); // Bird at position that should collide with top pipe
        assertTrue(collisionDetector.detectCollision(bird, pipe));
        
        // Test case 3: Collision with bottom pipe
        // Move bird to position that would collide with bottom pipe
        bird = new Bird(150, 400, 1, -10); // Bird at position that should collide with bottom pipe
        assertTrue(collisionDetector.detectCollision(bird, pipe));
    }

    /**
     * Test that the game can be started and runs without throwing exceptions.
     * This validates the basic runtime wiring.
     */
    @Test
    public void testGameStart() {
        // Create a new game instance
        Game game = new Game();
        
        // Test that we can call startGame without throwing exceptions
        // Note: This test doesn't actually run the full game loop due to the nature of the implementation
        // but verifies that the method exists and doesn't throw unexpected exceptions
        assertDoesNotThrow(() -> game.startGame());
    }
}