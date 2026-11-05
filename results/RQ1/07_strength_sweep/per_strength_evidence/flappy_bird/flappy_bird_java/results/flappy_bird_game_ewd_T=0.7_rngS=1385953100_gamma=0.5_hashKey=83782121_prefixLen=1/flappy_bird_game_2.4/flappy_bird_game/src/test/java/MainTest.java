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
     * This verifies the basic runtime wiring of the system.
     */
    @Test
    public void testGameInitializationAndStart() {
        // Create a game instance - this should not throw any exceptions
        Game game = new Game();
        
        // Verify that all components are properly initialized
        assertNotNull(game.getBird(), "Bird should be initialized");
        assertNotNull(game.getPipes(), "Pipes list should be initialized");
        assertNotNull(game.getCollisionDetector(), "CollisionDetector should be initialized");
        assertNotNull(game.getScoreBoard(), "ScoreBoard should be initialized");
        
        // Test that we can call flap on the bird
        assertDoesNotThrow(() -> game.flap(), "Flap operation should not throw exception");
        
        // Test that we can access game state
        assertEquals(0, game.getScore(), "Initial score should be zero");
        assertFalse(game.isRunning(), "Game should not be running initially");
    }

    /**
     * Test a small core rule: collision detection with ground.
     * This verifies the collision detection functionality works correctly.
     */
    @Test
    public void testGroundCollisionDetection() {
        // Create a game instance
        Game game = new Game();
        
        // Get the collision detector
        CollisionDetector detector = game.getCollisionDetector();
        
        // Get the bird and set it to a position that would cause ground collision
        Bird bird = game.getBird();
        bird.setY(380); // Just above the ground (400 - 20 ground height)
        
        // Create a list of pipes (empty for this test)
        java.util.List<Pipe> pipes = game.getPipes();
        
        // Verify that collision is detected when bird hits the ground
        assertTrue(detector.detectCollision(bird, pipes), "Should detect collision with ground");
    }

    /**
     * Test that the score board works correctly.
     */
    @Test
    public void testScoreBoardFunctionality() {
        // Create a score board
        ScoreBoard scoreBoard = new ScoreBoard();
        
        // Verify initial score
        assertEquals(0, scoreBoard.getScore(), "Initial score should be zero");
        
        // Update score
        scoreBoard.updateScore();
        
        // Verify score increased
        assertEquals(1, scoreBoard.getScore(), "Score should increase by 1");
        
        // Reset score
        scoreBoard.resetScore();
        
        // Verify score reset
        assertEquals(0, scoreBoard.getScore(), "Score should be reset to zero");
    }
}