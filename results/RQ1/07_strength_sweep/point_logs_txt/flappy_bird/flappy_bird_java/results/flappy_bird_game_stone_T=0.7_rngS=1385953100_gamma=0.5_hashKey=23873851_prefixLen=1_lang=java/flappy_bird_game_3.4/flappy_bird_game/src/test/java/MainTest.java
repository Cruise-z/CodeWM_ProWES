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
     * Test that the main method can be invoked without throwing exceptions.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testMainMethodRunsWithoutException() {
        // This test ensures the main method can run without throwing exceptions
        // It's a basic smoke test for the runtime setup
        assertDoesNotThrow(() -> {
            Main.main(new String[]{});
        });
    }

    /**
     * Test the basic functionality of the Bird class.
     * Verifies that the bird moves correctly under gravity.
     */
    @Test
    public void testBirdMovement() {
        Bird bird = new Bird();
        
        // Initial position
        assertEquals(100, bird.getXPosition());
        assertEquals(250, bird.getYPosition());
        
        // Move the bird
        bird.move();
        
        // After one move, bird should have fallen due to gravity
        assertTrue(bird.getYPosition() > 250);
        
        // Make the bird flap
        int initialY = bird.getYPosition();
        bird.flap();
        
        // After flapping, bird should go up
        assertTrue(bird.getYPosition() < initialY);
    }

    /**
     * Test the basic functionality of the Pipe class.
     * Verifies that pipes can be generated and moved.
     */
    @Test
    public void testPipeGenerationAndMovement() {
        int screenHeight = 600;
        Pipe pipe = Pipe.generate(screenHeight);
        
        // Verify pipe properties
        assertNotNull(pipe);
        assertTrue(pipe.getXPosition() >= 0);
        assertTrue(pipe.getTopPipeHeight() > 0);
        assertTrue(pipe.getGap() > 0);
        assertTrue(pipe.getWidth() > 0);
        
        int initialX = pipe.getXPosition();
        pipe.move();
        
        // Pipe should have moved left
        assertTrue(pipe.getXPosition() < initialX);
    }

    /**
     * Test the basic collision detection logic.
     * Verifies that collision detection works for ground collision.
     */
    @Test
    public void testGroundCollisionDetection() {
        Bird bird = new Bird();
        CollisionDetector detector = new CollisionDetector();
        
        // Bird should not collide with ground initially
        assertFalse(detector.detectGroundCollision(bird));
        
        // Move bird down to ground level
        bird.setYPosition(570); // Close to ground level of 600
        
        // Bird should now collide with ground
        assertTrue(detector.detectGroundCollision(bird));
    }

    /**
     * Test the basic scoring functionality.
     * Verifies that score updates correctly.
     */
    @Test
    public void testScoreUpdate() {
        ScoreBoard scoreBoard = new ScoreBoard();
        
        // Initial score should be 0
        assertEquals(0, scoreBoard.getScore());
        
        // Update score
        scoreBoard.updateScore();
        
        // Score should be 1
        assertEquals(1, scoreBoard.getScore());
        
        // Reset score
        scoreBoard.resetScore();
        
        // Score should be back to 0
        assertEquals(0, scoreBoard.getScore());
    }

    /**
     * Test the basic game orchestration.
     * Verifies that Game can be instantiated and started without errors.
     */
    @Test
    public void testGameInstantiationAndStart() {
        Game game = new Game();
        
        // Game should be instantiable
        assertNotNull(game);
        
        // Verify game components are initialized
        assertNotNull(game.getBird());
        assertNotNull(game.getPipes());
        assertNotNull(game.getScore());
    }
}