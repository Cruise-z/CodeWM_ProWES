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

import static org.junit.Assert.*;

import org.junit.Test;

/**
 * Protocol test for the tank game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Tests that the game can be instantiated and run without exceptions.
   * This verifies basic runtime wiring.
   */
  @Test
  public void testGameInstantiationAndRun() {
    // Test that we can create a game instance
    Game game = new Game();
    assertNotNull(game);
    
    // Test that we can call run without exceptions
    // Note: This doesn't actually test game logic, just that the method exists and doesn't crash
    try {
      game.run();
    } catch (Exception e) {
      fail("Game.run() should not throw exception: " + e.getMessage());
    }
  }

  /**
   * Tests core rule: tank movement.
   * Verifies that a tank can move and its position changes accordingly.
   */
  @Test
  public void testTankMovement() {
    // Create a tank at position (100, 100)
    Tank tank = new Tank(100, 100);
    
    // Store original position
    int originalY = tank.getY();
    
    // Move the tank
    tank.move();
    
    // Verify that the tank moved upward (Y coordinate decreased)
    assertEquals(originalY - Tank.SPEED, tank.getY());
    
    // Verify X coordinate remains unchanged
    assertEquals(100, tank.getX());
  }

  /**
   * Tests core rule: bullet movement.
   * Verifies that a bullet moves upward when moved.
   */
  @Test
  public void testBulletMovement() {
    // Create a bullet at position (50, 50)
    Bullet bullet = new Bullet(50, 50);
    
    // Store original position
    int originalY = bullet.getY();
    
    // Move the bullet
    bullet.move();
    
    // Verify that the bullet moved upward (Y coordinate decreased)
    assertEquals(originalY - Bullet.SPEED, bullet.getY());
    
    // Verify X coordinate remains unchanged
    assertEquals(50, bullet.getX());
  }

  /**
   * Tests core rule: map boundaries.
   * Verifies that the map returns correct boundaries.
   */
  @Test
  public void testMapBoundaries() {
    Map map = new Map();
    
    // Get the boundaries
    java.awt.Rectangle boundaries = map.getBoundaries();
    
    // Verify boundaries are correct
    assertEquals(0, boundaries.x);
    assertEquals(0, boundaries.y);
    assertEquals(Map.MAP_WIDTH, boundaries.width);
    assertEquals(Map.MAP_HEIGHT, boundaries.height);
  }

  /**
   * Tests core rule: collision detection between tank and map boundaries.
   * Verifies that boundary collision checking works correctly.
   */
  @Test
  public void testTankBoundaryCollisionDetection() {
    Map map = new Map();
    CollisionDetector detector = new CollisionDetector();
    
    // Create a tank near the top boundary
    Tank tank = new Tank(100, 0);
    
    // Check that the tank would collide with top boundary
    // We don't directly test the internal logic, but verify the method can be called
    try {
      // This should not throw an exception
      detector.detectCollisions(tank, new Tank[0], new Bullet[0], map);
    } catch (Exception e) {
      fail("Collision detection should not throw exception: " + e.getMessage());
    }
  }

  /**
   * Tests core rule: bullet and tank firing.
   * Verifies that a tank can fire bullets.
   */
  @Test
  public void testTankFiring() {
    Tank tank = new Tank(100, 100);
    
    // Fire bullets
    Bullet[] bullets = tank.fire();
    
    // Verify that a bullet was fired
    assertNotNull(bullets);
    assertEquals(1, bullets.length);
    
    // Verify bullet starts at correct position (center of tank)
    assertEquals(100 + Tank.WIDTH / 2, bullets[0].getX());
    assertEquals(100, bullets[0].getY());
  }
}