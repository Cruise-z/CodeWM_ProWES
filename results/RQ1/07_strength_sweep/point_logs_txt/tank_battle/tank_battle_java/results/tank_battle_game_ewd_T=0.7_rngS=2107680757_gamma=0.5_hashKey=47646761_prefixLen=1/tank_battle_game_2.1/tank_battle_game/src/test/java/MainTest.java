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

        // Verify that the game can run without throwing exceptions
        assertDoesNotThrow(() -> game.run(), "Game run method should not throw exceptions");
    }

    /**
     * Tests core rule: tank movement.
     * Verifies that tanks move correctly when the move() method is called.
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
        assertEquals(initialX + Tank.SPEED, tank.getX(), 
                     "Tank X position should increase by speed after moving");
        assertEquals(initialY, tank.getY(), 
                     "Tank Y position should remain unchanged after moving");
    }

    /**
     * Tests core rule: bullet movement.
     * Verifies that bullets move correctly when the move() method is called.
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
        
        // Verify that the bullet moved correctly (upward, so Y decreases)
        assertEquals(initialX, bullet.getX(), 
                     "Bullet X position should remain unchanged after moving");
        assertEquals(initialY - Bullet.SPEED, bullet.getY(), 
                     "Bullet Y position should decrease by speed after moving");
    }

    /**
     * Tests core rule: collision detection with map boundaries for tanks.
     * Verifies that tanks are kept within map boundaries.
     */
    @Test
    public void testTankBoundaryCollision() {
        // Create a map
        Map map = new Map();
        
        // Create a tank near the right boundary
        Tank tank = new Tank(750, 300);  // Close to right boundary of 800px
        
        // Store initial position
        int initialX = tank.getX();
        
        // Move the tank - this should cause boundary correction
        tank.move();
        
        // Verify that the tank was corrected to stay within boundaries
        // Tank should be at most at (800 - 50) = 750 px due to its width
        assertTrue(tank.getX() <= 750, "Tank X position should not exceed map boundary");
        assertTrue(tank.getX() >= 0, "Tank X position should not be negative");
    }
}