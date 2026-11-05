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
        
        // Verify that game components are properly initialized
        assertNotNull(game.getBird());
        assertNotNull(game.getPipe());
        assertNotNull(game.getScoreBoard());
        
        // Verify default game dimensions
        assertEquals(400, game.getGameWidth());
        assertEquals(600, game.getGameHeight());
    }

    /**
     * Tests the core collision detection rule with a simple scenario.
     * This validates one small core rule implementation.
     */
    @Test
    public void testCollisionDetectionBasicRule() {
        // Create game components
        Bird bird = new Bird(100, 300, 1, -10);
        Pipe pipe = new Pipe(150, 150, 3, 300, 50);
        CollisionDetector collisionDetector = new CollisionDetector(30, 30);
        
        // Test case 1: No collision - bird is far from pipe
        assertFalse(collisionDetector.detectCollision(bird, pipe));
        
        // Test case 2: Collision - bird is overlapping with top pipe
        bird.setYPosition(250); // Move bird down so it overlaps with top pipe
        assertTrue(collisionDetector.detectCollision(bird, pipe));
        
        // Test case 3: Collision - bird is overlapping with bottom pipe
        bird.setYPosition(400); // Move bird further down so it overlaps with bottom pipe
        assertTrue(collisionDetector.detectCollision(bird, pipe));
    }
}