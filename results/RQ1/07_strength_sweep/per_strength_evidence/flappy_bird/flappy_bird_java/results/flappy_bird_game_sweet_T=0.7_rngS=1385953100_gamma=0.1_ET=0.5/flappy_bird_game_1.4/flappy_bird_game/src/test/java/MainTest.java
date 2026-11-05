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
     * Tests that the game can be instantiated and started without throwing exceptions.
     * This validates the basic runtime wiring.
     */
    @Test
    public void testGameInitializationAndStart() {
        // Create a new game instance - this should not throw any exceptions
        Game game = new Game();
        
        // Verify that the game components are properly initialized
        assertNotNull(game.getBird(), "Bird should be initialized");
        assertNotNull(game.getPipe(), "Pipe should be initialized");
        assertNotNull(game.getScore(), "Score should be initialized");
        
        // Test that we can call flap without issues
        assertDoesNotThrow(() -> game.flap(), "Flap operation should not throw exception");
        
        // Test that we can reset the game without issues
        assertDoesNotThrow(() -> game.resetGame(), "Reset game should not throw exception");
    }

    /**
     * Tests a small core rule: collision detection between bird and pipe.
     * This validates the pure rule implementation in CollisionDetector.
     */
    @Test
    public void testCollisionDetection() {
        // Create a bird at a position where it should collide with a pipe
        Bird bird = new Bird(100, 300, 1, -10);
        
        // Create a pipe that will cause collision
        Pipe pipe = new Pipe(100, 150, 3, 300, 50);
        
        // Create collision detector
        CollisionDetector collisionDetector = new CollisionDetector(30, 30);
        
        // Test collision detection - bird and pipe should collide in this setup
        assertTrue(collisionDetector.detectCollision(bird, pipe), 
                   "Bird and pipe should collide in this setup");
        
        // Create a bird that should not collide
        Bird birdNoCollision = new Bird(200, 300, 1, -10);
        
        // Test no collision
        assertFalse(collisionDetector.detectCollision(birdNoCollision, pipe),
                    "Bird and pipe should not collide in this setup");
    }
}