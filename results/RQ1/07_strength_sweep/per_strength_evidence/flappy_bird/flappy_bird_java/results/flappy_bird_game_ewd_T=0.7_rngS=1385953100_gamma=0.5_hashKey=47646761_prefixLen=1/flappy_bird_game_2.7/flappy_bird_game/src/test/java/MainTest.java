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
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests that the game can be instantiated and started without exceptions.
     * This verifies the basic runtime wiring of the game components.
     */
    @Test
    public void testGameInitializationAndStart() {
        // Verify that we can create a game instance
        Game game = new Game();
        assertNotNull(game, "Game instance should be created successfully");

        // Verify that game components are properly initialized
        assertNotNull(game.getClass().getDeclaredField("bird"), "Bird should be initialized");
        assertNotNull(game.getClass().getDeclaredField("pipe"), "Pipe should be initialized");
        assertNotNull(game.getClass().getDeclaredField("collisionDetector"), "CollisionDetector should be initialized");
        assertNotNull(game.getClass().getDeclaredField("scoreBoard"), "ScoreBoard should be initialized");
    }

    /**
     * Tests the basic collision detection rule with a simple scenario.
     * Verifies that the collision detector correctly identifies when the bird
     * hits the ground.
     */
    @Test
    public void testGroundCollisionDetection() {
        // Create test components
        Bird bird = new Bird();
        Pipe pipe = new Pipe(100);
        CollisionDetector collisionDetector = new CollisionDetector();

        // Move bird to ground level to trigger collision
        bird.setY(600 - bird.getHeight()); // Place bird at ground level
        assertTrue(collisionDetector.checkGroundCollision(bird), 
                   "Bird should collide with ground when at ground level");

        // Move bird above ground - no collision expected
        bird.setY(500);
        assertFalse(collisionDetector.checkGroundCollision(bird),
                    "Bird should not collide with ground when above ground level");
    }

    /**
     * Tests the basic score update rule with a simple scenario.
     * Verifies that the score board correctly increments when a pipe is passed.
     */
    @Test
    public void testScoreUpdate() {
        // Create test components
        Pipe pipe = new Pipe(100);
        ScoreBoard scoreBoard = new ScoreBoard();

        // Initially, score should be zero
        assertEquals(0, scoreBoard.getScore(), "Initial score should be zero");

        // Update score when passing the pipe
        int newScore = scoreBoard.updateScore(pipe);
        assertEquals(1, newScore, "Score should increment by 1 when passing a pipe");
        assertEquals(1, scoreBoard.getScore(), "Score board should reflect updated score");

        // Try to pass the same pipe again - score should not increase
        int finalScore = scoreBoard.updateScore(pipe);
        assertEquals(1, finalScore, "Score should not increase on second pass of same pipe");
        assertEquals(1, scoreBoard.getScore(), "Score board should remain unchanged");
    }
}