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
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

/**
 * Protocol-level test for the tank game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Tests that the game can be instantiated and run without throwing exceptions.
   * This validates the basic runtime wiring.
   */
  @Test
  public void testGameInitializationAndBasicRun() {
    // Create a game instance - this should not throw any exceptions
    Game game = new Game();
    
    // Verify that game components are properly initialized
    assertEquals(10, game.getPlayer().getHealth(), "Player health should be initialized correctly");
    
    // Verify that enemies are created
    assertTrue(game.getEnemies().length > 0, "Enemies array should be initialized");
    
    // Verify that map is initialized
    assertNotNull(game.getMap(), "Map should be initialized");
    
    // Verify that collision detector is initialized
    assertNotNull(game.getCollisionDetector(), "Collision detector should be initialized");
    
    // Verify that score board is initialized
    assertNotNull(game.getScoreBoard(), "Score board should be initialized");
  }

  /**
   * Tests a simple core rule: bullet movement.
   * This validates that bullets move correctly after being fired.
   */
  @Test
  public void testBulletMovement() {
    // Create a tank and fire a bullet
    Tank tank = new Tank(100, 100, 10);
    Bullet bullet = tank.fire();
    
    // Verify bullet was created
    assertNotNull(bullet, "Bullet should be created when tank fires");
    
    // Store initial position
    int initialX = bullet.getX();
    int initialY = bullet.getY();
    
    // Move the bullet
    bullet.move();
    
    // Verify bullet moved correctly
    assertEquals(initialX + Bullet.SPEED, bullet.getX(), 
        "Bullet should move horizontally by its speed");
    assertEquals(initialY, bullet.getY(), 
        "Bullet should not change Y coordinate when moving right");
  }

  /**
   * Tests a simple core rule: collision detection between bullet and tank.
   * This validates that collision detection works for basic scenarios.
   */
  @Test
  public void testCollisionDetection() {
    // Create a tank and a bullet at the same position
    Tank tank = new Tank(100, 100, 10);
    Bullet bullet = new Bullet(100, 100);
    
    // Create a collision detector
    CollisionDetector collisionDetector = new CollisionDetector();
    
    // Verify they collide
    assertTrue(collisionDetector.isColliding(bullet, tank), 
        "Bullet and tank should collide when at the same position");
  }

  /**
   * Helper method to check if an object is not null.
   * This is a simplified version to avoid importing additional libraries.
   */
  private void assertNotNull(Object obj, String message) {
    if (obj == null) {
      throw new AssertionError(message);
    }
  }

  /**
   * Helper method to check if an object is not null.
   * This is a simplified version to avoid importing additional libraries.
   */
  private void assertNotNull(Object obj) {
    if (obj == null) {
      throw new AssertionError("Object should not be null");
    }
  }
}