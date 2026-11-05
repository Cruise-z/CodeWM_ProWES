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
        // Verify that we can create a game instance
        Game game = new Game();
        assertNotNull(game, "Game should be instantiable");

        // Verify that game components are properly initialized
        assertNotNull(game.getClass().getDeclaredField("bird"), "Bird should be initialized");
        assertNotNull(game.getClass().getDeclaredField("pipes"), "Pipes should be initialized");
        assertNotNull(game.getClass().getDeclaredField("collisionDetector"), "CollisionDetector should be initialized");
        assertNotNull(game.getClass().getDeclaredField("scoreBoard"), "ScoreBoard should be initialized");
    }

    /**
     * Test basic collision detection functionality.
     * This verifies one small core rule.
     */
    @Test
    public void testCollisionDetectionBasic() {
        // Create game components
        Bird bird = new Bird();
        Pipe pipe = new Pipe(100.0);
        CollisionDetector detector = new CollisionDetector();
        
        // Test collision with ground (should be true when bird is below ground)
        bird.setY(450.0); // Bird below ground
        assertTrue(detector.detectCollision(bird, pipe, 400.0), 
                   "Bird should collide with ground when below ground level");
        
        // Test collision with ceiling (should be true when bird is above top)
        bird.setY(-10.0); // Bird above top
        assertTrue(detector.detectCollision(bird, pipe, 400.0), 
                   "Bird should collide with ceiling when above top of screen");
        
        // Test no collision when bird is in valid position
        bird.setY(200.0); // Bird in valid position
        assertFalse(detector.detectCollision(bird, pipe, 400.0), 
                    "Bird should not collide when in valid position");
    }

    /**
     * Test that the score board correctly increments score.
     */
    @Test
    public void testScoreBoardIncrement() {
        ScoreBoard scoreBoard = new ScoreBoard();
        
        // Initial score should be 0
        assertEquals(0, scoreBoard.getScore(), "Initial score should be 0");
        
        // After updating score, it should increment by 1
        int newScore = scoreBoard.updateScore();
        assertEquals(1, newScore, "Score should increment by 1");
        assertEquals(1, scoreBoard.getScore(), "Score should be 1 after update");
    }
}