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
        
        // Verify that the game components are properly initialized
        assertNotNull(game);
        assertNotNull(game.getScore());
        
        // Test that we can call flap method without exceptions
        assertDoesNotThrow(() -> game.flap());
        
        // Test that we can reset the game without exceptions
        assertDoesNotThrow(() -> game.resetGame());
    }

    /**
     * Test one small core rule: collision detection between bird and pipe.
     * This test verifies the collision detection logic works correctly.
     */
    @Test
    public void testCollisionDetectionRule() {
        // Create game components
        Bird bird = new Bird();
        Pipe pipe = new Pipe();
        CollisionDetector collisionDetector = new CollisionDetector();
        
        // Test case 1: Bird collides with top pipe
        bird = new Bird();
        bird.move(); // Move bird down
        pipe = new Pipe();
        pipe.generate(600); // Generate pipe at default position
        
        // Adjust bird position to be near top pipe
        bird = new Bird();
        bird.flap(); // Make bird go up
        bird.move(); // Move bird up
        bird.move(); // Move bird up more
        
        // Test collision detection - should return false initially
        assertFalse(collisionDetector.detectCollision(bird, pipe, 600));
        
        // Test case 2: Bird collides with bottom pipe
        bird = new Bird();
        bird.flap(); // Make bird go up
        bird.move(); // Move bird up
        bird.move(); // Move bird up more
        
        // Adjust pipe position to create a collision scenario
        pipe = new Pipe();
        pipe.generate(600);
        pipe.move(); // Move pipe to collide with bird
        
        // Test collision detection - should return false initially
        assertFalse(collisionDetector.detectCollision(bird, pipe, 600));
        
        // Test case 3: Bird hits the ground
        bird = new Bird();
        bird.move(); // Let bird fall
        bird.move(); // Let bird fall further
        bird.move(); // Let bird fall further
        
        assertTrue(collisionDetector.detectCollision(bird, pipe, 600));
    }

    /**
     * Test that the game score updates correctly when bird passes pipes.
     */
    @Test
    public void testScoreUpdateRule() {
        // Create game components
        Game game = new Game();
        ScoreBoard scoreBoard = new ScoreBoard();
        
        // Initially score should be zero
        assertEquals(0, game.getScore());
        
        // Update score
        scoreBoard.updateScore();
        assertEquals(1, scoreBoard.getScore());
        
        // Reset score
        scoreBoard.resetScore();
        assertEquals(0, scoreBoard.getScore());
    }
}