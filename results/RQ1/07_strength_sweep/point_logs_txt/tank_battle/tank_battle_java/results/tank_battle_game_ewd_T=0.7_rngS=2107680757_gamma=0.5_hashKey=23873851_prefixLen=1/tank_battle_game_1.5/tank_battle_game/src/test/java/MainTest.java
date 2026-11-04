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
   * Tests that the main game can be instantiated and run without errors.
   * This verifies basic runtime wiring.
   */
  @Test
  public void testGameInitializationAndBasicRun() {
    // Create a new game instance
    Game game = new Game();
    
    // Verify that all components are properly initialized
    assertNotNull("Player tank should be initialized", game.getPlayer());
    assertNotNull("Enemies array should be initialized", game.getEnemies());
    assertNotNull("Map should be initialized", game.getMap());
    assertNotNull("Collision detector should be initialized", game.getCollisionDetector());
    assertNotNull("Score board should be initialized", game.getScoreBoard());
    
    // Verify initial state
    assertEquals("Player health should be 100", 100, game.getPlayer().getHealth());
    assertEquals("Number of enemies should be 3", 3, game.getEnemies().length);
    
    // Verify that bullets array is empty initially
    assertEquals("Bullets array should be empty initially", 0, game.getBullets().length);
  }

  /**
   * Tests the core rule of collision detection between bullets and tanks.
   * This verifies one small core rule.
   */
  @Test
  public void testCollisionDetectionRule() {
    // Create a new game instance
    Game game = new Game();
    
    // Create a bullet at the same position as the player tank
    Tank player = game.getPlayer();
    Bullet bullet = new Bullet(player.getX(), player.getY());
    
    // Add the bullet to the game
    Bullet[] newBullets = new Bullet[game.getBullets().length + 1];
    System.arraycopy(game.getBullets(), 0, newBullets, 0, game.getBullets().length);
    newBullets[game.getBullets().length] = bullet;
    game.setBullets(newBullets);
    
    // Store initial health
    int initialHealth = player.getHealth();
    
    // Run collision detection
    game.getCollisionDetector().detectCollisions(game);
    
    // Verify that the player's health decreased
    assertEquals("Player health should decrease by 10 due to collision",
        initialHealth - 10, player.getHealth());
    
    // Verify that the bullet was removed
    Bullet[] bullets = game.getBullets();
    assertTrue("There should be no bullets left after collision",
        bullets.length == 0 || (bullets.length == 1 && bullets[0] == null));
  }
}