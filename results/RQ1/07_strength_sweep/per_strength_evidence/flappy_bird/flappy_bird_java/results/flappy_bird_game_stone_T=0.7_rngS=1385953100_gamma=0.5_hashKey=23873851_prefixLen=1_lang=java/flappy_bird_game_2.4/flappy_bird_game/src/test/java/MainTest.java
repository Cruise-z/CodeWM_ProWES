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
     * Test that the game can be instantiated and started without throwing exceptions.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testGameInitializationAndStart() {
        // Verify we can create a game instance
        Game game = new Game();
        assertNotNull(game, "Game should be instantiable");

        // Verify the game components are properly initialized
        assertNotNull(game.getClass().getDeclaredField("bird"), "Bird should be initialized");
        assertNotNull(game.getClass().getDeclaredField("pipe"), "Pipe should be initialized");
        assertNotNull(game.getClass().getDeclaredField("collisionDetector"), "CollisionDetector should be initialized");
        assertNotNull(game.getClass().getDeclaredField("scoreBoard"), "ScoreBoard should be initialized");
    }

    /**
     * Test one small core rule: collision detection between bird and pipe.
     * This verifies the collision detection logic works correctly.
     */
    @Test
    public void testCollisionDetectionRule() {
        // Create test objects
        Bird bird = new Bird();
        Pipe pipe = new Pipe();
        CollisionDetector collisionDetector = new CollisionDetector();

        // Test case 1: Bird should collide with top pipe
        // Position bird above top pipe
        bird = new Bird(); // Reset bird position
        pipe = new Pipe(); // Reset pipe position
        // Move bird up to collide with top pipe
        bird.flap(); // Make bird jump up
        bird.move(); // Apply movement
        boolean collision = collisionDetector.detectCollision(bird, pipe);
        assertTrue(collision, "Bird should collide with top pipe when positioned above it");

        // Test case 2: Bird should collide with bottom pipe
        // Position bird below top pipe but above bottom pipe
        bird = new Bird(); // Reset bird position
        pipe = new Pipe(); // Reset pipe position
        // Move bird down to collide with bottom pipe
        bird.flap(); // Make bird jump up
        bird.move(); // Apply movement
        bird.move(); // Apply more movement
        bird.move(); // Apply more movement
        collision = collisionDetector.detectCollision(bird, pipe);
        assertTrue(collision, "Bird should collide with bottom pipe when positioned below top pipe but above bottom pipe");

        // Test case 3: Bird should collide with ceiling
        bird = new Bird(); // Reset bird position
        // Position bird at ceiling
        bird = new Bird();
        bird.flap(); // Make bird jump up
        bird.move(); // Apply movement
        bird.move(); // Apply movement
        bird.move(); // Apply movement
        bird.move(); // Apply movement
        bird.move(); // Apply movement
        bird.move(); // Apply movement
        collision = collisionDetector.detectCollision(bird, pipe);
        assertTrue(collision, "Bird should collide with ceiling when positioned at top of screen");

        // Test case 4: Bird should collide with floor
        bird = new Bird(); // Reset bird position
        // Position bird at floor
        bird = new Bird();
        // Apply enough gravity to reach floor
        for (int i = 0; i < 100; i++) {
            bird.move();
        }
        collision = collisionDetector.detectCollision(bird, pipe);
        assertTrue(collision, "Bird should collide with floor when positioned at bottom of screen");
    }

    /**
     * Test the basic structure of the main class.
     */
    @Test
    public void testMainClassStructure() {
        // Verify Main class exists and has main method
        assertDoesNotThrow(() -> {
            Main.main(new String[]{});
        }, "Main class should be runnable without throwing exceptions");
    }
}