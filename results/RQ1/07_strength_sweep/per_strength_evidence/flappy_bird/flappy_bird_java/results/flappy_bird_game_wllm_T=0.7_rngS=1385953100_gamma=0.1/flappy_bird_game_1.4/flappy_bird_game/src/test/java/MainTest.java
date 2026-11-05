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
     * This verifies basic runtime wiring.
     */
    @Test
    public void testGameInstantiationAndStart() {
        // Create a new game instance - this should not throw any exceptions
        Game game = new Game();
        
        // Verify that the game components are properly initialized
        assertNotNull(game.getBird());
        assertNotNull(game.getPipe());
        assertNotNull(game.getCollisionDetector());
        assertNotNull(game.getScoreBoard());
        
        // Test that we can call flap without issues
        assertDoesNotThrow(() -> game.flap());
        
        // Test that we can get the initial score
        assertEquals(0, game.getScore());
    }

    /**
     * Test a small core rule: collision detection between bird and pipe.
     * This verifies that the collision detection logic works correctly.
     */
    @Test
    public void testCollisionDetectionRule() {
        // Create a game instance
        Game game = new Game();
        
        // Get the collision detector
        CollisionDetector collisionDetector = game.getCollisionDetector();
        
        // Create a bird at a position that should collide with a pipe
        Bird bird = new Bird(100, 300, 1, -10);
        
        // Create a pipe that should collide with the bird
        Pipe pipe = new Pipe(100, 150, 3, 50, 300);
        
        // Test collision detection - bird should collide with the pipe
        assertTrue(collisionDetector.detectCollision(bird, pipe));
        
        // Create a bird that should not collide with the pipe
        Bird birdNoCollision = new Bird(200, 300, 1, -10);
        
        // Test collision detection - bird should not collide with the pipe
        assertFalse(collisionDetector.detectCollision(birdNoCollision, pipe));
    }
}