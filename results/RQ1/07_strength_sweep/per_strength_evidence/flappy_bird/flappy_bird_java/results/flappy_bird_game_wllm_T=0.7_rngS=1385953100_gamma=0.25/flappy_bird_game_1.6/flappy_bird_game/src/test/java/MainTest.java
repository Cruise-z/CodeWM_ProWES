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
     * Test that the game can be initialized and started without exceptions.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testGameInitializationAndStart() {
        // Create a new game instance - this should not throw any exceptions
        Game game = new Game();
        
        // Verify that game components are properly initialized
        assertNotNull(game);
        assertNotNull(game.bird);
        assertNotNull(game.pipe);
        assertNotNull(game.collisionDetector);
        assertNotNull(game.scoreBoard);
        
        // Test that we can call getScore() without exception
        int initialScore = game.getScore();
        assertEquals(0, initialScore, "Initial score should be 0");
    }

    /**
     * Test the core collision detection rule with a simple scenario.
     * This verifies one small core rule functionality.
     */
    @Test
    public void testSimpleCollisionDetection() {
        // Create game components
        Bird bird = new Bird();
        Pipe pipe = new Pipe();
        CollisionDetector collisionDetector = new CollisionDetector();
        
        // Set up a simple scenario where bird is not colliding
        bird.setXPosition(100);
        bird.setYPosition(200);
        pipe.setXPosition(150);
        pipe.setTopPipeHeight(150);
        pipe.setBottomPipeHeight(150);
        pipe.setGapSize(100);
        
        // Test that no collision occurs in this scenario
        boolean collision = collisionDetector.detectCollision(bird, pipe);
        assertFalse(collision, "Bird should not collide with pipe in this scenario");
        
        // Set up a scenario where bird collides with top pipe
        bird.setYPosition(100);
        collision = collisionDetector.detectCollision(bird, pipe);
        assertTrue(collision, "Bird should collide with top pipe");
        
        // Reset bird position and test collision with bottom pipe
        bird.setYPosition(300);
        collision = collisionDetector.detectCollision(bird, pipe);
        assertTrue(collision, "Bird should collide with bottom pipe");
    }
}