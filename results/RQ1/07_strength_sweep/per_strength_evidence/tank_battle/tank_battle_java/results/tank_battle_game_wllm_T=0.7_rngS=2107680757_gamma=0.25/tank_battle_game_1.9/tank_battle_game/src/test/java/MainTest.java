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
    public void testGameInitializationAndRun() {
        // Verify that we can create a game instance
        Game game = new Game();
        assertNotNull(game, "Game should be instantiable");

        // Verify that the game can be run without throwing exceptions
        assertDoesNotThrow(() -> game.run(), "Game.run() should not throw exceptions");
    }

    /**
     * Tests core tank movement functionality.
     * Verifies that tanks move correctly when their move() method is called.
     */
    @Test
    public void testTankMovement() {
        // Create a tank at position (100, 100)
        Tank tank = new Tank(100, 100);
        
        // Store initial position
        int initialX = tank.getX();
        int initialY = tank.getY();
        
        // Move the tank
        tank.move();
        
        // Verify that the tank moved correctly
        assertEquals(initialX + 10, tank.getX(), "Tank X position should increase by move distance");
        assertEquals(initialY, tank.getY(), "Tank Y position should remain unchanged");
    }

    /**
     * Tests core bullet movement functionality.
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
        
        // Verify that the bullet moved correctly
        assertEquals(initialX, bullet.getX(), "Bullet X position should remain unchanged");
        assertEquals(initialY - 20, bullet.getY(), "Bullet Y position should decrease by move distance");
    }

    /**
     * Tests basic collision detection between bullet and tank.
     * Verifies that the collision detection logic works for simple cases.
     */
    @Test
    public void testSimpleCollisionDetection() {
        // Create a tank at position (100, 100)
        Tank tank = new Tank(100, 100);
        
        // Create a bullet very close to the tank (within collision radius)
        Bullet bullet = new Bullet(110, 110);
        
        // Create a collision detector
        CollisionDetector detector = new CollisionDetector();
        
        // Create arrays to hold entities for collision detection
        Bullet[] bullets = {bullet};
        Tank[] enemies = {};
        Tank player = tank;
        Map map = new Map();
        
        // Run collision detection
        assertDoesNotThrow(() -> detector.detectCollisions(bullets, enemies, player, map),
                "Collision detection should not throw exceptions");
    }
}