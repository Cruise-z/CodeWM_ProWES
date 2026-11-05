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

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

/**
 * Protocol-level test for the tank game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Tests that the game can be instantiated and run without exceptions.
   * This validates the basic runtime wiring.
   */
  @Test
  public void testGameInitializationAndBasicRun() {
    // Create a game instance - this should not throw any exceptions
    Game game = new Game();
    
    // Verify that all components are properly initialized
    assertNotNull(game.getPlayer());
    assertNotNull(game.getEnemies());
    assertNotNull(game.getBullets());
    assertNotNull(game.getMap());
    assertNotNull(game.getCollisionDetector());
    assertNotNull(game.getScoreBoard());
    
    // Verify initial player position
    assertEquals(100, game.getPlayer().getX());
    assertEquals(100, game.getPlayer().getY());
    
    // Verify initial enemy positions
    Tank[] enemies = game.getEnemies();
    assertEquals(3, enemies.length);
    assertEquals(500, enemies[0].getX());
    assertEquals(50, enemies[0].getY());
    assertEquals(600, enemies[1].getX());
    assertEquals(100, enemies[1].getY());
    assertEquals(700, enemies[2].getX());
    assertEquals(150, enemies[2].getY());
    
    // Verify initial bullet array size
    Bullet[] bullets = game.getBullets();
    assertEquals(50, bullets.length);
    
    // Run the game once - this should not throw any exceptions
    game.run();
    
    // Verify that player moved
    assertNotEquals(100, game.getPlayer().getX());
    
    // Verify that a bullet was created
    boolean bulletCreated = false;
    for (Bullet bullet : bullets) {
      if (bullet != null) {
        bulletCreated = true;
        break;
      }
    }
    assertTrue(bulletCreated);
  }

  /**
   * Tests the core collision detection rule: bullet collision with player.
   * This validates one small core rule functionality.
   */
  @Test
  public void testBulletCollisionWithPlayer() {
    // Create a game instance
    Game game = new Game();
    
    // Create a bullet that will collide with the player
    Bullet bullet = new Bullet(130, 120); // Positioned to hit player at (100, 100)
    
    // Add the bullet to the game
    game.addBullet(bullet);
    
    // Store original player health
    int originalHealth = game.getPlayer().getHealth();
    
    // Run collision detection
    game.getCollisionDetector().detectCollisions(game);
    
    // Verify player health decreased
    assertEquals(originalHealth - 10, game.getPlayer().getHealth());
  }

  /**
   * Tests the core collision detection rule: bullet collision with enemy.
   * This validates one small core rule functionality.
   */
  @Test
  public void testBulletCollisionWithEnemy() {
    // Create a game instance
    Game game = new Game();
    
    // Create a bullet that will collide with the first enemy
    Bullet bullet = new Bullet(530, 70); // Positioned to hit enemy at (500, 50)
    
    // Add the bullet to the game
    game.addBullet(bullet);
    
    // Store original enemy health
    int originalHealth = game.getEnemies()[0].getHealth();
    
    // Run collision detection
    game.getCollisionDetector().detectCollisions(game);
    
    // Verify enemy health decreased
    assertEquals(originalHealth - 10, game.getEnemies()[0].getHealth());
  }

  /**
   * Tests the core rule: bullet out of bounds removal.
   * This validates one small core rule functionality.
   */
  @Test
  public void testBulletOutOfBoundRemoval() {
    // Create a game instance
    Game game = new Game();
    
    // Create a bullet that is out of bounds
    Bullet bullet = new Bullet(900, 300); // Positioned outside the right boundary
    
    // Add the bullet to the game
    game.addBullet(bullet);
    
    // Verify bullet exists before collision detection
    boolean bulletExistsBefore = false;
    for (Bullet b : game.getBullets()) {
      if (b != null && b == bullet) {
        bulletExistsBefore = true;
        break;
      }
    }
    assertTrue(bulletExistsBefore);
    
    // Run collision detection
    game.getCollisionDetector().detectCollisions(game);
    
    // Verify bullet was removed
    boolean bulletExistsAfter = false;
    for (Bullet b : game.getBullets()) {
      if (b != null && b == bullet) {
        bulletExistsAfter = true;
        break;
      }
    }
    assertFalse(bulletExistsAfter);
  }
}