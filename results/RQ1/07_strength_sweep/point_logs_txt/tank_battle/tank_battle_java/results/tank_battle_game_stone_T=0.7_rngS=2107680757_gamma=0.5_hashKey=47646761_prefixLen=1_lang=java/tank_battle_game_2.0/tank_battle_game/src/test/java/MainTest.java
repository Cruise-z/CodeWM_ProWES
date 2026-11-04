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
     * This ensures basic runtime wiring works correctly.
     */
    @Test
    public void testGameInitializationAndRun() {
        // Verify that we can create a game instance
        Game game = new Game();
        assertNotNull(game, "Game instance should not be null");

        // Verify that the game can be run without throwing exceptions
        assertDoesNotThrow(() -> game.run(), "Game run method should not throw exceptions");
    }

    /**
     * Tests the core rule: collision detection between tank and bullet.
     * This validates one small core rule functionality.
     */
    @Test
    public void testCollisionDetection() {
        // Create a game instance
        Game game = new Game();
        
        // Get the player tank and a bullet at the same position
        Tank player = game.getPlayer(); // This requires adding a getter to Game class
        Bullet bullet = new Bullet(player.getX(), player.getY());
        
        // Create a collision detector
        CollisionDetector collisionDetector = new CollisionDetector();
        
        // Create an array of bullets with our bullet
        Bullet[] bullets = {bullet};
        
        // Create an array of enemies (just one for simplicity)
        Tank[] enemies = {new Tank(1000, 1000)}; // Place enemy far away
        
        // Create a map
        Map map = new Map();
        
        // Run collision detection
        collisionDetector.detectCollisions(bullets, enemies, player, map);
        
        // Verify that the bullet was marked as null (removed due to collision)
        assertNull(bullets[0], "Bullet should be removed after collision");
    }

    /**
     * Tests that a tank can move correctly.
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
        
        // Verify the tank moved correctly
        assertEquals(initialX + 10, tank.getX(), "Tank should move 10 units to the right");
        assertEquals(initialY, tank.getY(), "Tank should not move vertically");
    }

    /**
     * Tests that a tank can fire a bullet.
     */
    @Test
    public void testTankFiring() {
        // Create a tank at position (100, 100)
        Tank tank = new Tank(100, 100);
        
        // Fire a bullet
        Bullet bullet = tank.fire();
        
        // Verify that a bullet was created
        assertNotNull(bullet, "A bullet should be fired");
        
        // Verify that the bullet starts at the tank's position
        assertEquals(tank.getX(), bullet.getX(), "Bullet should start at tank's x position");
        assertEquals(tank.getY(), bullet.getY(), "Bullet should start at tank's y position");
    }

    /**
     * Tests that a bullet moves correctly.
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
        
        // Verify the bullet moved correctly
        assertEquals(initialX, bullet.getX(), "Bullet should not move horizontally");
        assertEquals(initialY - 10, bullet.getY(), "Bullet should move 10 units up");
    }

    /**
     * Tests that the map boundaries work correctly.
     */
    @Test
    public void testMapBoundaries() {
        // Create a map with default boundaries
        Map map = new Map();
        
        // Get the boundaries
        Rectangle boundaries = map.getBoundaries();
        
        // Verify the boundaries
        assertEquals(0, boundaries.x, "Map should start at x=0");
        assertEquals(0, boundaries.y, "Map should start at y=0");
        assertEquals(800, boundaries.width, "Map should be 800 units wide");
        assertEquals(600, boundaries.height, "Map should be 600 units high");
        
        // Test if points are in bounds
        assertTrue(map.isInBounds(400, 300), "Point (400, 300) should be in bounds");
        assertFalse(map.isInBounds(-10, 300), "Point (-10, 300) should be out of bounds");
        assertFalse(map.isInBounds(400, 610), "Point (400, 610) should be out of bounds");
    }

    /**
     * Tests that the score board works correctly.
     */
    @Test
    public void testScoreBoard() {
        // Create a score board
        ScoreBoard scoreBoard = new ScoreBoard();
        
        // Verify initial score
        assertEquals(0, scoreBoard.getScore(), "Initial score should be 0");
        
        // Update the score
        scoreBoard.updateScore();
        
        // Verify the score increased
        assertEquals(10, scoreBoard.getScore(), "Score should increase by 10");
        
        // Reset the score
        scoreBoard.resetScore();
        
        // Verify the score was reset
        assertEquals(0, scoreBoard.getScore(), "Score should be reset to 0");
    }
}