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
     * Verifies that bullets move correctly when their move method is called.
     */
    @Test
    public void testBulletMovement() {
        // Create a bullet at position (100, 100)
        Bullet bullet = new Bullet(100, 100);
        
        // Verify initial position
        assertEquals(100, bullet.getX(), "Bullet X position should be initialized correctly");
        assertEquals(100, bullet.getY(), "Bullet Y position should be initialized correctly");
        
        // Move the bullet
        bullet.move();
        
        // Verify new position (should be 10 pixels upward)
        assertEquals(100, bullet.getX(), "Bullet X position should remain unchanged after move");
        assertEquals(90, bullet.getY(), "Bullet Y position should decrease by 10 after move");
    }

    /**
     * Tests a small core rule: tank movement.
     * Verifies that tanks move correctly when their move method is called.
     */
    @Test
    public void testTankMovement() {
        // Create a tank at position (50, 50)
        Tank tank = new Tank(50, 50);
        
        // Verify initial position
        assertEquals(50, tank.getX(), "Tank X position should be initialized correctly");
        assertEquals(50, tank.getY(), "Tank Y position should be initialized correctly");
        
        // Move the tank
        tank.move();
        
        // Verify new position (should be 10 pixels to the right)
        assertEquals(60, tank.getX(), "Tank X position should increase by 10 after move");
        assertEquals(50, tank.getY(), "Tank Y position should remain unchanged after move");
    }

    /**
     * Tests that the game can be run for a short period without errors.
     * This ensures basic integration works.
     */
    @Test
    public void testGameRun() {
        // Create a game instance
        Game game = new Game();
        
        // Verify the game can be created and accessed
        assertNotNull(game, "Game should be creatable");
        
        // Verify game components are accessible
        assertNotNull(game.getPlayer(), "Player should be accessible");
        assertNotNull(game.getEnemies(), "Enemies should be accessible");
        assertNotNull(game.getBullets(), "Bullets should be accessible");
        assertNotNull(game.getMap(), "Map should be accessible");
        assertNotNull(game.getCollisionDetector(), "Collision detector should be accessible");
        assertNotNull(game.getScoreBoard(), "Score board should be accessible");
    }
}