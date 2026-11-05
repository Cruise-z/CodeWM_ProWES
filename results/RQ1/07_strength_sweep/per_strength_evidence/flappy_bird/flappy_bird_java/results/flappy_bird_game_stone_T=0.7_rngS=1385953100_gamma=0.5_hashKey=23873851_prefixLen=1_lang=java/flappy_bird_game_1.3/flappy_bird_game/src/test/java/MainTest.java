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
        // Verify that Game can be instantiated
        Game game = new Game();
        assertNotNull(game, "Game should be instantiable");

        // Verify that Bird is properly initialized
        Bird bird = game.getClass().getDeclaredField("bird").get(game);
        assertNotNull(bird, "Bird should be initialized in Game");

        // Verify that Pipe is properly initialized
        Pipe pipe = game.getClass().getDeclaredField("pipe").get(game);
        assertNotNull(pipe, "Pipe should be initialized in Game");

        // Verify that CollisionDetector is properly initialized
        CollisionDetector collisionDetector = game.getClass().getDeclaredField("collisionDetector").get(game);
        assertNotNull(collisionDetector, "CollisionDetector should be initialized in Game");

        // Verify that ScoreBoard is properly initialized
        ScoreBoard scoreBoard = game.getClass().getDeclaredField("scoreBoard").get(game);
        assertNotNull(scoreBoard, "ScoreBoard should be initialized in Game");
    }

    /**
     * Test one small core rule: collision detection between bird and pipe.
     * This tests the pure rule logic in CollisionDetector.
     */
    @Test
    public void testCollisionDetection() throws Exception {
        // Create instances of game components
        Bird bird = new Bird();
        Pipe pipe = new Pipe();
        CollisionDetector collisionDetector = new CollisionDetector();

        // Test case 1: No collision (bird above pipe)
        bird = new Bird();
        pipe = new Pipe();
        // Set bird position to be above the top pipe
        bird.getClass().getDeclaredMethod("move").invoke(bird); // Move bird down once to set initial position
        // Adjust pipe to be below bird
        pipe.getClass().getDeclaredMethod("generate").invoke(pipe);
        // Make sure pipe is positioned below bird
        pipe.getClass().getDeclaredField("topPipeHeight").set(pipe, 200);
        pipe.getClass().getDeclaredField("bottomPipeHeight").set(pipe, 300);
        pipe.getClass().getDeclaredField("xPosition").set(pipe, 100);
        
        // Check collision - should be false
        boolean collision = collisionDetector.detectCollision(bird, pipe);
        assertFalse(collision, "No collision expected when bird is above pipe");

        // Test case 2: Collision with top pipe
        bird = new Bird();
        pipe = new Pipe();
        // Position bird to collide with top pipe
        bird.getClass().getDeclaredField("xPosition").set(bird, 100);
        bird.getClass().getDeclaredField("yPosition").set(bird, 100);
        pipe.getClass().getDeclaredMethod("generate").invoke(pipe);
        pipe.getClass().getDeclaredField("topPipeHeight").set(pipe, 150);
        pipe.getClass().getDeclaredField("bottomPipeHeight").set(pipe, 350);
        pipe.getClass().getDeclaredField("xPosition").set(pipe, 100);
        
        // Check collision - should be true
        collision = collisionDetector.detectCollision(bird, pipe);
        assertTrue(collision, "Collision expected when bird hits top pipe");

        // Test case 3: Collision with bottom pipe
        bird = new Bird();
        pipe = new Pipe();
        // Position bird to collide with bottom pipe
        bird.getClass().getDeclaredField("xPosition").set(bird, 100);
        bird.getClass().getDeclaredField("yPosition").set(bird, 300);
        pipe.getClass().getDeclaredMethod("generate").invoke(pipe);
        pipe.getClass().getDeclaredField("topPipeHeight").set(pipe, 150);
        pipe.getClass().getDeclaredField("bottomPipeHeight").set(pipe, 350);
        pipe.getClass().getDeclaredField("xPosition").set(pipe, 100);
        
        // Check collision - should be true
        collision = collisionDetector.detectCollision(bird, pipe);
        assertTrue(collision, "Collision expected when bird hits bottom pipe");

        // Test case 4: Collision with ground
        bird = new Bird();
        pipe = new Pipe();
        // Position bird below ground level
        bird.getClass().getDeclaredField("yPosition").set(bird, 550);
        pipe.getClass().getDeclaredMethod("generate").invoke(pipe);
        
        // Check collision - should be true
        collision = collisionDetector.detectCollision(bird, pipe);
        assertTrue(collision, "Collision expected when bird hits ground");

        // Test case 5: Collision with ceiling
        bird = new Bird();
        pipe = new Pipe();
        // Position bird above ceiling
        bird.getClass().getDeclaredField("yPosition").set(bird, -50);
        pipe.getClass().getDeclaredMethod("generate").invoke(pipe);
        
        // Check collision - should be true
        collision = collisionDetector.detectCollision(bird, pipe);
        assertTrue(collision, "Collision expected when bird hits ceiling");
    }
}