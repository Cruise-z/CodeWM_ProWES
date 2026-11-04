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
     * Test that the game can be instantiated and started without exceptions.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testGameInitializationAndStart() {
        // Create a new game instance - this should not throw any exceptions
        Game game = new Game();
        
        // Verify that all components are properly initialized
        assertNotNull(game);
        
        // Test that the bird component exists and is properly initialized
        Bird bird = new Bird();
        assertNotNull(bird);
        assertEquals(100, bird.getXPosition());
        assertEquals(250, bird.getYPosition());
        assertEquals(0, bird.getVelocity());
        
        // Test that the pipe component exists and is properly initialized
        Pipe pipe = new Pipe();
        assertNotNull(pipe);
        assertEquals(400, pipe.getXPosition());
        assertEquals(150, pipe.getGapSize());
        assertEquals(3, pipe.getPipeSpeed());
        assertEquals(200, pipe.getTopPipeHeight());
        assertEquals(200, pipe.getBottomPipeHeight());
        
        // Test that the collision detector component exists
        CollisionDetector collisionDetector = new CollisionDetector();
        assertNotNull(collisionDetector);
        
        // Test that the scoreboard component exists and is properly initialized
        ScoreBoard scoreBoard = new ScoreBoard();
        assertNotNull(scoreBoard);
        assertEquals(0, scoreBoard.getScore());
    }

    /**
     * Test one small core rule: collision detection between bird and pipe.
     * This verifies that the core rule logic works correctly.
     */
    @Test
    public void testCollisionDetectionRule() {
        // Create game components
        Bird bird = new Bird();
        Pipe pipe = new Pipe();
        CollisionDetector collisionDetector = new CollisionDetector();
        
        // Test case 1: No collision (bird above pipe)
        bird = new Bird();
        bird.move(); // Move bird down
        pipe = new Pipe(100, 150, 3, 200, 200); // Position pipe at x=100
        assertFalse(collisionDetector.detectCollision(bird, pipe));
        
        // Test case 2: Collision (bird hits top pipe)
        bird = new Bird();
        bird.move(); // Move bird down
        bird.move();
        bird.move();
        pipe = new Pipe(100, 150, 3, 100, 300); // Position pipe to cause collision
        assertTrue(collisionDetector.detectCollision(bird, pipe));
        
        // Test case 3: Collision (bird hits bottom pipe)
        bird = new Bird();
        bird.move();
        bird.move();
        bird.move();
        bird.move();
        bird.move();
        bird.move();
        pipe = new Pipe(100, 150, 3, 300, 100); // Position pipe to cause collision
        assertTrue(collisionDetector.detectCollision(bird, pipe));
    }

    /**
     * Test that the main entry point can be called without exceptions.
     * This verifies basic runtime wiring at the entry point level.
     */
    @Test
    public void testMainEntryPoint() {
        // This test just verifies that Main.main() can be called without throwing exceptions
        // Note: This test doesn't actually run the game loop due to the nature of the implementation
        assertDoesNotThrow(() -> {
            Main.main(new String[]{});
        });
    }
}