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
     * This covers the basic runtime wiring.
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
        
        // Store initial position
        int initialX = bullet.getX();
        int initialY = bullet.getY();
        
        // Move the bullet
        bullet.move();
        
        // Verify bullet moved correctly (should move right by 15 units)
        assertEquals(initialX + 15, bullet.getX(), "Bullet should move right by 15 units");
        assertEquals(initialY, bullet.getY(), "Bullet should not move vertically");
    }

    /**
     * Tests tank movement.
     * Verifies that tanks move correctly when moved.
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
        
        // Verify tank moved correctly (should move right by 10 units)
        assertEquals(initialX + 10, tank.getX(), "Tank should move right by 10 units");
        assertEquals(initialY, tank.getY(), "Tank should not move vertically");
    }

    /**
     * Tests that a tank can fire a bullet.
     * Verifies the firing mechanism works correctly.
     */
    @Test
    public void testTankFiring() {
        // Create a tank at position (100, 100)
        Tank tank = new Tank(100, 100);
        
        // Fire a bullet
        Bullet bullet = tank.fire();
        
        // Verify that a bullet was created
        assertNotNull(bullet, "Firing should create a bullet");
        
        // Verify bullet starts at tank's position
        assertEquals(tank.getX(), bullet.getX(), "Bullet should start at tank's x position");
        assertEquals(tank.getY(), bullet.getY(), "Bullet should start at tank's y position");
    }
}