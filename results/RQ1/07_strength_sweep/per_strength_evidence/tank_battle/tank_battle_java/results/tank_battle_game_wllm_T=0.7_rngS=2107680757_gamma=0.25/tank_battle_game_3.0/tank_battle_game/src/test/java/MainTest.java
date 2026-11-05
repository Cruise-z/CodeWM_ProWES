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
        Bullet bullet = new Bullet(100, 100);
        game.addBullet(bullet);
        
        // Verify bullet was added
        Bullet[] updatedBullets = game.getBullets();
        assertEquals(1, updatedBullets.length, "Should have 1 bullet after adding");
        assertSame(bullet, updatedBullets[0], "Added bullet should be the same reference");
    }

    /**
     * Tests core collision detection rule: player tank health decreases when hit.
     * This validates one small core rule from the design specification.
     */
    @Test
    public void testPlayerHealthDecreasesOnHit() {
        // Create a game instance
        Game game = new Game();
        
        // Get player tank
        Tank player = game.getPlayer();
        int initialHealth = player.getHealth();
        
        // Create a bullet that will hit the player
        Bullet bullet = new Bullet(player.getX() - 10, player.getY());
        
        // Add the bullet to the game
        game.addBullet(bullet);
        
        // Manually call collision detection (since we're testing core logic)
        CollisionDetector collisionDetector = game.getCollisionDetector();
        collisionDetector.detectCollisions(game);
        
        // Check that player health decreased
        int finalHealth = player.getHealth();
        assertEquals(initialHealth - 10, finalHealth, 
            "Player health should decrease by 10 when hit by bullet");
    }
}