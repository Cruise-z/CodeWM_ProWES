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
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

/**
 * Protocol-level test for the tank game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Tests that the game can be instantiated and run without throwing exceptions.
   * This validates the basic runtime wiring of the system.
   */
  @Test
  public void testGameInitializationAndBasicRun() {
    // Verify that Game can be instantiated
    Game game = new Game();
    assertNotNull("Game should be instantiated successfully", game);

    // Verify that all core entities are initialized
    assertNotNull("Player tank should be initialized", game.getPlayer());
    assertNotNull("Enemies array should be initialized", game.getEnemies());
    assertNotNull("Bullets array should be initialized", game.getBullets());
    assertNotNull("Map should be initialized", game.getMap());
    assertNotNull("Collision detector should be initialized", game.getCollisionDetector());
    assertNotNull("Score board should be initialized", game.getScoreBoard());
  }

  /**
   * Tests core collision detection logic with a simple scenario.
   * This validates one small core rule: bullet-out-of-bounds removal.
   */
  @Test
  public void testBulletOutOfBoundsRemoval() {
    // Setup
    Game game = new Game();
    Tank player = game.getPlayer();
    Bullet[] bullets = game.getBullets();
    Map map = game.getMap();

    // Fire a bullet from player
    Bullet playerBullet = player.fire();
    assertNotNull("Player should be able to fire a bullet", playerBullet);

    // Add bullet to the bullets array
    for (int i = 0; i < bullets.length; i++) {
      if (bullets[i] == null) {
        bullets[i] = playerBullet;
        break;
      }
    }

    // Simulate bullet moving out of bounds
    // We need to directly manipulate the bullet's position to test the collision logic
    // Since Bullet.move() moves upward (y decreases), we'll set y to be below the map
    playerBullet.setY(-10); // Position the bullet above the top boundary

    // Get the map boundaries
    Map.Rectangle boundaries = map.getBoundaries();

    // Verify bullet is initially in the array
    boolean found = false;
    for (Bullet b : bullets) {
      if (b == playerBullet) {
        found = true;
        break;
      }
    }
    assertTrue("Bullet should be in the bullets array", found);

    // Run collision detection (this simulates what happens in the game loop)
    game.getCollisionDetector().detectCollisions(
        player, game.getEnemies(), bullets, map);

    // Verify bullet was removed from the array because it went out of bounds
    boolean stillInArray = false;
    for (Bullet b : bullets) {
      if (b == playerBullet) {
        stillInArray = true;
        break;
      }
    }
    assertFalse("Bullet should have been removed after going out of bounds", stillInArray);
  }

  /**
   * Helper method to assert that a condition is false.
   * This is a workaround since JUnit 4 doesn't have assertFalse directly.
   */
  private void assertFalse(String message, boolean condition) {
    assertEquals(message, false, condition);
  }
}