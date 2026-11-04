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
    public void testGameInitializationAndRun() {
        // Verify that we can create a game instance
        Game game = new Game();
        assertNotNull(game, "Game should be instantiable");

        // Verify that the game can run without throwing exceptions
        assertDoesNotThrow(() -> game.run(), "Game run method should not throw exceptions");
    }

    /**
     * Tests core rule: tank movement and firing.
     * Verifies that tanks can move and fire bullets correctly.
     */
    @Test
    public void testTankMovementAndFiring() {
        // Create a tank at position (100, 100)
        Tank tank = new Tank(100, 100);
        
        // Verify initial position
        assertEquals(100, tank.getX(), "Tank X position should be initialized correctly");
        assertEquals(100, tank.getY(), "Tank Y position should be initialized correctly");
        assertEquals(100, tank.getHealth(), "Tank health should be initialized to 100");
        
        // Move the tank
        tank.move();
        
        // Verify movement - tank should have moved right by SPEED (5)
        assertEquals(105, tank.getX(), "Tank should have moved right by 5 units");
        assertEquals(100, tank.getY(), "Tank Y position should remain unchanged after move");
        
        // Fire a bullet
        Bullet bullet = tank.fire();
        
        // Verify bullet was created
        assertNotNull(bullet, "Bullet should be created when tank fires");
        assertEquals(100, bullet.getX(), "Bullet X position should match tank's X position");
        assertEquals(100, bullet.getY(), "Bullet Y position should match tank's Y position");
    }

    /**
     * Tests core rule: bullet movement.
     * Verifies that bullets move correctly according to their movement logic.
     */
    @Test
    public void testBulletMovement() {
        // Create a bullet at position (200, 300)
        Bullet bullet = new Bullet(200, 300);
        
        // Verify initial position
        assertEquals(200, bullet.getX(), "Bullet X position should be initialized correctly");
        assertEquals(300, bullet.getY(), "Bullet Y position should be initialized correctly");
        
        // Move the bullet
        bullet.move();
        
        // Verify movement - bullet should have moved up by SPEED (10)
        assertEquals(200, bullet.getX(), "Bullet X position should remain unchanged after move");
        assertEquals(290, bullet.getY(), "Bullet should have moved up by 10 units");
    }

    /**
     * Tests core rule: map boundaries.
     * Verifies that map provides correct boundary information.
     */
    @Test
    public void testMapBoundaries() {
        // Create a map
        Map map = new Map();
        
        // Get boundaries
        Map.Rectangle boundaries = map.getBoundaries();
        
        // Verify boundaries
        assertEquals(0, boundaries.getX(), "Map X boundary should be 0");
        assertEquals(0, boundaries.getY(), "Map Y boundary should be 0");
        assertEquals(800, boundaries.getWidth(), "Map width should be 800");
        assertEquals(600, boundaries.getHeight(), "Map height should be 600");
    }
}