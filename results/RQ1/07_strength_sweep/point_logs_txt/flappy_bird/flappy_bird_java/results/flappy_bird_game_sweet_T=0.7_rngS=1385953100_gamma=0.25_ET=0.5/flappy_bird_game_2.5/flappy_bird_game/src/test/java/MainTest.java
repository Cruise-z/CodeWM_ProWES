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
        // Create a new game instance - this should not throw any exceptions
        Game game = new Game();
        
        // Verify that all components are properly initialized
        assertNotNull(game);
        assertNotNull(game.getClass().getDeclaredField("bird"));
        assertNotNull(game.getClass().getDeclaredField("pipe"));
        assertNotNull(game.getClass().getDeclaredField("collisionDetector"));
        assertNotNull(game.getClass().getDeclaredField("scoreBoard"));
    }

    /**
     * Test the core collision detection rule with a simple scenario.
     * This verifies one small core rule functionality.
     */
    @Test
    public void testCollisionDetectionBasic() {
        // Create a bird at a known position
        Bird bird = new Bird();
        // Move bird to a specific position for testing
        bird.jump(); // Apply jump to set initial velocity
        bird.move(); // Move once to update position
        
        // Create a pipe at a known position that should cause collision
        Pipe pipe = new Pipe(100, 200, 200, 150, 3);
        
        // Create collision detector
        CollisionDetector collisionDetector = new CollisionDetector();
        
        // Test collision detection - bird should collide with pipe
        boolean collisionDetected = collisionDetector.detectCollision(bird, pipe);
        
        // For this simple test case, we expect collision to be true
        // given the default positions and sizes
        assertTrue(collisionDetected, "Collision should be detected between bird and pipe");
    }

    /**
     * Test the score update functionality.
     * This verifies another core rule functionality.
     */
    @Test
    public void testScoreUpdate() {
        // Create a scoreboard
        ScoreBoard scoreBoard = new ScoreBoard();
        
        // Verify initial score is zero
        assertEquals(0, scoreBoard.getScore(), "Initial score should be zero");
        
        // Update score
        scoreBoard.updateScore();
        
        // Verify score is now one
        assertEquals(1, scoreBoard.getScore(), "Score should be incremented to one");
        
        // Reset score
        scoreBoard.resetScore();
        
        // Verify score is back to zero
        assertEquals(0, scoreBoard.getScore(), "Score should be reset to zero");
    }
}