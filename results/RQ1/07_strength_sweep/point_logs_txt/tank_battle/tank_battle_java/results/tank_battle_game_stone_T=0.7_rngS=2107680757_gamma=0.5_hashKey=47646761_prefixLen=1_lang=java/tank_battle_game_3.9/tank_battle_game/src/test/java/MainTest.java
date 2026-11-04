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
    public void testGameInitializationAndRun() {
        // Verify that we can create a game instance
        Game game = new Game();
        assertNotNull(game, "Game should be instantiable");

        // Verify that we can call run without exceptions
        assertDoesNotThrow(() -> game.run(), "Game run should not throw exceptions");
    }

    /**
     * Tests the basic tank movement and firing functionality.
     * This verifies one small core rule.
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
        
        // Verify position after moving
        assertEquals(105, tank.getX(), "Tank X position should increase by speed after move");
        assertEquals(100, tank.getY(), "Tank Y position should remain unchanged after move");
        
        // Fire a bullet
        Bullet bullet = tank.fire();
        
        // Verify bullet was created
        assertNotNull(bullet, "Bullet should be created when firing");
        assertEquals(100, bullet.getX(), "Bullet X position should match tank's X position");
        assertEquals(100, bullet.getY(), "Bullet Y position should match tank's Y position");
    }

    /**
     * Tests the basic bullet movement functionality.
     * This verifies another small core rule.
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
        
        // Verify position after moving
        assertEquals(110, bullet.getX(), "Bullet X position should increase by speed after move");
        assertEquals(100, bullet.getY(), "Bullet Y position should remain unchanged after move");
    }

    /**
     * Tests the basic map boundary functionality.
     * This verifies another small core rule.
     */
    @Test
    public void testMapBoundaries() {
        // Create a map
        Map map = new Map();
        
        // Get boundaries
        java.awt.Rectangle boundaries = map.getBoundaries();
        
        // Verify boundaries
        assertEquals(0, boundaries.x, "Map boundary X should start at 0");
        assertEquals(0, boundaries.y, "Map boundary Y should start at 0");
        assertEquals(800, boundaries.width, "Map boundary width should be 800");
        assertEquals(600, boundaries.height, "Map boundary height should be 600");
    }
}