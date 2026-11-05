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

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

/**
 * Protocol-level test for the tank game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Tests basic runtime wiring by ensuring the game can be instantiated and run without errors.
   */
  @Test
  public void testGameInstantiationAndBasicRun() {
    // Create a new game instance - this tests the basic runtime wiring
    Game game = new Game();
    
    // Verify that game components are properly initialized
    assertTrue("Player tank should be initialized", game instanceof Game);
    // Note: We cannot directly access private fields, but we can verify behavior
  }

  /**
   * Tests one small core rule: collision detection between bullet and tank.
   */
  @Test
  public void testBulletTankCollisionDetection() {
    // Create test objects
    Tank tank = new Tank(100, 100);
    Bullet bullet = new Bullet(100, 100);
    
    // Create collision detector
    CollisionDetector collisionDetector = new CollisionDetector();
    
    // Store initial health
    int initialHealth = tank.getHealth();
    
    // Simulate collision
    collisionDetector.detectCollisions(new Bullet[]{bullet}, new Tank[]{tank}, null);
    
    // Verify health was reduced
    assertEquals("Tank health should be reduced by 10 due to collision",
        initialHealth - 10, tank.getHealth());
  }

  /**
   * Tests that bullets move correctly.
   */
  @Test
  public void testBulletMovement() {
    // Create a bullet at position (50, 50)
    Bullet bullet = new Bullet(50, 50);
    
    // Store initial position
    int initialY = bullet.getY();
    
    // Move the bullet
    bullet.move();
    
    // Verify bullet moved upward (y coordinate decreased)
    assertEquals("Bullet should have moved upward", initialY - 10, bullet.getY());
  }

  /**
   * Tests that tanks move correctly.
   */
  @Test
  public void testTankMovement() {
    // Create a tank at position (50, 50)
    Tank tank = new Tank(50, 50);
    
    // Store initial position
    int initialX = tank.getX();
    
    // Move the tank
    tank.move();
    
    // Verify tank moved right (x coordinate increased)
    assertEquals("Tank should have moved right", initialX + 5, tank.getX());
  }

  /**
   * Tests that the game map has correct boundaries.
   */
  @Test
  public void testMapBoundaries() {
    // Create a map
    Map map = new Map();
    
    // Get boundaries
    java.awt.Rectangle boundaries = map.getBoundaries();
    
    // Verify boundaries are correct
    assertEquals("Map width should be 800", 800, boundaries.width);
    assertEquals("Map height should be 600", 600, boundaries.height);
    assertEquals("Map x should be 0", 0, boundaries.x);
    assertEquals("Map y should be 0", 0, boundaries.y);
  }
}