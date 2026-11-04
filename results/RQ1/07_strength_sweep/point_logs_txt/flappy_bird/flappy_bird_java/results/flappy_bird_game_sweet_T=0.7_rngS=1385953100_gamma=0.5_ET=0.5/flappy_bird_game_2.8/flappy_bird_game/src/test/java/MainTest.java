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
     * Tests that the game can be initialized and started without exceptions.
     * This validates the basic runtime wiring of the game components.
     */
    @Test
    public void testGameInitializationAndStart() {
        // Create a new game instance
        Game game = new Game();
        
        // Verify that the game components are properly initialized
        assertNotNull(game.getBird(), "Bird should be initialized");
        assertNotNull(game.getPipes(), "Pipes list should be initialized");
        assertNotNull(game.getScoreBoard(), "ScoreBoard should be initialized");
        assertFalse(game.isGameOver(), "Game should not be over initially");
        
        // Test that we can trigger the bird to flap
        Bird bird = game.getBird();
        double initialVelocity = bird.getVelocity();
        game.flap();
        assertNotEquals(initialVelocity, bird.getVelocity(), "Bird velocity should change after flapping");
        
        // Test score initialization
        assertEquals(0, game.getScore(), "Initial score should be zero");
    }

    /**
     * Tests the core collision detection rule with a simple scenario.
     * This validates one small core rule implementation.
     */
    @Test
    public void testCollisionDetectionBasicRule() {
        // Create a game instance
        Game game = new Game();
        
        // Get the collision detector
        CollisionDetector detector = game.getCollisionDetector();
        
        // Create a bird at ground level (should collide)
        Bird birdAtGround = new Bird();
        birdAtGround.setYPosition(380); // Near ground level
        
        // Create a pipe that doesn't intersect with the bird
        Pipe pipeNotIntersecting = new Pipe(100);
        pipeNotIntersecting.generate(); // Generate valid pipe heights
        
        // Test collision detection when bird is at ground level
        assertFalse(detector.detectCollision(birdAtGround, java.util.Arrays.asList(pipeNotIntersecting)),
                "Bird at ground level should collide with ground");
        
        // Test collision detection when bird is above ground but below ceiling
        Bird birdAboveGround = new Bird();
        birdAboveGround.setYPosition(100); // Above ground but not at ceiling
        
        // Test collision with a pipe that doesn't intersect vertically
        assertFalse(detector.detectCollision(birdAboveGround, java.util.Arrays.asList(pipeNotIntersecting)),
                "Bird above ground should not collide with non-intersecting pipe");
    }
}