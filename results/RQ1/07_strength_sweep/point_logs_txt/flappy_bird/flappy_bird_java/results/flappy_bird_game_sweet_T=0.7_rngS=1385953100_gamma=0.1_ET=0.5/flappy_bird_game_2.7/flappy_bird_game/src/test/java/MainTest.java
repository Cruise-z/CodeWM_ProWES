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
     * Tests that the game can be instantiated and started without exceptions.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testGameInitializationAndStart() {
        // Test that we can create a game instance
        Game game = new Game();
        assertNotNull(game, "Game instance should not be null");

        // Test that we can call startGame without exception
        assertDoesNotThrow(() -> game.startGame(), "startGame() should not throw an exception");
    }

    /**
     * Tests the core collision detection rule with a simple scenario.
     * This verifies one small core rule.
     */
    @Test
    public void testCollisionDetectionBasic() {
        // Create game components
        Bird bird = new Bird();
        Pipe pipe = new Pipe();
        CollisionDetector collisionDetector = new CollisionDetector();

        // Test case 1: No collision - bird is above the gap
        bird = new Bird(); // Reset bird to default position
        bird.move(); // Move bird down
        assertFalse(collisionDetector.detectCollision(bird, pipe), 
                   "Bird should not collide when above the gap");

        // Test case 2: Collision with ceiling
        bird = new Bird(); // Reset bird to default position
        bird.flap(); // Make bird jump up
        assertTrue(collisionDetector.detectCollision(bird, pipe), 
                  "Bird should collide with ceiling when at top");

        // Test case 3: Collision with ground
        bird = new Bird(); // Reset bird to default position
        // Simulate bird falling to ground level
        for (int i = 0; i < 100; i++) {
            bird.move();
        }
        assertTrue(collisionDetector.detectCollision(bird, pipe), 
                  "Bird should collide with ground when at bottom");
    }

    /**
     * Tests that the score board correctly updates when bird passes a pipe.
     */
    @Test
    public void testScoreUpdate() {
        // Create game components
        Bird bird = new Bird();
        Pipe pipe = new Pipe();
        ScoreBoard scoreBoard = new ScoreBoard();

        // Initial score should be 0
        assertEquals(0, scoreBoard.getScore(), "Initial score should be 0");

        // Update score
        scoreBoard.updateScore();

        // Score should now be 1
        assertEquals(1, scoreBoard.getScore(), "Score should be 1 after one update");

        // Reset score
        scoreBoard.resetScore();

        // Score should be back to 0
        assertEquals(0, scoreBoard.getScore(), "Score should be 0 after reset");
    }
}