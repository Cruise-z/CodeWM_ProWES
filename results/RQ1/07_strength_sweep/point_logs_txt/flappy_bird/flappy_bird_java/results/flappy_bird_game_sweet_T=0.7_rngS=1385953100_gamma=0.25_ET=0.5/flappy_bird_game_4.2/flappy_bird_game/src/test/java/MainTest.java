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
     * This verifies basic runtime wiring.
     */
    @Test
    public void testGameInitializationAndStart() {
        // Create a new game instance
        Game game = new Game();
        
        // Verify that all components are properly instantiated
        assertNotNull(game);
        assertNotNull(game.getClass().getDeclaredField("bird"));
        assertNotNull(game.getClass().getDeclaredField("pipe"));
        assertNotNull(game.getClass().getDeclaredField("collisionDetector"));
        assertNotNull(game.getClass().getDeclaredField("scoreBoard"));
    }

    /**
     * Tests basic collision detection functionality.
     * This verifies one small core rule.
     */
    @Test
    public void testCollisionDetectionBasic() {
        // Create instances of game components
        Bird bird = new Bird();
        Pipe pipe = new Pipe();
        CollisionDetector detector = new CollisionDetector();
        
        // Test collision when bird is above top pipe
        bird = new Bird();
        bird.flap(); // Make bird go up
        bird.move(); // Move bird up
        pipe = new Pipe();
        pipe.generate(); // Generate a pipe
        
        // Bird should not collide initially
        assertFalse(detector.detectCollision(bird, pipe));
        
        // Move bird down to create potential collision
        bird = new Bird();
        bird.flap(); // Make bird go up
        bird.move(); // Move bird up
        bird.move(); // Move bird up again
        bird.move(); // Move bird up again
        pipe = new Pipe();
        pipe.generate();
        
        // Bird should collide with top pipe
        assertTrue(detector.detectCollision(bird, pipe));
    }

    /**
     * Tests that the score board correctly updates.
     */
    @Test
    public void testScoreBoardUpdate() {
        ScoreBoard scoreBoard = new ScoreBoard();
        assertEquals(0, scoreBoard.getScore());
        
        scoreBoard.updateScore();
        assertEquals(1, scoreBoard.getScore());
        
        scoreBoard.resetScore();
        assertEquals(0, scoreBoard.getScore());
    }
}