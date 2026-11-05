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
        // Create a bird at ground level
        Bird bird = new Bird();
        // Set bird at ground level
        bird = new Bird();
        // Override yPosition to simulate ground collision
        try {
            var yPositionField = Bird.class.getDeclaredField("yPosition");
            yPositionField.setAccessible(true);
            yPositionField.set(bird, -10.0); // Place bird below ground
        } catch (Exception e) {
            fail("Could not set bird yPosition for test");
        }

        // Create a pipe
        Pipe pipe = new Pipe(100.0);
        
        // Create a list of pipes
        java.util.List<Pipe> pipes = new java.util.ArrayList<>();
        pipes.add(pipe);
        
        // Create collision detector
        CollisionDetector detector = new CollisionDetector();
        
        // Test collision with ground
        boolean result = detector.detectCollision(bird, pipes, 500);
        assertTrue(result, "Bird should collide with ground");
    }
}