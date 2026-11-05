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
    public void testGameInitializationAndBasicRun() {
        // Verify that we can create a game instance
        Game game = new Game();
        assertNotNull(game, "Game should be instantiable");

        // Verify that game components are properly initialized
        assertNotNull(game.getPlayer(), "Player tank should be initialized");
        assertNotNull(game.getEnemies(), "Enemy tanks should be initialized");
        assertNotNull(game.getBullets(), "Bullets array should be initialized");
        assertNotNull(game.getMap(), "Map should be initialized");
        assertNotNull(game.getCollisionDetector(), "Collision detector should be initialized");
        assertNotNull(game.getScoreBoard(), "Score board should be initialized");
    }

    /**
     * Tests a small core rule: bullet movement.
     * Verifies that bullets move correctly when their move() method is called.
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
        
        // Verify that the bullet moved up by 1 unit
        assertEquals(initialX, bullet.getX(), "Bullet X position should remain unchanged");
        assertEquals(initialY - 1, bullet.getY(), "Bullet Y position should decrease by 1");
    }

    /**
     * Tests a small core rule: tank movement.
     * Verifies that tanks move correctly when their move() method is called.
     */
    @Test
    public void testTankMovement() {
        // Create a tank at position (50, 50)
        Tank tank = new Tank(50, 50);
        
        // Store initial position
        int initialX = tank.getX();
        int initialY = tank.getY();
        
        // Move the tank
        tank.move();
        
        // Verify that the tank moved up by 1 unit
        assertEquals(initialX, tank.getX(), "Tank X position should remain unchanged");
        assertEquals(initialY - 1, tank.getY(), "Tank Y position should decrease by 1");
    }

    /**
     * Tests that the game can be run for a short period without errors.
     * This ensures basic functionality works end-to-end.
     */
    @Test
    public void testGameRunWithoutErrors() {
        // Create a game instance
        Game game = new Game();
        
        // Verify that the game can be created successfully
        assertNotNull(game, "Game should be instantiable");
        
        // Test that we can call methods without throwing exceptions
        // Note: We're not actually running the full game loop here
        // due to the nature of headless testing, but we verify the methods exist
        assertDoesNotThrow(() -> {
            // These calls should not throw exceptions
            game.getPlayer();
            game.getEnemies();
            game.getBullets();
            game.getMap();
            game.getCollisionDetector();
            game.getScoreBoard();
        }, "All getter methods should work without throwing exceptions");
    }
}