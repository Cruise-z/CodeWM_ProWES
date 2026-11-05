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
    public void testGameInitializationAndRun() {
        // Verify that we can create a game instance
        Game game = new Game();
        assertNotNull(game, "Game instance should not be null");

        // Verify that game components are properly initialized
        assertNotNull(game.getPlayer(), "Player tank should be initialized");
        assertNotNull(game.getEnemies(), "Enemies array should be initialized");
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
        // Create a bullet at position (100, 100) with 10 damage
        Bullet bullet = new Bullet(100, 100, 10);
        
        // Verify initial position
        assertEquals(100, bullet.getX(), "Bullet X position should be initial value");
        assertEquals(100, bullet.getY(), "Bullet Y position should be initial value");
        assertEquals(10, bullet.getDamage(), "Bullet damage should be initial value");
        
        // Move the bullet
        bullet.move();
        
        // Verify updated position
        assertEquals(110, bullet.getX(), "Bullet X position should increase by speed");
        assertEquals(100, bullet.getY(), "Bullet Y position should remain unchanged");
    }

    /**
     * Tests a small core rule: tank movement.
     * Verifies that tanks move correctly when their move() method is called.
     */
    @Test
    public void testTankMovement() {
        // Create a tank at position (50, 50) with 50 health
        Tank tank = new Tank(50, 50, 50);
        
        // Verify initial position
        assertEquals(50, tank.getX(), "Tank X position should be initial value");
        assertEquals(50, tank.getY(), "Tank Y position should be initial value");
        assertEquals(50, tank.getHealth(), "Tank health should be initial value");
        
        // Move the tank
        tank.move();
        
        // Verify updated position
        assertEquals(55, tank.getX(), "Tank X position should increase by speed");
        assertEquals(50, tank.getY(), "Tank Y position should remain unchanged");
    }

    /**
     * Tests a small core rule: tank firing.
     * Verifies that tanks can fire bullets correctly.
     */
    @Test
    public void testTankFiring() {
        // Create a tank at position (100, 100) with 50 health
        Tank tank = new Tank(100, 100, 50);
        
        // Fire a bullet
        Bullet bullet = tank.fire();
        
        // Verify bullet was created
        assertNotNull(bullet, "Bullet should be created when tank fires");
        
        // Verify bullet properties
        assertEquals(100, bullet.getX(), "Bullet X position should match tank's X");
        assertEquals(100, bullet.getY(), "Bullet Y position should match tank's Y");
        assertEquals(10, bullet.getDamage(), "Bullet damage should match tank's damage");
    }
}