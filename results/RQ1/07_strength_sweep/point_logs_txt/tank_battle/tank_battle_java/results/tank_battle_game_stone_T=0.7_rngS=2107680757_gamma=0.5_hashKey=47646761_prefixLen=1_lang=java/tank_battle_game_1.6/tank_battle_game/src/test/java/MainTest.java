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
    public void testGameInitializationAndBasicRun() {
        // Verify that Game can be instantiated without throwing exceptions
        Game game = new Game();
        assertNotNull(game, "Game instance should not be null");

        // Verify that all required components are properly initialized
        assertNotNull(game.getPlayer(), "Player tank should be initialized");
        assertNotNull(game.getEnemies(), "Enemy tanks array should be initialized");
        assertNotNull(game.getBullets(), "Bullets array should be initialized");
        assertNotNull(game.getMap(), "Map should be initialized");
        assertNotNull(game.getCollisionDetector(), "Collision detector should be initialized");
        assertNotNull(game.getScoreBoard(), "Score board should be initialized");
    }

    /**
     * Tests core collision detection rule.
     * Verifies that collision detection works for a simple case.
     */
    @Test
    public void testSimpleCollisionDetection() {
        // Create a simple scenario for testing
        Tank player = new Tank(100, 100);
        Tank enemy = new Tank(110, 110);  // Close enough to collide
        Bullet bullet = new Bullet(105, 105);  // Positioned to hit the enemy

        // Create arrays to pass to collision detector
        Bullet[] bullets = {bullet};
        Tank[] enemies = {enemy};
        Tank playerTank = player;

        // Create collision detector
        CollisionDetector detector = new CollisionDetector();

        // Verify initial state
        assertEquals(100, player.getHealth(), "Player health should start at 100");
        assertEquals(100, enemy.getHealth(), "Enemy health should start at 100");

        // Run collision detection
        detector.detectCollisions(bullets, enemies, playerTank);

        // Verify that collision was detected and handled
        // Enemy should take damage, bullet should be removed
        assertEquals(90, enemy.getHealth(), "Enemy should have taken 10 damage");
        assertNull(bullets[0], "Bullet should be removed after collision");
    }

    /**
     * Tests that basic tank movement works.
     */
    @Test
    public void testTankMovement() {
        Tank tank = new Tank(50, 50);
        int initialX = tank.getX();
        int initialY = tank.getY();

        // Move the tank
        tank.move();

        // Verify that tank moved (coordinates should change)
        assertNotEquals(initialX, tank.getX(), "Tank X coordinate should change after move");
        assertNotEquals(initialY, tank.getY(), "Tank Y coordinate should change after move");
    }

    /**
     * Tests that bullets can be fired and moved.
     */
    @Test
    public void testBulletFiringAndMovement() {
        Tank tank = new Tank(100, 100);
        Bullet bullet = tank.fire();

        assertNotNull(bullet, "Bullet should be created when firing");
        assertEquals(100, bullet.getX(), "Bullet should start at tank's X position");
        assertEquals(100, bullet.getY(), "Bullet should start at tank's Y position");

        // Move the bullet
        bullet.move();

        // Verify bullet moved upward (as per implementation)
        assertEquals(100, bullet.getX(), "Bullet X should remain unchanged");
        assertEquals(95, bullet.getY(), "Bullet Y should decrease by 5");
    }

    /**
     * Tests that map boundaries are correctly defined.
     */
    @Test
    public void testMapBoundaries() {
        Map map = new Map();

        // Test default map boundaries
        assertEquals(0, map.getX(), "Default map X should be 0");
        assertEquals(0, map.getY(), "Default map Y should be 0");
        assertEquals(800, map.getWidth(), "Default map width should be 800");
        assertEquals(600, map.getHeight(), "Default map height should be 600");

        // Test boundary checking
        assertTrue(map.isWithinBoundaries(400, 300), "Point inside map should be within boundaries");
        assertFalse(map.isWithinBoundaries(-10, 300), "Point outside left edge should not be within boundaries");
        assertFalse(map.isWithinBoundaries(810, 300), "Point outside right edge should not be within boundaries");
        assertFalse(map.isWithinBoundaries(400, -10), "Point outside top edge should not be within boundaries");
        assertFalse(map.isWithinBoundaries(400, 610), "Point outside bottom edge should not be within boundaries");
    }

    /**
     * Tests that score board updates correctly.
     */
    @Test
    public void testScoreBoardUpdate() {
        ScoreBoard scoreBoard = new ScoreBoard();
        assertEquals(0, scoreBoard.getScore(), "Score should start at 0");

        // Update score
        scoreBoard.updateScore();
        assertEquals(1, scoreBoard.getScore(), "Score should increase by 1");

        // Update score again
        scoreBoard.updateScore();
        assertEquals(2, scoreBoard.getScore(), "Score should increase by another 1");
    }
}