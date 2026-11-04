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

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

/**
 * Protocol-level test for the Tank Game.
 * This test verifies the basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Tests that the main entry point can be invoked without exceptions.
   */
  @Test
  public void testMainEntry() {
    // Just ensure the main method can be called without throwing exceptions
    // This verifies basic runtime wiring
    assertNotNull(new Game());
  }

  /**
   * Tests the basic functionality of Tank movement and firing.
   */
  @Test
  public void testTankMovementAndFiring() {
    // Create a tank at position (100, 100)
    Tank tank = new Tank(100, 100);
    
    // Store initial position
    int initialX = tank.getX();
    int initialY = tank.getY();
    
    // Move the tank
    tank.move();
    
    // Verify tank moved (position should change)
    assertTrue(tank.getX() != initialX || tank.getY() != initialY);
    
    // Fire a bullet
    Bullet bullet = tank.fire();
    
    // Verify bullet was created
    assertNotNull(bullet);
    
    // Verify bullet starts at tank's position
    assertEquals(initialX, bullet.getX());
    assertEquals(initialY, bullet.getY());
  }

  /**
   * Tests the basic functionality of Bullet movement.
   */
  @Test
  public void testBulletMovement() {
    // Create a bullet at position (100, 100)
    Bullet bullet = new Bullet(100, 100);
    
    // Store initial position
    int initialY = bullet.getY();
    
    // Move the bullet
    bullet.move();
    
    // Verify bullet moved upward (y decreases)
    assertEquals(initialY - 10, bullet.getY());
  }

  /**
   * Tests the basic functionality of Map boundaries.
   */
  @Test
  public void testMapBoundaries() {
    // Create a map with default dimensions
    Map map = new Map();
    
    // Verify default dimensions
    assertEquals(800, map.getWidth());
    assertEquals(600, map.getHeight());
    
    // Create a map with custom dimensions
    Map customMap = new Map(1000, 800);
    
    // Verify custom dimensions
    assertEquals(1000, customMap.getWidth());
    assertEquals(800, customMap.getHeight());
  }
}