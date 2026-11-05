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
 * This test verifies the basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Test that the game can be instantiated and started without exceptions.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testGameInstantiationAndStart() {
        // Create a new game instance - this should not throw any exceptions
        Game game = new Game();
        
        // Verify that the game initializes correctly
        assertNotNull(game);
        
        // Verify that the game starts without throwing exceptions
        assertDoesNotThrow(() -> game.startGame());
    }

    /**
     * Test the core collision detection rule.
     * This verifies one small core rule functionality.
     */
    @Test
    public void testCollisionDetectionRule() {
        // Create game components
        Bird bird = new Bird(100, 300, 1, -10);
        Pipe pipe = new Pipe(200, 150, 3, 50, 300);
        CollisionDetector collisionDetector = new CollisionDetector();
        
        // Test case 1: No collision - bird above top pipe
        bird = new Bird(100, 100, 1, -10); // Bird higher up
        assertFalse(collisionDetector.detectCollision(bird, pipe), 
                   "Bird should not collide when above top pipe");
        
        // Test case 2: Collision - bird collides with top pipe
        bird = new Bird(100, 200, 1, -10); // Bird positioned to hit top pipe
        assertTrue(collisionDetector.detectCollision(bird, pipe),
                  "Bird should collide with top pipe");
        
        // Test case 3: No collision - bird below top pipe but not hitting bottom
        bird = new Bird(100, 400, 1, -10); // Bird lower down
        assertFalse(collisionDetector.detectCollision(bird, pipe),
                   "Bird should not collide when below top pipe but above gap");
        
        // Test case 4: Collision - bird collides with bottom pipe
        bird = new Bird(100, 500, 1, -10); // Bird positioned to hit bottom pipe
        assertTrue(collisionDetector.detectCollision(bird, pipe),
                  "Bird should collide with bottom pipe");
    }
}