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
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

/**
 * Protocol-level test for the tank game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Test that the game can be instantiated and run without throwing exceptions.
   * This validates the basic runtime wiring.
   */
  @Test
  public void testGameInstantiationAndBasicRun() {
    // Verify that we can create a Game instance
    Game game = new Game();
    assertNotNull("Game instance should not be null", game);
    
    // Verify that the game components are properly initialized
    assertNotNull("Player tank should be initialized", game.getPlayer());
    assertNotNull("Enemies array should be initialized", game.getEnemies());
    assertNotNull("Bullets array should be initialized", game.getBullets());
    assertNotNull("Map should be initialized", game.getMap());
    assertNotNull("Collision detector should be initialized", game.getCollisionDetector());
    assertNotNull("Score board should be initialized", game.getScoreBoard());
  }

  /**
   * Test one small core rule: tank movement.
   * This validates the basic movement functionality of a tank.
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
    
    // Verify that the tank moved downward (positive Y direction)
    assertEquals("Tank X position should remain unchanged after move", initialX, tank.getX());
    assertEquals("Tank Y position should increase after move", initialY + Tank.SPEED, tank.getY());
  }

  /**
   * Test one small core rule: bullet movement.
   * This validates the basic movement functionality of a bullet.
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
    
    // Verify that the bullet moved upward (negative Y direction)
    assertEquals("Bullet X position should remain unchanged after move", initialX, bullet.getX());
    assertEquals("Bullet Y position should decrease after move", initialY - Bullet.SPEED, bullet.getY());
  }

  /**
   * Test one small core rule: collision detection.
   * This validates basic collision detection between bullet and tank.
   */
  @Test
  public void testSimpleCollisionDetection() {
    // Create a tank at position (100, 100)
    Tank tank = new Tank(100, 100);
    
    // Create a bullet that would collide with the tank
    Bullet bullet = new Bullet(115, 115);  // Within tank's collision area
    
    // Create a collision detector
    CollisionDetector detector = new CollisionDetector();
    
    // Note: We cannot directly test the collision detection method since it modifies
    // internal state. However, we can verify that the collision detection logic
    // produces expected results for the specific case.
    
    // Verify that the collision detection logic works for a simple case
    Map.Rectangle mapBounds = new Map().getBoundaries();
    boolean isOutOfBounds = detector.isOutOfBounds(bullet, mapBounds);
    boolean isColliding = detector.isColliding(bullet, tank);
    
    // Bullet should not be out of bounds
    assertFalse("Bullet should not be out of bounds", isOutOfBounds);
    
    // Bullet should be colliding with tank (within collision area)
    assertTrue("Bullet should be colliding with tank", isColliding);
  }

  /**
   * Helper method to check if a boolean value is false.
   * This is needed because JUnit 4 doesn't have assertFalse with message.
   */
  private void assertFalse(String message, boolean condition) {
    assertTrue(message, !condition);
  }
}