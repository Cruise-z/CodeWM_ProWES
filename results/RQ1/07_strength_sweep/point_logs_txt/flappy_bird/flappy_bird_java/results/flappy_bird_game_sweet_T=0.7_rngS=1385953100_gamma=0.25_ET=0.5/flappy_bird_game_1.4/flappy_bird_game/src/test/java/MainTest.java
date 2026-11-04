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
 * Tests basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Test that the game can be instantiated and started without exceptions.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testGameInitializationAndStart() {
        // Create a new game instance - this should not throw any exceptions
        Game game = new Game();
        
        // Verify that all components are properly initialized
        assertNotNull(game);
        
        // Call startGame method - this should not throw any exceptions
        assertDoesNotThrow(() -> game.startGame());
    }

    /**
     * Test the core collision detection rule with a simple scenario.
     * This verifies one small core rule functionality.
     */
    @Test
    public void testCollisionDetectionBasicRule() {
        // Create game components
        Bird bird = new Bird();
        Pipe pipe = new Pipe();
        CollisionDetector collisionDetector = new CollisionDetector();
        
        // Set up a scenario where there's no collision
        bird.flap(); // Make bird go up
        bird.move(); // Apply gravity
        pipe.generate(550); // Generate a pipe
        
        // Verify no collision initially
        assertFalse(collisionDetector.detectCollision(bird, pipe));
        
        // Move bird down to simulate passing through pipe
        bird.move();
        bird.move();
        
        // Verify no collision after moving down
        assertFalse(collisionDetector.detectCollision(bird, pipe));
        
        // Move bird further down to create a collision with bottom pipe
        bird.move();
        bird.move();
        bird.move();
        
        // Verify collision with bottom pipe
        assertTrue(collisionDetector.detectCollision(bird, pipe));
    }
}