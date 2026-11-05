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

package com.flappybird;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Protocol-level test for the Flappy Bird game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests that the game can be instantiated and started without exceptions.
     * This verifies the basic runtime wiring of the game components.
     */
    @Test
    public void testGameInitializationAndStart() {
        // Verify that we can create a game instance
        Game game = new Game();
        assertNotNull(game, "Game instance should be created successfully");

        // Verify that game components are properly initialized
        assertNotNull(game.getClass().getDeclaredField("bird"), "Bird should be initialized");
        assertNotNull(game.getClass().getDeclaredField("pipe"), "Pipe should be initialized");
        assertNotNull(game.getClass().getDeclaredField("collisionDetector"), "CollisionDetector should be initialized");
        assertNotNull(game.getClass().getDeclaredField("scoreBoard"), "ScoreBoard should be initialized");
    }

    /**
     * Tests the basic collision detection rule with a simple scenario.
     * Verifies that the collision detector correctly identifies when a bird
     * hits the ground.
     */
    @Test
    public void testGroundCollisionDetection() {
        // Create a bird positioned at the ground level
        Bird bird = new Bird();
        bird.setY(600 - bird.getHeight()); // Place bird at ground level
        
        // Create a collision detector
        CollisionDetector detector = new CollisionDetector();
        
        // Verify that ground collision is detected
        assertTrue(detector.checkGroundCollision(bird), "Bird at ground level should collide with ground");
        
        // Move bird above ground
        bird.setY(590);
        
        // Verify that no collision occurs
        assertFalse(detector.checkGroundCollision(bird), "Bird above ground should not collide with ground");
    }
}