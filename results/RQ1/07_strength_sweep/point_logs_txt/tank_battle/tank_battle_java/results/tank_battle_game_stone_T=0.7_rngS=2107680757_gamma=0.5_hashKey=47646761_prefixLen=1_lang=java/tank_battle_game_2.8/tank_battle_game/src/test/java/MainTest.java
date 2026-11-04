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
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

/**
 * Protocol-level test for the tank game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Tests that the game can be instantiated and run without exceptions.
   * This verifies basic runtime wiring.
   */
  @Test
  public void testGameInitializationAndBasicRun() {
    // Create a new game instance
    Game game = new Game();
    
    // Verify that all components are properly initialized
    assertNotNull(game.getPlayer(), "Player tank should be initialized");
    assertNotNull(game.getEnemies(), "Enemy tanks array should be initialized");
    assertNotNull(game.getBullets(), "Bullets array should be initialized");
    assertNotNull(game.getMap(), "Map should be initialized");
    assertNotNull(game.getCollisionDetector(), "Collision detector should be initialized");
    assertNotNull(game.getScoreBoard(), "Score board should be initialized");
    
    // Verify that enemies are properly initialized
    Tank[] enemies = game.getEnemies();
    assertEquals(3, enemies.length, "There should be exactly 3 enemies");
    
    for (int i = 0; i < enemies.length; i++) {
      assertNotNull(enemies[i], "Each enemy should be initialized");
    }
    
    // Verify initial player position
    Tank player = game.getPlayer();
    assertEquals(100, player.getX(), "Player should start at x=100");
    assertEquals(100, player.getY(), "Player should start at y=100");
    
    // Verify initial enemy positions
    assertEquals(200, enemies[0].getX(), "First enemy should start at x=200");
    assertEquals(200, enemies[0].getY(), "First enemy should start at y=200");
    
    assertEquals(300, enemies[1].getX(), "Second enemy should start at x=300");
    assertEquals(250, enemies[1].getY(), "Second enemy should start at y=250");
    
    assertEquals(400, enemies[2].getX(), "Third enemy should start at x=400");
    assertEquals(300, enemies[2].getY(), "Third enemy should start at y=300");
  }

  /**
   * Tests the core collision detection rule with a simple scenario.
   * Verifies that a bullet fired by the player correctly hits an enemy.
   */
  @Test
  public void testPlayerBulletHitsEnemy() {
    // Create a new game instance
    Game game = new Game();
    
    // Fire a bullet from player
    Tank player = game.getPlayer();
    Bullet playerBullet = player.fire();
    
    // Add the bullet to the game
    game.addBullet(playerBullet);
    
    // Move the bullet to simulate its movement
    playerBullet.move();
    
    // Move the first enemy closer to the bullet
    Tank enemy = game.getEnemies()[0];
    enemy.move(); // Move up
    enemy.move(); // Move up again
    
    // Simulate collision detection
    game.getCollisionDetector().detectCollisions(game);
    
    // Verify that the bullet was removed from the game
    Bullet[] bullets = game.getBullets();
    boolean bulletRemoved = true;
    for (Bullet b : bullets) {
      if (b == playerBullet) {
        bulletRemoved = false;
        break;
      }
    }
    assertTrue(bulletRemoved, "Bullet should be removed after collision");
    
    // Verify that enemy health decreased
    assertEquals(90, enemy.getHealth(), "Enemy health should decrease by 10");
  }

  /**
   * Tests that a bullet that goes out of bounds is properly removed.
   */
  @Test
  public void testBulletOutOfBoundRemoval() {
    // Create a new game instance
    Game game = new Game();
    
    // Create a bullet that starts outside the map
    Bullet bullet = new Bullet(-10, -10);
    
    // Add the bullet to the game
    game.addBullet(bullet);
    
    // Run collision detection to remove out-of-bounds bullets
    game.getCollisionDetector().detectCollisions(game);
    
    // Verify that the bullet was removed
    Bullet[] bullets = game.getBullets();
    boolean bulletFound = false;
    for (Bullet b : bullets) {
      if (b == bullet) {
        bulletFound = true;
        break;
      }
    }
    assertFalse(bulletFound, "Out-of-bounds bullet should be removed");
  }

  /**
   * Helper method to check if a bullet exists in the array.
   * 
   * @param bullets Array of bullets
   * @param bullet Bullet to look for
   * @return true if bullet found, false otherwise
   */
  private boolean containsBullet(Bullet[] bullets, Bullet bullet) {
    for (Bullet b : bullets) {
      if (b == bullet) {
        return true;
      }
    }
    return false;
  }

  /**
   * Helper method to assert false (since JUnit doesn't have assertFalse directly).
   * 
   * @param condition The condition to check
   */
  private void assertFalse(boolean condition) {
    assertTrue(!condition);
  }
}