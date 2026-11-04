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
     * Tests that the game can be instantiated and run without throwing exceptions.
     * This ensures basic runtime wiring works correctly.
     */
    @Test
    public void testGameInitializationAndBasicRun() {
        // Test that we can create a game instance
        Game game = new Game();
        assertNotNull(game, "Game instance should not be null");

        // Test that game entities are properly initialized
        Tank player = game.getPlayer();
        assertNotNull(player, "Player tank should not be null");
        
        Tank[] enemies = game.getEnemies();
        assertNotNull(enemies, "Enemies array should not be null");
        assertEquals(3, enemies.length, "There should be 3 enemies");
        
        Bullet[] bullets = game.getBullets();
        assertNotNull(bullets, "Bullets array should not be null");
        
        // Test that game systems are initialized
        assertNotNull(game.getCollisionDetector(), "Collision detector should not be null");
        assertNotNull(game.getScoreBoard(), "Score board should not be null");
        
        // Test basic functionality: adding a bullet
        Bullet bullet = player.fire();
        assertNotNull(bullet, "Fired bullet should not be null");
        
        game.addBullet(bullet);
        Bullet[] updatedBullets = game.getBullets();
        assertNotNull(updatedBullets, "Updated bullets array should not be null");
        assertEquals(1, updatedBullets.length, "Should have 1 bullet after firing");
        
        // Test that the bullet moves correctly
        int initialX = bullet.getX();
        bullet.move();
        assertNotEquals(initialX, bullet.getX(), "Bullet X position should change after moving");
        
        // Test tank movement
        int initialPlayerX = player.getX();
        player.move();
        assertNotEquals(initialPlayerX, player.getX(), "Player X position should change after moving");
        
        // Test map boundaries
        Map map = game.getMap();
        assertNotNull(map, "Map should not be null");
        assertNotNull(map.getBoundaries(), "Map boundaries should not be null");
        
        // Test collision detection (basic check)
        CollisionDetector collisionDetector = game.getCollisionDetector();
        assertNotNull(collisionDetector, "Collision detector should not be null");
        
        // Test score board
        ScoreBoard scoreBoard = game.getScoreBoard();
        assertNotNull(scoreBoard, "Score board should not be null");
        assertEquals(0, scoreBoard.getScore(), "Initial score should be 0");
    }

    /**
     * Tests core collision rule: bullet hitting tank.
     * This test verifies that the collision detection logic works for basic cases.
     */
    @Test
    public void testSimpleCollisionDetection() {
        // Create a game instance
        Game game = new Game();
        
        // Get player and enemy tanks
        Tank player = game.getPlayer();
        Tank[] enemies = game.getEnemies();
        
        // Create a bullet at the player's position
        Bullet bullet = new Bullet(player.getX(), player.getY());
        
        // Add the bullet to the game
        game.addBullet(bullet);
        
        // Verify the bullet was added
        Bullet[] bullets = game.getBullets();
        assertEquals(1, bullets.length, "Should have 1 bullet");
        
        // Get initial health values
        int initialPlayerHealth = player.getHealth();
        int initialEnemyHealth = enemies[0].getHealth();
        
        // Run collision detection (this simulates what happens in the game loop)
        game.getCollisionDetector().detectCollisions(game);
        
        // Check that the player's health was reduced due to the collision
        assertEquals(initialPlayerHealth - 10, player.getHealth(), 
                     "Player health should decrease by 10 after being hit");
        
        // Check that the bullet was removed from the game
        Bullet[] remainingBullets = game.getBullets();
        assertEquals(0, remainingBullets.length, "Bullet should be removed after hitting tank");
        
        // Test that the enemy health remains unchanged since bullet didn't hit it directly
        assertEquals(initialEnemyHealth, enemies[0].getHealth(),
                     "Enemy health should remain unchanged");
    }
}