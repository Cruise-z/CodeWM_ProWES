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
     * This ensures basic runtime wiring works correctly.
     */
    @Test
    public void testGameInitializationAndBasicRun() {
        // Verify that we can create a game instance
        Game game = new Game();
        assertNotNull(game, "Game instance should not be null");

        // Verify that game entities are properly initialized
        assertNotNull(game.getPlayer(), "Player tank should be initialized");
        assertNotNull(game.getEnemies(), "Enemy tanks array should be initialized");
        assertNotNull(game.getBullets(), "Bullets array should be initialized");
        assertNotNull(game.getMap(), "Map should be initialized");
        assertNotNull(game.getCollisionDetector(), "Collision detector should be initialized");
        assertNotNull(game.getScoreBoard(), "Score board should be initialized");
    }

    /**
     * Tests the core rule: bullet movement.
     * Verifies that bullets move correctly when moved.
     */
    @Test
    public void testBulletMovement() {
        // Create a bullet at position (10, 20)
        Bullet bullet = new Bullet(10, 20);
        
        // Verify initial position
        assertEquals(10, bullet.getX(), "Bullet X position should be initial value");
        assertEquals(20, bullet.getY(), "Bullet Y position should be initial value");
        
        // Move the bullet
        bullet.move();
        
        // Verify updated position
        assertEquals(12, bullet.getX(), "Bullet X position should increase by 2");
        assertEquals(20, bullet.getY(), "Bullet Y position should remain unchanged");
    }

    /**
     * Tests the core rule: tank movement.
     * Verifies that tanks move correctly when moved.
     */
    @Test
    public void testTankMovement() {
        // Create a tank at position (50, 60)
        Tank tank = new Tank(50, 60);
        
        // Verify initial position
        assertEquals(50, tank.getX(), "Tank X position should be initial value");
        assertEquals(60, tank.getY(), "Tank Y position should be initial value");
        
        // Move the tank
        tank.move();
        
        // Verify updated position
        assertEquals(51, tank.getX(), "Tank X position should increase by 1");
        assertEquals(60, tank.getY(), "Tank Y position should remain unchanged");
    }

    /**
     * Tests the core rule: collision detection between bullet and tank.
     * Verifies that when a bullet and tank collide, the tank's health decreases.
     */
    @Test
    public void testBulletTankCollision() {
        // Create a game instance
        Game game = new Game();
        
        // Create a bullet at the same position as the player tank
        Bullet bullet = new Bullet(100, 100);
        
        // Store initial health of player tank
        int initialHealth = game.getPlayer().getHealth();
        
        // Manually place the bullet in the bullets array
        game.getBullets()[0] = bullet;
        
        // Run collision detection
        game.getCollisionDetector().detectCollisions(game);
        
        // Verify that player health decreased
        assertEquals(initialHealth - 10, game.getPlayer().getHealth(), 
                     "Player health should decrease by 10 due to collision");
        
        // Verify that the bullet was removed from the array
        assertNull(game.getBullets()[0], "Bullet should be removed after collision");
    }
}