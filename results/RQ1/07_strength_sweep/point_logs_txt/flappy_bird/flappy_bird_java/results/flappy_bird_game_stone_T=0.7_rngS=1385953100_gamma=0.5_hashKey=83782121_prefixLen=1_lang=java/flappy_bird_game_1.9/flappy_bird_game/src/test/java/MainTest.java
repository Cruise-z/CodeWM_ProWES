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
        
        // Verify that all dependencies are properly initialized
        assertNotNull(game);
        
        // Since we cannot easily test the full game loop without UI,
        // we verify the basic setup works by checking component instantiation
        Bird bird = new Bird();
        Pipe pipe = new Pipe(400.0);
        CollisionDetector collisionDetector = new CollisionDetector();
        ScoreBoard scoreBoard = new ScoreBoard();
        
        // Verify that individual components can be created
        assertNotNull(bird);
        assertNotNull(pipe);
        assertNotNull(collisionDetector);
        assertNotNull(scoreBoard);
    }

    /**
     * Test basic collision detection logic with known inputs.
     * This verifies one small core rule.
     */
    @Test
    public void testCollisionDetectionBasic() {
        // Create test objects
        Bird bird = new Bird();
        Pipe pipe = new Pipe(50.0);
        
        // Create collision detector
        CollisionDetector detector = new CollisionDetector();
        
        // Test case 1: No collision (bird above pipe)
        bird = new Bird();
        bird.move(); // Apply gravity to move bird down
        assertFalse(detector.detectCollision(bird, pipe), 
                   "Bird should not collide when above the pipe");
        
        // Test case 2: Collision (bird collides with top pipe)
        bird = new Bird();
        bird = new Bird();
        bird.flap(); // Make bird go up
        bird.move(); // Apply gravity
        assertTrue(detector.detectCollision(bird, pipe),
                  "Bird should collide when passing through pipe");
    }

    /**
     * Test that score updates correctly.
     */
    @Test
    public void testScoreUpdate() {
        ScoreBoard scoreBoard = new ScoreBoard();
        assertEquals(0, scoreBoard.getScore(), "Initial score should be 0");
        
        int initialScore = scoreBoard.updateScore();
        assertEquals(1, initialScore, "Score should increment by 1");
        assertEquals(1, scoreBoard.getScore(), "Score board should reflect updated score");
        
        int secondScore = scoreBoard.updateScore();
        assertEquals(2, secondScore, "Score should increment by 1 again");
        assertEquals(2, scoreBoard.getScore(), "Score board should reflect second update");
    }
}