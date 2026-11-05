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
 * This test verifies the basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests that the game can be instantiated and run without exceptions.
     * This verifies the basic runtime wiring.
     */
    @Test
    public void testGameInitializationAndBasicRun() {
        // Verify that we can create a game instance
        Game game = new Game();
        assertNotNull(game, "Game should be successfully created");

        // Verify that game entities are properly initialized
        assertNotNull(game.getPlayer(), "Player tank should be initialized");
        assertNotNull(game.getEnemies(), "Enemy tanks should be initialized");
        assertNotNull(game.getMap(), "Map should be initialized");
        assertNotNull(game.getCollisionDetector(), "Collision detector should be initialized");
        assertNotNull(game.getScoreBoard(), "Score board should be initialized");
    }

    /**
     * Tests the basic collision detection rule: bullet should damage tank on collision.
     * This verifies one small core rule.
     */
    @Test
    public void testBulletDamagesTankOnCollision() {
        // Create a game instance
        Game game = new Game();
        
        // Get the player tank and store initial health
        Tank player = game.getPlayer();
        int initialHealth = player.getHealth();
        
        // Create a bullet that will collide with the player
        Bullet bullet = new Bullet(player.getX(), player.getY(), 0, 0);
        
        // Add the bullet to the game
        game.addBullet(bullet);
        
        // Run collision detection
        game.getCollisionDetector().detectCollisions(game);
        
        // Verify that the player's health decreased
        int finalHealth = player.getHealth();
        assertTrue(finalHealth < initialHealth, 
                   "Player health should decrease after being hit by bullet");
        assertEquals(initialHealth - 25, finalHealth,
                     "Player health should decrease by 25 points per hit");
    }
}