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
        
        // Test that the bullet has correct initial position
        assertEquals(player.getX(), bullet.getX(), "Bullet X position should match player X");
        assertEquals(player.getY(), bullet.getY(), "Bullet Y position should match player Y");
        
        // Test basic collision detection setup
        CollisionDetector collisionDetector = game.getCollisionDetector();
        assertNotNull(collisionDetector, "Collision detector should be available");
        
        // Test basic score board functionality
        ScoreBoard scoreBoard = game.getScoreBoard();
        assertNotNull(scoreBoard, "Score board should be available");
        assertEquals(0, scoreBoard.getScore(), "Initial score should be 0");
    }

    /**
     * Tests one small core rule: bullet movement.
     * This validates the basic behavior of bullet movement in the game.
     */
    @Test
    public void testBulletMovement() {
        // Create a bullet at a specific position
        Bullet bullet = new Bullet(100, 200);
        
        // Verify initial position
        assertEquals(100, bullet.getX(), "Initial X position should be 100");
        assertEquals(200, bullet.getY(), "Initial Y position should be 200");
        
        // Move the bullet
        bullet.move();
        
        // Verify new position (should have moved up by 10)
        assertEquals(100, bullet.getX(), "X position should remain unchanged after move");
        assertEquals(190, bullet.getY(), "Y position should decrease by 10 after move");
        
        // Move again
        bullet.move();
        
        // Verify second move
        assertEquals(100, bullet.getX(), "X position should remain unchanged after second move");
        assertEquals(180, bullet.getY(), "Y position should decrease by another 10 after second move");
    }

    /**
     * Tests one small core rule: tank movement.
     * This validates the basic behavior of tank movement in the game.
     */
    @Test
    public void testTankMovement() {
        // Create a tank at a specific position
        Tank tank = new Tank(100, 200);
        
        // Verify initial position
        assertEquals(100, tank.getX(), "Initial X position should be 100");
        assertEquals(200, tank.getY(), "Initial Y position should be 200");
        
        // Move the tank
        tank.move();
        
        // Verify new position (should have moved right by 10)
        assertEquals(110, tank.getX(), "X position should increase by 10 after move");
        assertEquals(200, tank.getY(), "Y position should remain unchanged after move");
        
        // Move again
        tank.move();
        
        // Verify second move
        assertEquals(120, tank.getX(), "X position should increase by another 10 after second move");
        assertEquals(200, tank.getY(), "Y position should remain unchanged after second move");
    }
}