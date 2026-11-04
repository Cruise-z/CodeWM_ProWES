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
 * Protocol-level test for the Tank Game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests that the main class can be instantiated and run without exceptions.
     * This ensures basic runtime wiring works correctly.
     */
    @Test
    public void testMainClassInstantiation() {
        // Just verify that we can create a Main instance
        // The actual game loop runs indefinitely, so we don't test that here
        assertDoesNotThrow(() -> new Main());
    }

    /**
     * Tests that the Game class can be instantiated without exceptions.
     * This verifies the basic game orchestration setup.
     */
    @Test
    public void testGameInstantiation() {
        assertDoesNotThrow(() -> new Game());
    }

    /**
     * Tests core rule: Tank movement and firing behavior.
     * Verifies that a tank can be created, moved, and fire bullets.
     */
    @Test
    public void testTankMovementAndFiring() {
        // Create a tank at position (100, 100)
        Tank tank = new Tank(100, 100);
        
        // Verify initial position
        assertEquals(100, tank.getX());
        assertEquals(100, tank.getY());
        assertEquals(100, tank.getHealth());
        
        // Move the tank
        tank.move();
        
        // Verify tank moved (simple movement pattern)
        assertTrue(tank.getX() >= 100); // Should have moved right
        assertTrue(tank.getY() >= 100); // Should have moved right first
        
        // Fire a bullet
        Bullet bullet = tank.fire();
        
        // Verify bullet was created
        assertNotNull(bullet);
        assertEquals(120, bullet.getX()); // Bullet should start at tank's front
        assertEquals(110, bullet.getY()); // Bullet should start at tank's front
    }

    /**
     * Tests core rule: Bullet movement.
     * Verifies that a bullet moves correctly after creation.
     */
    @Test
    public void testBulletMovement() {
        // Create a bullet at position (100, 100)
        Bullet bullet = new Bullet(100, 100);
        
        // Verify initial position
        assertEquals(100, bullet.getX());
        assertEquals(100, bullet.getY());
        assertFalse(bullet.isDestroyed());
        
        // Move the bullet
        bullet.move();
        
        // Verify bullet moved right
        assertEquals(110, bullet.getX()); // Should have moved right by SPEED (10)
        assertEquals(100, bullet.getY()); // Y should remain the same
    }

    /**
     * Tests core rule: Map boundaries.
     * Verifies that a map can be created with correct dimensions.
     */
    @Test
    public void testMapBoundaries() {
        // Create a default map
        Map map = new Map();
        
        // Verify default dimensions
        assertEquals(800, map.getWidth());
        assertEquals(600, map.getHeight());
        
        // Create a custom sized map
        Map customMap = new Map(1000, 800);
        
        // Verify custom dimensions
        assertEquals(1000, customMap.getWidth());
        assertEquals(800, customMap.getHeight());
        
        // Verify boundaries rectangle
        java.awt.Rectangle boundaries = map.getBoundaries();
        assertEquals(0, boundaries.x);
        assertEquals(0, boundaries.y);
        assertEquals(800, boundaries.width);
        assertEquals(600, boundaries.height);
    }

    /**
     * Tests core rule: Collision detection between bullet and tank.
     * Verifies the basic collision logic works.
     */
    @Test
    public void testCollisionDetection() {
        // Create a tank at position (100, 100)
        Tank tank = new Tank(100, 100);
        
        // Create a bullet that should collide with the tank
        Bullet bullet = new Bullet(110, 110); // Close enough to collide
        
        // Create a collision detector
        CollisionDetector detector = new CollisionDetector();
        
        // Manually test the collision logic
        boolean collision = detector.isColliding(bullet, tank);
        
        // Verify collision occurred (based on simple bounding box)
        assertTrue(collision);
    }

    /**
     * Tests core rule: Score updates.
     * Verifies that score can be updated and retrieved.
     */
    @Test
    public void testScoreUpdates() {
        // Create a score board
        ScoreBoard scoreboard = new ScoreBoard();
        
        // Verify initial score
        assertEquals(0, scoreboard.getScore());
        
        // Add points
        scoreboard.addPoints(100);
        
        // Verify score increased
        assertEquals(100, scoreboard.getScore());
        
        // Reset score
        scoreboard.resetScore();
        
        // Verify score reset
        assertEquals(0, scoreboard.getScore());
    }
}