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
 * This test verifies the basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests the basic runtime wiring by ensuring the game can be instantiated and started.
     * This verifies that all core components are properly connected.
     */
    @Test
    public void testGameInitializationAndStart() {
        // Verify that we can create a game instance
        Game game = new Game();
        assertNotNull(game, "Game instance should not be null");

        // Verify initial game state
        assertEquals(0, game.getScore(), "Initial score should be 0");
        assertFalse(game.isGameOver(), "Game should not be over initially");

        // Verify that bird and pipe are properly initialized
        assertNotNull(game.getBird(), "Bird should be initialized");
        assertNotNull(game.getPipe(), "Pipe should be initialized");

        // Test basic game flow
        game.flap(); // Make the bird flap
        game.startGame(); // Start the game loop

        // Verify that the game state changes appropriately after starting
        // Note: In a real implementation, this would involve more complex assertions
        // For now, we just verify that no exceptions are thrown
        assertDoesNotThrow(() -> game.startGame(), "Starting game should not throw exception");
    }

    /**
     * Tests one small core rule: collision detection between bird and pipe.
     * This verifies that the collision detection logic works correctly.
     */
    @Test
    public void testCollisionDetection() {
        // Create a game instance
        Game game = new Game();
        
        // Get the bird and pipe
        Bird bird = game.getBird();
        Pipe pipe = game.getPipe();
        
        // Create a collision detector
        CollisionDetector collisionDetector = new CollisionDetector();
        
        // Test case 1: No collision (bird far from pipe)
        bird = new Bird(100, 300, 1, -10); // Normal bird
        pipe = new Pipe(400, 150, 3, 300, 50); // Normal pipe
        
        // Verify no collision when bird is far from pipe
        assertFalse(collisionDetector.detectCollision(bird, pipe), 
                   "No collision expected when bird is far from pipe");
        
        // Test case 2: Collision with top pipe
        bird = new Bird(420, 100, 1, -10); // Bird positioned to collide with top pipe
        pipe = new Pipe(400, 150, 3, 300, 50); // Normal pipe
        
        assertTrue(collisionDetector.detectCollision(bird, pipe), 
                  "Collision expected with top pipe");
        
        // Test case 3: Collision with bottom pipe
        bird = new Bird(420, 500, 1, -10); // Bird positioned to collide with bottom pipe
        pipe = new Pipe(400, 150, 3, 300, 50); // Normal pipe
        
        assertTrue(collisionDetector.detectCollision(bird, pipe), 
                  "Collision expected with bottom pipe");
    }
}