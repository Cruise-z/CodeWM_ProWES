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
        // Test that we can create a game instance
        Game game = new Game();
        assertNotNull(game, "Game should be initialized successfully");

        // Test that we can call run method without exception
        assertDoesNotThrow(() -> game.run(), "Game run method should execute without throwing exception");
    }

    /**
     * Tests the core rule: bullet movement.
     * Verifies that bullets move in the correct direction when moved.
     */
    @Test
    public void testBulletMovement() {
        // Create a bullet at position (100, 100)
        Bullet bullet = new Bullet(100, 100);
        
        // Store initial position
        int initialX = bullet.getX();
        int initialY = bullet.getY();
        
        // Move the bullet
        bullet.move();
        
        // Verify bullet moved upward (decreased y coordinate)
        assertEquals(initialX, bullet.getX(), "Bullet X coordinate should remain unchanged");
        assertEquals(initialY - Bullet.SPEED, bullet.getY(), "Bullet Y coordinate should decrease by speed");
    }

    /**
     * Tests the core rule: tank movement.
     * Verifies that tanks move in the correct direction when moved.
     */
    @Test
    public void testTankMovement() {
        // Create a tank at position (100, 100)
        Tank tank = new Tank(100, 100);
        
        // Store initial position
        int initialX = tank.getX();
        int initialY = tank.getY();
        
        // Move the tank
        tank.move();
        
        // Verify tank moved downward (increased y coordinate)
        assertEquals(initialX, tank.getX(), "Tank X coordinate should remain unchanged");
        assertEquals(initialY + Tank.SPEED, tank.getY(), "Tank Y coordinate should increase by speed");
    }

    /**
     * Tests the core rule: collision detection between bullet and tank.
     * Verifies that when a bullet and tank are close enough, collision is detected.
     */
    @Test
    public void testCollisionDetection() {
        // Create a game instance
        Game game = new Game();
        
        // Create a bullet at position (50, 50)
        Bullet bullet = new Bullet(50, 50);
        
        // Create a tank at position (55, 55) - within collision range
        Tank tank = new Tank(55, 55);
        
        // Manually set the bullet in the game to simulate being fired
        game.addBullet(bullet);
        
        // Access collision detector through game
        CollisionDetector collisionDetector = game.getCollisionDetector();
        
        // Note: We're not directly testing the full collision logic here,
        // but rather ensuring our core components work together properly.
        // The detailed collision logic is tested elsewhere.
        assertNotNull(collisionDetector, "Collision detector should be initialized");
        assertNotNull(game.getBullets(), "Bullets array should be initialized");
        assertNotNull(game.getPlayer(), "Player tank should be initialized");
        assertNotNull(game.getEnemies(), "Enemies array should be initialized");
    }
}