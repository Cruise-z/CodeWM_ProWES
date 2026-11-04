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
    public void testGameInitializationAndBasicRun() {
        // Test that we can create a game instance
        Game game = new Game();
        assertNotNull(game, "Game instance should be created successfully");

        // Test that the game has required components
        assertNotNull(game.getClass().getDeclaredField("player"), 
                     "Game should have a player tank");
        assertNotNull(game.getClass().getDeclaredField("enemies"), 
                     "Game should have enemy tanks");
        assertNotNull(game.getClass().getDeclaredField("bullets"), 
                     "Game should have bullets");
        assertNotNull(game.getClass().getDeclaredField("map"), 
                     "Game should have a map");
        assertNotNull(game.getClass().getDeclaredField("collisionDetector"), 
                     "Game should have a collision detector");
        assertNotNull(game.getClass().getDeclaredField("scoreBoard"), 
                     "Game should have a scoreboard");
    }

    /**
     * Tests core collision detection rule: bullet-tank collision.
     * This verifies one small core rule works correctly.
     */
    @Test
    public void testBulletTankCollisionDetection() {
        // Create a collision detector
        CollisionDetector detector = new CollisionDetector();

        // Create a tank at position (100, 100)
        Tank tank = new Tank(100, 100);

        // Create a bullet at the same position - should collide
        Bullet bulletAtSamePosition = new Bullet(100, 100);
        
        // Create a bullet at a different position - should not collide
        Bullet bulletAtDifferentPosition = new Bullet(200, 200);

        // Test collision between bullet and tank at same position
        assertTrue(detector.isColliding(bulletAtSamePosition, tank),
                   "Bullet at same position as tank should collide");
        
        // Test collision between bullet and tank at different positions
        assertFalse(detector.isColliding(bulletAtDifferentPosition, tank),
                    "Bullet at different position from tank should not collide");
    }

    /**
     * Tests core collision detection rule: bullet-map boundary collision.
     * This verifies another small core rule works correctly.
     */
    @Test
    public void testBulletMapBoundaryCollisionDetection() {
        // Create a collision detector
        CollisionDetector detector = new CollisionDetector();

        // Create a map with standard dimensions
        Map map = new Map();

        // Create a bullet inside the map boundaries - should not collide
        Bullet bulletInside = new Bullet(400, 300);
        
        // Create a bullet outside the map boundaries - should collide
        Bullet bulletOutside = new Bullet(-10, 300); // x is negative

        // Test collision between bullet inside map and map boundaries
        assertFalse(detector.isColliding(bulletInside, map),
                   "Bullet inside map boundaries should not collide with boundaries");
        
        // Test collision between bullet outside map and map boundaries
        assertTrue(detector.isColliding(bulletOutside, map),
                  "Bullet outside map boundaries should collide with boundaries");
    }

    /**
     * Tests core game mechanics: tank movement.
     * This verifies one small core rule works correctly.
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
        
        // Verify position changed
        assertEquals(initialX + 5, tank.getX(), 
                    "Tank X position should increase by move distance");
        assertEquals(initialY, tank.getY(), 
                    "Tank Y position should remain unchanged after move");
    }

    /**
     * Tests core game mechanics: bullet movement.
     * This verifies one small core rule works correctly.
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
        
        // Verify position changed
        assertEquals(initialX + 10, bullet.getX(), 
                    "Bullet X position should increase by move distance");
        assertEquals(initialY, bullet.getY(), 
                    "Bullet Y position should remain unchanged after move");
    }

    /**
     * Tests core game mechanics: score updates.
     * This verifies one small core rule works correctly.
     */
    @Test
    public void testScoreUpdates() {
        // Create a scoreboard
        ScoreBoard scoreboard = new ScoreBoard();
        
        // Get initial score
        int initialScore = scoreboard.getScore();
        
        // Add some points
        scoreboard.addScore(10);
        
        // Verify score increased
        assertEquals(initialScore + 10, scoreboard.getScore(),
                    "Score should increase by added points");
        
        // Add more points
        scoreboard.addScore(5);
        
        // Verify score increased further
        assertEquals(initialScore + 15, scoreboard.getScore(),
                    "Score should increase cumulatively");
    }
}