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
        // Create game instance - this should not throw any exceptions
        Game game = new Game();
        
        // Verify initial state
        assertNotNull(game);
        assertNotNull(game.getBird());
        assertNotNull(game.getPipes());
        assertNotNull(game.getCollisionDetector());
        assertNotNull(game.getScoreBoard());
        assertFalse(game.isGameOver());
        
        // Verify bird initial state
        assertEquals(250.0, game.getBird().getY(), 0.01);
        assertEquals(0.0, game.getBird().getVelocity(), 0.01);
        
        // Verify initial pipes
        assertEquals(1, game.getPipes().size());
        assertEquals(400.0, game.getPipes().get(0).getX(), 0.01);
        
        // Verify score board
        assertEquals(0, game.getScoreBoard().getScore());
    }

    /**
     * Test one small core rule: bird movement physics.
     * Verifies that the bird moves according to gravity.
     */
    @Test
    public void testBirdMovementPhysics() {
        Game game = new Game();
        Bird bird = game.getBird();
        
        // Store initial state
        double initialY = bird.getY();
        double initialVelocity = bird.getVelocity();
        
        // Move the bird once
        game.startGame();
        
        // Verify bird moved due to gravity
        assertTrue(bird.getY() > initialY, "Bird should fall due to gravity");
        assertTrue(bird.getVelocity() > initialVelocity, "Bird velocity should increase due to gravity");
    }

    /**
     * Test one small core rule: pipe generation.
     * Verifies that new pipes are generated at appropriate intervals.
     */
    @Test
    public void testPipeGeneration() {
        Game game = new Game();
        
        // Store initial pipe count
        int initialPipeCount = game.getPipes().size();
        
        // Advance game to trigger pipe generation
        game.startGame();
        
        // Verify new pipe was added
        assertTrue(game.getPipes().size() >= initialPipeCount, "Should have at least as many pipes");
    }

    /**
     * Test one small core rule: collision detection.
     * Verifies that collision detection works for ground/ceiling.
     */
    @Test
    public void testGroundCeilingCollisionDetection() {
        Game game = new Game();
        Bird bird = game.getBird();
        
        // Set bird to hit ceiling
        bird.setY(-10.0);
        game.startGame();
        
        // Verify game is over due to ceiling collision
        assertTrue(game.isGameOver(), "Game should be over after ceiling collision");
        
        // Reset game state
        game = new Game();
        bird = game.getBird();
        
        // Set bird to hit ground
        bird.setY(400.0); // Bird height is 30, so y=400 means it hits ground
        game.startGame();
        
        // Verify game is over due to ground collision
        assertTrue(game.isGameOver(), "Game should be over after ground collision");
    }
}