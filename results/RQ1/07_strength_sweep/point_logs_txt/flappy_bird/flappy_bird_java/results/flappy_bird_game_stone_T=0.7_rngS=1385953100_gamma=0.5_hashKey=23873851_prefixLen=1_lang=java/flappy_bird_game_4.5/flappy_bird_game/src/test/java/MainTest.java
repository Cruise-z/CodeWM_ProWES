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
     * Test that the main class can be instantiated and run without errors.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testMainRuntimeWiring() {
        // Verify that Main class exists and can be instantiated
        assertDoesNotThrow(() -> {
            Main main = new Main();
            assertNotNull(main);
        });
    }

    /**
     * Test the basic functionality of the Bird class.
     * This verifies one small core rule: bird movement with gravity.
     */
    @Test
    public void testBirdMovement() {
        // Create a bird at default position
        Bird bird = new Bird();
        
        // Verify initial position
        assertEquals(100, bird.getX());
        assertEquals(250, bird.getY());
        assertEquals(0.0, bird.getVelocity());
        
        // Move the bird
        bird.move();
        
        // Verify bird position changed due to gravity
        assertTrue(bird.getY() > 250);
        assertTrue(bird.getVelocity() > 0);
        
        // Make the bird flap
        double initialVelocity = bird.getVelocity();
        bird.flap();
        
        // Verify bird velocity changed after flapping
        assertEquals(-8.0, bird.getVelocity());
        assertNotEquals(initialVelocity, bird.getVelocity());
    }

    /**
     * Test the basic functionality of the Pipe class.
     * This verifies one small core rule: pipe generation with random heights.
     */
    @Test
    public void testPipeGeneration() {
        // Create a pipe
        Pipe pipe = new Pipe();
        
        // Verify initial values
        assertEquals(400, pipe.getX());
        assertEquals(0, pipe.getTopY());
        assertEquals(300, pipe.getTopHeight());
        assertEquals(60, pipe.getWidth());
        assertEquals(150, pipe.getGap());
        assertEquals(3, pipe.getSpeed());
        
        // Generate a new pipe
        pipe.generate(400, 600);
        
        // Verify pipe was moved to the right edge
        assertEquals(400, pipe.getX());
        
        // Verify top height is within valid range
        assertTrue(pipe.getTopHeight() >= 50);
        assertTrue(pipe.getTopHeight() <= 350); // 600 - 150 - 50 = 400, but we want less than that for safety
    }

    /**
     * Test the basic functionality of the CollisionDetector.
     * This verifies one small core rule: collision detection with ground.
     */
    @Test
    public void testCollisionDetectionWithGround() {
        // Create a bird that is at the ground level
        Bird bird = new Bird(100, 570); // Bird near bottom of screen (600 height)
        Pipe pipe = new Pipe();
        
        // Create collision detector
        CollisionDetector collisionDetector = new CollisionDetector();
        
        // Verify collision with ground
        assertTrue(collisionDetector.detectCollision(bird, pipe, 400, 600));
        
        // Create a bird that is above ground
        bird = new Bird(100, 100);
        
        // Verify no collision with ground
        assertFalse(collisionDetector.detectCollision(bird, pipe, 400, 600));
    }

    /**
     * Test the basic functionality of the ScoreBoard.
     * This verifies one small core rule: score updates when bird passes pipe.
     */
    @Test
    public void testScoreUpdate() {
        // Create a bird and pipe
        Bird bird = new Bird(450, 250); // Bird past the pipe
        Pipe pipe = new Pipe(400, 200, 200, 60, 150, 3); // Pipe at x=400
        
        // Create score board
        ScoreBoard scoreBoard = new ScoreBoard();
        
        // Verify initial score
        assertEquals(0, scoreBoard.getScore());
        
        // Update score
        boolean scoreUpdated = scoreBoard.updateScore(bird, pipe, 400, 600);
        
        // Verify score was updated
        assertTrue(scoreUpdated);
        assertEquals(1, scoreBoard.getScore());
        
        // Reset score
        scoreBoard.resetScore();
        assertEquals(0, scoreBoard.getScore());
    }
}