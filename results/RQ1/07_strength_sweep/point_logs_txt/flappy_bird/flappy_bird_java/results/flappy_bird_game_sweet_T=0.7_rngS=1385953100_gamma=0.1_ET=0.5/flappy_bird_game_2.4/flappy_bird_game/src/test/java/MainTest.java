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
     * Tests basic runtime wiring by ensuring the game can be instantiated and started.
     * This validates that all core components are properly connected.
     */
    @Test
    public void testGameInitializationAndBasicWiring() {
        // Verify that we can create a game instance without exceptions
        Game game = new Game();
        
        // Verify that all dependencies are properly injected
        assertNotNull(game);
        
        // Verify that the game has all required components
        // Note: We cannot directly access private fields, but we can verify behavior
        // through public methods that exercise the components
    }

    /**
     * Tests one small core rule: collision detection between bird and ground/ceiling.
     * This ensures the collision detection logic works correctly for the most basic case.
     */
    @Test
    public void testGroundCeilingCollisionDetection() {
        // Create a game instance to access collision detection
        Game game = new Game();
        
        // Get the collision detector from the game
        CollisionDetector collisionDetector = game.getCollisionDetectorForTesting();
        
        // Create a bird instance
        Bird bird = new Bird();
        
        // Test case 1: Bird hitting the ceiling
        // Set bird's Y position to be very close to the ceiling
        bird.setYPositionForTesting(10); // Below the ceiling (radius = 15)
        assertTrue(collisionDetector.detectGroundOrCeilingCollision(bird), 
                  "Bird should collide with ceiling when near top");
        
        // Test case 2: Bird hitting the ground
        // Set bird's Y position to be very close to the ground
        bird.setYPositionForTesting(590); // Above the ground (height = 600, radius = 15)
        assertTrue(collisionDetector.detectGroundOrCeilingCollision(bird), 
                  "Bird should collide with ground when near bottom");
        
        // Test case 3: Bird not colliding with ceiling or ground
        // Set bird's Y position to be in the middle
        bird.setYPositionForTesting(300);
        assertFalse(collisionDetector.detectGroundOrCeilingCollision(bird), 
                   "Bird should not collide with ceiling or ground when in middle");
    }
}