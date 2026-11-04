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
     * This test ensures that the Main class can properly initialize and start the game.
     */
    @Test
    public void testGameInitializationAndStart() {
        // Create a new game instance
        Game game = new Game();
        
        // Verify that all components are properly initialized
        assertNotNull(game.getBird(), "Bird should be initialized");
        assertNotNull(game.getPipe(), "Pipe should be initialized");
        assertNotNull(game.getCollisionDetector(), "CollisionDetector should be initialized");
        assertNotNull(game.getScoreBoard(), "ScoreBoard should be initialized");
        
        // Test that the game can be started without throwing exceptions
        // Note: This test doesn't actually run the game loop due to the nature of the implementation
        // but verifies that the game structure is sound
        assertDoesNotThrow(() -> {
            // Just verify we can access the methods without exception
            game.getScore();
            game.getBird();
            game.getPipe();
            game.getCollisionDetector();
            game.getScoreBoard();
        }, "Game components should be accessible without exceptions");
    }

    /**
     * Test one small core rule: collision detection between bird and pipe.
     * This test verifies that the collision detection logic works correctly
     * for a simple case where bird collides with a pipe.
     */
    @Test
    public void testSimpleCollisionDetection() {
        // Create instances of game components
        Bird bird = new Bird();
        Pipe pipe = new Pipe();
        CollisionDetector collisionDetector = new CollisionDetector();
        
        // Set up a scenario where bird collides with top pipe
        bird.setXPosition(100);
        bird.setYPosition(50); // Bird is high up, near top pipe
        pipe.setXPosition(100);
        pipe.setTopPipeHeight(100); // Top pipe is short
        pipe.setBottomPipeHeight(300); // Bottom pipe fills the rest
        pipe.setGapSize(100); // Gap between pipes
        
        // Test collision detection
        boolean collision = collisionDetector.detectCollision(bird, pipe);
        
        // Verify that collision is detected
        assertTrue(collision, "Bird should collide with top pipe");
        
        // Test another scenario: bird collides with bottom pipe
        bird.setYPosition(250); // Bird is low down, near bottom pipe
        collision = collisionDetector.detectCollision(bird, pipe);
        
        // Verify that collision is detected
        assertTrue(collision, "Bird should collide with bottom pipe");
        
        // Test no collision case: bird is in the gap
        bird.setYPosition(150); // Bird is in the middle of the gap
        collision = collisionDetector.detectCollision(bird, pipe);
        
        // Verify that no collision is detected
        assertFalse(collision, "Bird should not collide when in the gap");
    }
}