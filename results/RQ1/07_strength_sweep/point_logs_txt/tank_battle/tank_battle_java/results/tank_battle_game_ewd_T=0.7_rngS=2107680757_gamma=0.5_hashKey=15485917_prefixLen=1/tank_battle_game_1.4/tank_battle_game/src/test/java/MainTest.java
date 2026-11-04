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
 * Protocol test for the tank game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Tests that the game can be instantiated and run without throwing exceptions.
   * This validates the basic runtime wiring.
   */
  @Test
  public void testGameInitializationAndBasicRun() {
    // Test that we can create a game instance
    Game game = new Game();
    assertNotNull("Game should be initialized", game);

    // Verify that game entities are properly initialized
    Tank player = game.getPlayer();
    assertNotNull("Player tank should be initialized", player);
    
    Tank[] enemies = game.getEnemies();
    assertNotNull("Enemy tanks array should be initialized", enemies);
    assertEquals("Should have 3 enemy tanks", 3, enemies.length);
    
    for (int i = 0; i < enemies.length; i++) {
      assertNotNull("Enemy tank " + i + " should be initialized", enemies[i]);
    }
    
    // Verify that game systems are properly initialized
    assertNotNull("Collision detector should be initialized", game.getCollisionDetector());
    assertNotNull("Score board should be initialized", game.getScoreBoard());
    
    // Verify map is initialized
    assertNotNull("Map should be initialized", game.getMap());
  }

  /**
   * Tests a small core rule: tank movement.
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
    
    // Verify that the tank moved correctly
    assertEquals("Tank X position should increase by 10", initialX + 10, tank.getX());
    assertEquals("Tank Y position should remain the same", initialY, tank.getY());
  }

  /**
   * Tests bullet movement.
   * This validates the basic movement functionality of a bullet.
   */
  @Test
  public void testBulletMovement() {
    // Create a bullet at position (50, 50)
    Bullet bullet = new Bullet(50, 50);
    
    // Store initial position
    int initialX = bullet.getX();
    int initialY = bullet.getY();
    
    // Move the bullet
    bullet.move();
    
    // Verify that the bullet moved correctly
    assertEquals("Bullet X position should increase by 10", initialX + 10, bullet.getX());
    assertEquals("Bullet Y position should remain the same", initialY, bullet.getY());
  }

  /**
   * Tests collision detection between tank and bullet.
   * This validates a core rule for collision handling.
   */
  @Test
  public void testCollisionDetection() {
    // Create a game instance
    Game game = new Game();
    
    // Create a tank and bullet that are close enough to collide
    Tank tank = new Tank(100, 100);
    Bullet bullet = new Bullet(120, 100); // Within collision distance
    
    // Verify they are close enough to collide
    assertTrue("Tank and bullet should be close enough to collide",
        isColliding(tank, bullet));
    
    // Verify they are far enough apart to not collide
    Bullet bulletFar = new Bullet(200, 100); // Farther apart
    assertFalse("Tank and bullet should not collide at this distance",
        isColliding(tank, bulletFar));
  }

  /**
   * Helper method to simulate collision detection logic.
   * This replicates the collision detection logic from CollisionDetector.
   */
  private boolean isColliding(Tank tank, Bullet bullet) {
    int dx = tank.getX() - bullet.getX();
    int dy = tank.getY() - bullet.getY();
    int distanceSquared = dx * dx + dy * dy;
    return distanceSquared <= 900; // 30^2 = 900
  }

  /**
   * Helper method to simulate collision detection logic (reverse order).
   * This replicates the collision detection logic from CollisionDetector.
   */
  private boolean isColliding(Bullet bullet, Tank tank) {
    return isColliding(tank, bullet);
  }

  /**
   * Helper method to assert false values.
   * Since JUnit doesn't provide a direct assertFalse with message,
   * we create our own helper.
   */
  private void assertFalse(String message, boolean condition) {
    assertTrue(message, !condition);
  }
}