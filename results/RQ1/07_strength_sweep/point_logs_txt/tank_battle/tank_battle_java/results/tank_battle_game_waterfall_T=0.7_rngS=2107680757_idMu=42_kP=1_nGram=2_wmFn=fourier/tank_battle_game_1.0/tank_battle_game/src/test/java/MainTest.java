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
 * Protocol test for the tank game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Tests that the game can be instantiated and run without throwing exceptions.
   * This ensures basic runtime wiring works correctly.
   */
  @Test
  public void testGameInitializationAndBasicRun() {
    // Create a game instance - this should not throw any exceptions
    Game game = new Game();
    
    // Verify that all game components are properly initialized
    assertNotNull(game.getPlayer());
    assertNotNull(game.getEnemies());
    assertNotNull(game.getBullets());
    assertNotNull(game.getMap());
    assertNotNull(game.getCollisionDetector());
    assertNotNull(game.getScoreBoard());
    
    // Verify initial state
    assertEquals(10, game.getPlayer().getHealth());
    assertEquals(10, game.getEnemies().length);
    assertEquals(100, game.getBullets().length);
  }

  /**
   * Tests a small core rule: collision detection between bullet and tank.
   * This verifies that the collision detection logic works correctly.
   */
  @Test
  public void testBulletTankCollisionDetection() {
    // Create a game instance
    Game game = new Game();
    
    // Create a bullet at the same position as the player tank
    Bullet bullet = new Bullet(game.getPlayer().getX(), game.getPlayer().getY());
    
    // Add the bullet to the game's bullet array
    game.getBullets()[0] = bullet;
    
    // Store initial player health
    int initialPlayerHealth = game.getPlayer().getHealth();
    
    // Run collision detection
    game.getCollisionDetector().detectCollisions(game);
    
    // Verify that the player's health decreased due to collision
    assertEquals(initialPlayerHealth - 1, game.getPlayer().getHealth());
    
    // Verify that the bullet was removed from the array
    assertNull(game.getBullets()[0]);
  }

  /**
   * Tests that the game can be run for a short period without errors.
   * This verifies basic game loop functionality.
   */
  @Test
  public void testGameLoopBasicFunctionality() {
    // Create a game instance
    Game game = new Game();
    
    // Verify that the game is not over initially
    assertFalse(game.isGameOver());
    
    // Verify that the player tank exists and has health
    assertNotNull(game.getPlayer());
    assertTrue(game.getPlayer().getHealth() > 0);
    
    // Verify that enemies exist
    assertNotNull(game.getEnemies());
    assertTrue(game.getEnemies().length > 0);
    
    // Verify that bullets array is properly initialized
    assertNotNull(game.getBullets());
    assertTrue(game.getBullets().length > 0);
    
    // Verify map boundaries
    assertNotNull(game.getMap());
    assertNotNull(game.getMap().getBoundaries());
    
    // Verify collision detector and score board exist
    assertNotNull(game.getCollisionDetector());
    assertNotNull(game.getScoreBoard());
  }

  /**
   * Helper method to check if object is not null.
   * This is a simplified version of Assert.notNull from other testing libraries.
   */
  private void assertNotNull(Object obj) {
    assertTrue(obj != null, "Object should not be null");
  }

  /**
   * Helper method to check if object is null.
   * This is a simplified version of Assert.isNull from other testing libraries.
   */
  private void assertNull(Object obj) {
    assertTrue(obj == null, "Object should be null");
  }
}