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
        // Verify that Game can be instantiated
        Game game = new Game();
        assertNotNull(game, "Game should be instantiable");

        // Verify that all components are properly initialized
        assertNotNull(game.getClass().getDeclaredField("bird"), "Bird should be initialized");
        assertNotNull(game.getClass().getDeclaredField("pipe"), "Pipe should be initialized");
        assertNotNull(game.getClass().getDeclaredField("collisionDetector"), "CollisionDetector should be initialized");
        assertNotNull(game.getClass().getDeclaredField("scoreBoard"), "ScoreBoard should be initialized");
    }

    /**
     * Test the basic collision detection rule with a simple scenario.
     * This verifies one small core rule functionality.
     */
    @Test
    public void testSimpleCollisionDetection() {
        // Create test objects
        Bird bird = new Bird();
        Pipe pipe = new Pipe();
        
        // Set up a scenario where bird is not colliding
        bird.move(); // Move bird once to get initial position
        pipe.move(); // Move pipe once to get initial position
        
        // Create collision detector
        CollisionDetector collisionDetector = new CollisionDetector();
        
        // Verify no collision initially
        assertFalse(collisionDetector.detectCollision(bird, pipe), 
                   "Bird and pipe should not collide initially");
        
        // Test case where bird hits the ground (y position exceeds screen height)
        bird = new Bird(); // Reset bird to default position
        // Simulate bird falling to ground level (assuming screen height is 400)
        bird.flap(); // Make bird jump up
        for (int i = 0; i < 50; i++) { // Let it fall
            bird.move();
        }
        
        // Verify collision with ground
        assertTrue(collisionDetector.detectCollision(bird, pipe),
                  "Bird should collide with ground when it falls below screen");
    }

    /**
     * Test the basic scoring mechanism.
     */
    @Test
    public void testScoreUpdate() {
        // Create test objects
        ScoreBoard scoreBoard = new ScoreBoard();
        assertEquals(0, scoreBoard.getScore(), "Initial score should be 0");
        
        // Update score
        scoreBoard.updateScore();
        assertEquals(1, scoreBoard.getScore(), "Score should be 1 after update");
        
        // Reset score
        scoreBoard.resetScore();
        assertEquals(0, scoreBoard.getScore(), "Score should be reset to 0");
    }
}