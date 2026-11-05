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
     * Verifies that bullets move correctly when moved.
     */
    @Test
    public void testBulletMovement() {
        // Create a bullet at position (100, 100)
        Bullet bullet = new Bullet(100, 100);
        
        // Verify initial position
        assertEquals(100, bullet.getX(), "Bullet X position should be initial X");
        assertEquals(100, bullet.getY(), "Bullet Y position should be initial Y");
        assertTrue(bullet.isActive(), "Bullet should be active initially");
        
        // Move the bullet
        bullet.move();
        
        // Verify new position (should move up by 10)
        assertEquals(100, bullet.getX(), "Bullet X position should remain unchanged after move");
        assertEquals(90, bullet.getY(), "Bullet Y position should decrease by 10 after move");
        assertTrue(bullet.isActive(), "Bullet should remain active after move");
    }

    /**
     * Tests a small core rule: tank movement.
     * Verifies that tanks move correctly when moved.
     */
    @Test
    public void testTankMovement() {
        // Create a tank at position (50, 50)
        Tank tank = new Tank(50, 50);
        
        // Verify initial position
        assertEquals(50, tank.getX(), "Tank X position should be initial X");
        assertEquals(50, tank.getY(), "Tank Y position should be initial Y");
        assertEquals(100, tank.getHealth(), "Tank should start with full health");
        
        // Move the tank
        tank.move();
        
        // Verify new position (should move right by 10)
        assertEquals(60, tank.getX(), "Tank X position should increase by 10 after move");
        assertEquals(50, tank.getY(), "Tank Y position should remain unchanged after move");
        assertEquals(100, tank.getHealth(), "Tank health should remain unchanged after move");
    }

    /**
     * Tests that the main entry point can be executed without errors.
     * This ensures the runtime bootstrap works correctly.
     */
    @Test
    public void testMainEntry() {
        // This test mainly verifies that Main can be executed
        // without throwing exceptions during class loading or initialization
        assertDoesNotThrow(() -> {
            Main.main(new String[]{});
        }, "Main entry point should execute without exceptions");
    }
}