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
 * Protocol-level test for the tank game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Tests that the game can be instantiated and run without exceptions.
   * This verifies basic runtime wiring.
   */
  @Test
  public void testGameInitialization() {
    // Verify that we can create a game instance
    Game game = new Game();
    assertNotNull(game, "Game should be instantiable");

    // Verify that game components are initialized
    assertNotNull(game.getPlayer(), "Player tank should be initialized");
    assertNotNull(game.getEnemies(), "Enemies array should be initialized");
    assertNotNull(game.getBullets(), "Bullets array should be initialized");
    assertNotNull(game.getMap(), "Map should be initialized");
    assertNotNull(game.getCollisionDetector(), "Collision detector should be initialized");
    assertNotNull(game.getScoreBoard(), "Score board should be initialized");

    // Verify that enemies are properly initialized
    Tank[] enemies = game.getEnemies();
    assertEquals(5, enemies.length, "Should have 5 enemies");
    for (Tank enemy : enemies) {
      assertNotNull(enemy, "Each enemy should be initialized");
    }
  }

  /**
   * Tests a small core rule: bullet movement.
   * This verifies that bullets move correctly after being fired.
   */
  @Test
  public void testBulletMovement() {
    // Create a tank at a known position
    Tank tank = new Tank(100, 100);

    // Fire a bullet from the tank
    Bullet bullet = tank.fire();

    // Verify bullet is created
    assertNotNull(bullet, "Bullet should be created when firing");

    // Store initial position
    int initialX = bullet.getX();
    int initialY = bullet.getY();

    // Move the bullet
    bullet.move();

    // Verify bullet moved correctly
    assertEquals(initialX + 10, bullet.getX(), "Bullet should move 10 units to the right");
    assertEquals(initialY, bullet.getY(), "Bullet Y position should remain unchanged");
  }

  /**
   * Tests a small core rule: tank movement.
   * This verifies that tanks move correctly.
   */
  @Test
  public void testTankMovement() {
    // Create a tank at a known position
    Tank tank = new Tank(100, 100);

    // Store initial position
    int initialX = tank.getX();
    int initialY = tank.getY();

    // Move the tank
    tank.move();

    // Verify tank moved correctly
    assertEquals(initialX + 5, tank.getX(), "Tank should move 5 units to the right");
    assertEquals(initialY, tank.getY(), "Tank Y position should remain unchanged");
  }

  /**
   * Tests a small core rule: collision detection.
   * This verifies that collision detection works for bullets and tanks.
   */
  @Test
  public void testCollisionDetection() {
    // Create a game instance
    Game game = new Game();

    // Create a bullet at a position that will collide with the player
    Bullet bullet = new Bullet(100, 100);
    
    // Add bullet to game
    game.addBullet(bullet);

    // Get player tank
    Tank player = game.getPlayer();
    int initialPlayerHealth = player.getHealth();

    // Run collision detection
    game.getCollisionDetector().detectCollisions(game);

    // Verify that player health decreased
    assertEquals(initialPlayerHealth - 10, player.getHealth(), 
        "Player health should decrease by 10 when hit by bullet");
    
    // Verify that bullet was removed
    Bullet[] bullets = game.getBullets();
    boolean bulletRemoved = true;
    for (Bullet b : bullets) {
      if (b == bullet) {
        bulletRemoved = false;
        break;
      }
    }
    assertTrue(bulletRemoved, "Bullet should be removed after collision");
  }
}