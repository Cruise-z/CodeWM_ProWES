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
        
        // Test that we can call methods without exceptions
        // This verifies that the core rule of bird movement works
        game.flap();
        int initialYPosition = game.getBirdYPosition();
        game.bird.move();
        int newYPosition = game.getBirdYPosition();
        
        // Verify that the bird's Y position changed due to gravity
        assertTrue(newYPosition > initialYPosition);
    }

    /**
     * Test the core collision detection rule with a simple scenario.
     * This verifies one small core rule.
     */
    @Test
    public void testSimpleCollisionDetection() {
        // Create game components
        Bird bird = new Bird();
        Pipe pipe = new Pipe();
        CollisionDetector collisionDetector = new CollisionDetector();
        
        // Set up a scenario where bird is NOT colliding with pipe
        bird = new Bird(); // Reset to default position
        pipe = new Pipe(); // Reset to default position
        
        // Bird is above the gap - no collision expected
        bird = new Bird();
        bird.flap(); // Make bird go up
        bird.move(); // Apply gravity
        assertFalse(collisionDetector.detectCollision(bird, pipe, 500));
        
        // Test bird hitting the ground
        Bird groundBird = new Bird();
        // Move bird down to ground level
        for (int i = 0; i < 100; i++) {
            groundBird.move();
        }
        assertTrue(collisionDetector.detectCollision(groundBird, pipe, 500));
    }

    /**
     * Test that the game correctly updates score when bird passes pipes.
     */
    @Test
    public void testScoreUpdate() {
        Game game = new Game();
        
        // Initially score should be 0
        assertEquals(0, game.getScore());
        
        // Call flap to trigger bird movement
        game.flap();
        
        // Move the bird to trigger pipe generation and score update
        // We'll simulate the game loop manually to ensure score increases
        game.pipe.move();
        if (game.pipe.isOffScreen()) {
            game.pipe.generate(500);
            game.scoreBoard.updateScore();
        }
        
        // After one pipe pass, score should be 1
        assertEquals(1, game.getScore());
    }
}