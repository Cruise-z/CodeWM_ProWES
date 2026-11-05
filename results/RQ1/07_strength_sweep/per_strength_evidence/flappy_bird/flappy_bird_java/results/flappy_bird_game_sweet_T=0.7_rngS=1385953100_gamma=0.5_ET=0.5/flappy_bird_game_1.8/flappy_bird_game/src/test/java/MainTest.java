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
        // Create a new game instance - this should not throw any exceptions
        Game game = new Game();
        
        // Verify that all components are properly initialized
        assertNotNull(game);
        
        // Call startGame method - this should not throw any exceptions
        assertDoesNotThrow(() -> game.startGame());
    }

    /**
     * Test the core collision detection rule with a simple scenario.
     * This verifies one small core rule functionality.
     */
    @Test
    public void testCollisionDetectionBasic() {
        // Create game components
        Bird bird = new Bird();
        Pipe pipe = new Pipe();
        CollisionDetector collisionDetector = new CollisionDetector();
        
        // Verify that collision detector can be created
        assertNotNull(collisionDetector);
        
        // Test collision when bird is at ground level (should collide)
        bird = new Bird(); // Reset bird to default position
        bird.flap(); // Make bird jump up first
        bird.move(); // Move bird down due to gravity
        bird.move(); // Move again to reach ground level
        boolean collision = collisionDetector.detectCollision(bird, pipe);
        
        // Bird hitting the ground should result in collision
        assertTrue(collision, "Bird should collide with ground at bottom of screen");
        
        // Test collision when bird is above ground but below ceiling
        bird = new Bird(); // Reset bird to default position
        bird.move(); // Move bird down due to gravity
        collision = collisionDetector.detectCollision(bird, pipe);
        
        // Bird should not collide with ground when in air
        assertFalse(collision, "Bird should not collide with ground when in air");
    }
}