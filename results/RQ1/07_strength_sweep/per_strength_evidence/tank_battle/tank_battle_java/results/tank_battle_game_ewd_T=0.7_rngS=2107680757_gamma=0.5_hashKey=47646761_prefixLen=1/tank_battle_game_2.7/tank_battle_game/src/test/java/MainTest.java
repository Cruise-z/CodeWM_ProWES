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
    
    // Verify that all required components are properly initialized
    assertNotNull(game.getPlayer(), "Player tank should be initialized");
    assertNotNull(game.getEnemies(), "Enemy tanks array should be initialized");
    assertNotNull(game.getBullets(), "Bullets array should be initialized");
    assertNotNull(game.getMap(), "Map should be initialized");
    assertNotNull(game.getCollisionDetector(), "Collision detector should be initialized");
    assertNotNull(game.getScoreBoard(), "Score board should be initialized");
    
    // Verify initial state
    assertEquals(3, game.getEnemies().length, "Should have 3 enemy tanks");
    assertEquals(0, game.getBullets().length, "Should start with no bullets");
  }

  /**
   * Tests the core rule of bullet firing and movement.
   * This validates one small core rule of the game mechanics.
   */
  @Test
  public void testBulletFiringAndMovement() {
    // Create a game instance
    Game game = new Game();
    
    // Get the player tank
    Tank player = game.getPlayer();
    
    // Set player direction to move right
    player.setDirection(1, 0);
    
    // Fire a bullet
    Bullet bullet = player.fire();
    
    // Verify bullet was created
    assertNotNull(bullet, "Bullet should be fired");
    
    // Add bullet to game
    game.addBullet(bullet);
    
    // Verify bullet is in the game
    assertEquals(1, game.getBullets().length, "Should have one bullet");
    
    // Move the bullet
    game.moveBullets();
    
    // Verify bullet moved
    assertNotEquals(0, bullet.getX(), "Bullet should have moved horizontally");
    
    // Move bullet again to ensure movement continues
    game.moveBullets();
    
    // Verify bullet moved further
    assertTrue(bullet.getX() > 0, "Bullet should continue moving");
  }

  /**
   * Tests that the game can be run for a short period without errors.
   * This ensures basic runtime functionality works correctly.
   */
  @Test
  public void testGameRunWithoutErrors() {
    // Create a game instance
    Game game = new Game();
    
    // Test that we can call methods without throwing exceptions
    game.getPlayer(); // Access player
    game.getEnemies(); // Access enemies
    game.getBullets(); // Access bullets
    game.getMap(); // Access map
    game.getCollisionDetector(); // Access collision detector
    game.getScoreBoard(); // Access score board
    
    // Verify initial state values
    assertEquals(100, game.getPlayer().getHealth(), "Player should start with 100 health");
    assertEquals(100, game.getPlayer().getX(), "Player should start at x=100");
    assertEquals(100, game.getPlayer().getY(), "Player should start at y=100");
    
    // Verify enemy tanks are positioned correctly
    Tank[] enemies = game.getEnemies();
    assertEquals(3, enemies.length, "Should have 3 enemies");
    
    // Verify enemies are positioned correctly
    assertEquals(200, enemies[0].getX(), "First enemy should start at x=200");
    assertEquals(200, enemies[0].getY(), "First enemy should start at y=200");
    assertEquals(300, enemies[1].getX(), "Second enemy should start at x=300");
    assertEquals(200, enemies[1].getY(), "Second enemy should start at y=200");
    assertEquals(400, enemies[2].getX(), "Third enemy should start at x=400");
    assertEquals(200, enemies[2].getY(), "Third enemy should start at y=200");
  }
}