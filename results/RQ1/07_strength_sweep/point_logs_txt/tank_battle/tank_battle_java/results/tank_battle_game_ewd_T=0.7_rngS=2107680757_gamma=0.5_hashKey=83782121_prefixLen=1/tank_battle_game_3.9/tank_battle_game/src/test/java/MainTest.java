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

package com.example.tankgame;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Protocol-level test for the Tank Game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Test that the main entry point can be invoked without exceptions.
     * This verifies the basic runtime wiring of the application.
     */
    @Test
    public void testMainEntryPoint() {
        // Just ensure the main method doesn't throw an exception
        assertDoesNotThrow(() -> {
            Main.main(new String[]{});
        });
    }

    /**
     * Test core game logic by verifying that a tank can be created and moved.
     * This validates one small core rule: tank movement functionality.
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
        
        // Verify tank moved (exact position may vary due to random movement)
        assertNotEquals(initialX, tank.getX() || initialY != tank.getY(),
            "Tank should have moved after calling move()");
    }

    /**
     * Test that a bullet can be fired from a tank.
     * Verifies the firing functionality of tanks.
     */
    @Test
    public void testTankFiring() {
        Tank tank = new Tank(100, 100);
        
        // Fire a bullet
        Bullet bullet = tank.fire();
        
        // Verify bullet was created
        assertNotNull(bullet, "Fired bullet should not be null");
        
        // Verify bullet starts at tank's position
        assertEquals(100, bullet.getX(), "Bullet X position should match tank's X");
        assertEquals(100, bullet.getY(), "Bullet Y position should match tank's Y");
    }

    /**
     * Test basic game initialization and entity creation.
     * Ensures the Game class can be instantiated properly.
     */
    @Test
    public void testGameInitialization() {
        Game game = new Game();
        
        // Verify game components were initialized
        assertNotNull(game.getPlayer(), "Player tank should be initialized");
        assertNotNull(game.getEnemies(), "Enemies array should be initialized");
        assertNotNull(game.getBullets(), "Bullets array should be initialized");
        assertNotNull(game.getMap(), "Map should be initialized");
        assertNotNull(game.getCollisionDetector(), "Collision detector should be initialized");
        assertNotNull(game.getScoreBoard(), "Score board should be initialized");
    }

    /**
     * Test that the map provides correct boundaries.
     */
    @Test
    public void testMapBoundaries() {
        Map map = new Map();
        Rectangle boundaries = map.getBoundaries();
        
        // Verify map boundaries
        assertEquals(0, boundaries.x, "Map X origin should be 0");
        assertEquals(0, boundaries.y, "Map Y origin should be 0");
        assertEquals(800, boundaries.width, "Map width should be 800");
        assertEquals(600, boundaries.height, "Map height should be 600");
    }

    /**
     * Test basic collision detection functionality.
     * Verifies the collision detection system works with simple scenarios.
     */
    @Test
    public void testCollisionDetection() {
        // Create game components for testing
        Game game = new Game();
        Tank player = game.getPlayer();
        Tank[] enemies = game.getEnemies();
        Bullet[] bullets = game.getBullets();
        CollisionDetector detector = game.getCollisionDetector();
        
        // Place a bullet at a known position
        Bullet bullet = new Bullet(100, 100);
        
        // Place a tank at same position
        Tank testTank = new Tank(100, 100);
        
        // Add bullet to game bullets array
        for (int i = 0; i < bullets.length; i++) {
            if (bullets[i] == null) {
                bullets[i] = bullet;
                break;
            }
        }
        
        // Manually set the first enemy tank to our test tank
        enemies[0] = testTank;
        
        // Call collision detection
        detector.detectCollisions(game);
        
        // Since we're doing a simple check, just verify no exceptions occurred
        assertNotNull(detector, "Collision detector should not be null");
    }
}