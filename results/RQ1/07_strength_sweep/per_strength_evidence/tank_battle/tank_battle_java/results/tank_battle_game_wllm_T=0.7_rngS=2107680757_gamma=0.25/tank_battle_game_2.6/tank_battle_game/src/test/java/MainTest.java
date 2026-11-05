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
     * Tests basic runtime wiring by ensuring the game can be instantiated and run.
     * This test validates that the core components can be initialized and linked correctly.
     */
    @Test
    public void testGameInitializationAndBasicRuntimeWiring() {
        // Test that we can create a game instance without exceptions
        Game game = new Game();
        
        // Verify that the game has initialized its components
        assertNotNull(game, "Game should be initialized successfully");
        
        // Test that the player tank exists
        assertNotNull(game.getPlayer(), "Player tank should be initialized");
        
        // Test that enemies are initialized
        assertNotNull(game.getEnemies(), "Enemy tanks should be initialized");
        assertEquals(3, game.getEnemies().length, "Should have 3 enemy tanks");
        
        // Test that bullets array is initialized
        assertNotNull(game.getBullets(), "Bullets array should be initialized");
        
        // Test that map is initialized
        assertNotNull(game.getMap(), "Map should be initialized");
        
        // Test that collision detector is initialized
        assertNotNull(game.getCollisionDetector(), "Collision detector should be initialized");
        
        // Test that score board is initialized
        assertNotNull(game.getScoreBoard(), "Score board should be initialized");
    }

    /**
     * Tests one small core rule: collision detection between a bullet and a tank.
     * This test verifies that the collision detection logic works correctly for a basic scenario.
     */
    @Test
    public void testSimpleCollisionDetection() {
        // Create a game instance
        Game game = new Game();
        
        // Create a bullet at the same position as the player tank
        Tank player = game.getPlayer();
        Bullet bullet = new Bullet(player.getX(), player.getY());
        
        // Add the bullet to the game
        game.addBullet(bullet);
        
        // Get the collision detector
        CollisionDetector collisionDetector = game.getCollisionDetector();
        
        // Verify that the bullet exists before collision detection
        assertEquals(1, game.getBullets().length, "There should be one bullet");
        
        // Perform collision detection
        collisionDetector.detectCollisions(game);
        
        // After collision detection, the bullet should be removed
        assertEquals(0, game.getBullets().length, "Bullet should be removed after collision");
        
        // Player health should be reduced
        assertEquals(90, player.getHealth(), "Player health should be reduced by 10");
    }
}