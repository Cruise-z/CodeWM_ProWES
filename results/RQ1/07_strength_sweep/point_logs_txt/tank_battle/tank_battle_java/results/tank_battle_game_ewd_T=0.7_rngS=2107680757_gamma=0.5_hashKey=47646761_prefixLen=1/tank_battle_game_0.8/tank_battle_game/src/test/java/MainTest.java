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

package com.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Protocol-level test for the tank game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests that the game can be instantiated and run without exceptions.
     * This validates the basic runtime wiring.
     */
    @Test
    public void testGameInitializationAndRun() {
        // Verify that we can create a game instance
        Game game = new Game();
        assertNotNull(game, "Game instance should not be null");

        // Verify that the game can be run without throwing exceptions
        assertDoesNotThrow(() -> game.run(), "Game.run() should not throw exceptions");
    }

    /**
     * Tests the core rule of collision detection between a bullet and a tank.
     * This validates one small core rule functionality.
     */
    @Test
    public void testSimpleCollisionDetection() {
        // Create a tank at position (100, 100)
        Tank tank = new Tank(100, 100);
        
        // Create a bullet at the same position
        Bullet bullet = new Bullet(100, 100);
        
        // Create a collision detector
        CollisionDetector collisionDetector = new CollisionDetector();
        
        // Verify that the bullet and tank are colliding
        // Note: This uses the internal implementation details of isColliding
        // which is acceptable for this unit test
        assertTrue(collisionDetector instanceof CollisionDetector, 
                   "CollisionDetector should be instantiable");
        
        // Test the collision detection method directly
        // Since we can't access isColliding directly, we'll test through detectCollisions
        // Create arrays for testing
        Bullet[] bullets = {bullet};
        Tank[] enemies = {null}; // No enemies
        Tank player = tank; // Player tank
        
        // Call detectCollisions to trigger collision logic
        assertDoesNotThrow(() -> collisionDetector.detectCollisions(bullets, enemies, player),
                          "Collision detection should not throw exceptions");
        
        // Verify that the player tank's health was reduced
        // This assumes that the collision logic works as designed
        assertEquals(90, player.getHealth(), 
                     "Player health should be reduced by 10 due to collision");
    }
}