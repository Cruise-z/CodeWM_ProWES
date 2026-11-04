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
        // Create a new game instance
        Game game = new Game();
        
        // Verify that all components are properly initialized
        assertNotNull(game);
        assertNotNull(game.bird);
        assertNotNull(game.pipe);
        assertNotNull(game.collisionDetector);
        assertNotNull(game.scoreBoard);
        
        // Test that we can call flap without issues
        assertDoesNotThrow(() -> game.flap());
        
        // Test that we can get the initial score
        int initialScore = game.getScore();
        assertEquals(0, initialScore);
    }

    /**
     * Test the core collision detection rule with a simple scenario.
     * This verifies one small core rule functionality.
     */
    @Test
    public void testSimpleCollisionDetection() {
        // Create game components
        Bird bird = new Bird();
        Pipe pipe = new Pipe();
        CollisionDetector collisionDetector = new CollisionDetector();
        
        // Set up a simple scenario where bird is NOT colliding with pipe
        bird.setXPosition(100);
        bird.setYPosition(200);
        pipe.setXPosition(150);
        pipe.setTopPipeHeight(150);
        pipe.setBottomPipeHeight(150);
        pipe.setGapSize(100);
        
        // Verify no collision occurs in this scenario
        boolean collision = collisionDetector.detectCollision(bird, pipe);
        assertFalse(collision, "Bird should not collide with pipe in this scenario");
        
        // Now set up a scenario where bird IS colliding with top pipe
        bird.setXPosition(130);
        bird.setYPosition(100);
        pipe.setXPosition(130);
        pipe.setTopPipeHeight(150);
        pipe.setBottomPipeHeight(150);
        pipe.setGapSize(100);
        
        // Verify collision occurs
        collision = collisionDetector.detectCollision(bird, pipe);
        assertTrue(collision, "Bird should collide with top pipe in this scenario");
        
        // Test ground collision
        bird.setYPosition(400); // Bird hits ground
        boolean groundCollision = collisionDetector.detectGroundOrCeilingCollision(bird);
        assertTrue(groundCollision, "Bird should collide with ground");
        
        // Test ceiling collision
        bird.setYPosition(-10); // Bird hits ceiling
        groundCollision = collisionDetector.detectGroundOrCeilingCollision(bird);
        assertTrue(groundCollision, "Bird should collide with ceiling");
    }

    /**
     * Test the score update functionality.
     */
    @Test
    public void testScoreUpdate() {
        ScoreBoard scoreBoard = new ScoreBoard();
        
        // Verify initial score
        assertEquals(0, scoreBoard.getScore());
        
        // Update score
        scoreBoard.updateScore();
        assertEquals(1, scoreBoard.getScore());
        
        // Update score again
        scoreBoard.updateScore();
        assertEquals(2, scoreBoard.getScore());
        
        // Reset score
        scoreBoard.resetScore();
        assertEquals(0, scoreBoard.getScore());
    }
}