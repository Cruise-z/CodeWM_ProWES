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
        // Verify that Game can be instantiated without throwing exceptions
        Game game = new Game();
        assertNotNull(game, "Game instance should not be null");

        // Verify that all required components are initialized
        assertNotNull(game.getPlayer(), "Player tank should be initialized");
        assertNotNull(game.getEnemies(), "Enemy tanks should be initialized");
        assertNotNull(game.getBullets(), "Bullets array should be initialized");
        assertNotNull(game.getMap(), "Map should be initialized");
        assertNotNull(game.getCollisionDetector(), "Collision detector should be initialized");
        assertNotNull(game.getScoreBoard(), "Score board should be initialized");
    }

    /**
     * Tests the core rule: bullet movement.
     * Verifies that bullets move correctly after being fired.
     */
    @Test
    public void testBulletMovementAfterFiring() {
        // Create a game instance
        Game game = new Game();
        
        // Get the player tank
        Tank player = game.getPlayer();
        
        // Fire a bullet from the player
        Bullet bullet = player.fire();
        
        // Verify that a bullet was created
        assertNotNull(bullet, "Bullet should be created when firing");
        
        // Store original position
        int originalX = bullet.getX();
        int originalY = bullet.getY();
        
        // Move the bullet once (simulating one update cycle)
        bullet.move();
        
        // Verify that the bullet moved correctly
        assertEquals(originalX + 10, bullet.getX(), 
                     "Bullet should move 10 units to the right each update");
        assertEquals(originalY, bullet.getY(), 
                     "Bullet Y position should remain unchanged");
    }

    /**
     * Tests the core rule: tank movement.
     * Verifies that tanks move correctly.
     */
    @Test
    public void testTankMovement() {
        // Create a game instance
        Game game = new Game();
        
        // Get the player tank
        Tank player = game.getPlayer();
        
        // Store original position
        int originalX = player.getX();
        int originalY = player.getY();
        
        // Move the player tank
        player.move();
        
        // Verify that the tank moved correctly
        assertEquals(originalX + 5, player.getX(), 
                     "Tank should move 5 units to the right each update");
        assertEquals(originalY, player.getY(), 
                     "Tank Y position should remain unchanged");
    }
}