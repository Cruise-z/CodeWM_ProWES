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
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

/**
 * Protocol-level test for the Tank Game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Tests that the game can be instantiated and run without exceptions.
   * This verifies basic runtime wiring.
   */
  @Test
  public void testGameInitializationAndBasicRun() {
    // Create a new Game instance to start the game
    Game game = new Game();
    
    // Verify that the game was initialized correctly
    assertNotNull(game);
    assertNotNull(game.getPlayer());
    assertNotNull(game.getMap());
    assertNotNull(game.getCollisionDetector());
    assertNotNull(game.getScoreBoard());
    
    // Verify that enemies were initialized
    Tank[] enemies = game.getEnemies();
    assertNotNull(enemies);
    assertEquals(10, enemies.length);
    
    // Verify that bullets array was initialized
    Bullet[] bullets = game.getBullets();
    assertNotNull(bullets);
    assertEquals(100, bullets.length);
  }

  /**
   * Tests a small core rule: collision detection between tank and bullet.
   * This verifies the collision detection logic works as expected.
   */
  @Test
  public void testCollisionDetection() {
    // Create a game instance
    Game game = new Game();
    
    // Create a tank at a known position
    Tank testTank = new Tank(100, 100, 50);
    
    // Create a bullet that should collide with the tank
    Bullet collidingBullet = new Bullet(105, 105, 10);
    
    // Create a bullet that should not collide with the tank
    Bullet nonCollidingBullet = new Bullet(200, 200, 10);
    
    // Add the tank and bullets to the game for testing
    game.getPlayer().setHealth(testTank.getHealth());
    
    // Manually add bullets to the game's bullet array
    game.addBullet(collidingBullet);
    game.addBullet(nonCollidingBullet);
    
    // Run collision detection
    game.getCollisionDetector().detectCollisions(game);
    
    // Check that the collision occurred and health was reduced
    assertTrue(testTank.getHealth() < 50); // Health should have decreased
    
    // Verify that the collision happened by checking if the bullet was removed
    Bullet[] bullets = game.getBullets();
    boolean foundCollidingBullet = false;
    for (Bullet bullet : bullets) {
      if (bullet == collidingBullet) {
        foundCollidingBullet = true;
        break;
      }
    }
    assertFalse(foundCollidingBullet); // Bullet should have been removed
  }

  /**
   * Helper method to assert that an object is not null.
   * This avoids importing additional libraries for basic assertions.
   */
  private void assertNotNull(Object obj) {
    assertTrue(obj != null, "Object should not be null");
  }
}