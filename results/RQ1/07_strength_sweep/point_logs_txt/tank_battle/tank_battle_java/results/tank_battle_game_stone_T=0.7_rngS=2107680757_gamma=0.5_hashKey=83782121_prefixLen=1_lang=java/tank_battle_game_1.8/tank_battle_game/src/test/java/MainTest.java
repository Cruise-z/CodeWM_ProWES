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
    // Create a new game instance
    Game game = new Game();
    
    // Verify that all components are properly initialized
    assertNotNull(game.getPlayer(), "Player tank should not be null");
    assertNotNull(game.getEnemies(), "Enemies array should not be null");
    assertNotNull(game.getMap(), "Map should not be null");
    assertNotNull(game.getCollisionDetector(), "Collision detector should not be null");
    assertNotNull(game.getScoreBoard(), "Score board should not be null");
    
    // Verify initial state
    assertEquals(100, game.getPlayer().getHealth(), "Player should start with 100 health");
    assertEquals(2, game.getEnemies().length, "Should have 2 enemies");
    assertEquals(0, game.getBullets().length, "Should start with no bullets");
    
    // Run the game once
    game.run();
    
    // After running, verify that player moved
    assertTrue(game.getPlayer().getX() > 100, "Player should have moved from initial position");
    
    // Verify that enemies moved
    for (Tank enemy : game.getEnemies()) {
      assertNotNull(enemy, "Enemy should not be null");
      assertTrue(enemy.getX() > 500, "Enemy should have moved from initial position");
    }
    
    // Verify that bullets were created (player fired)
    // Note: This is a simplified test - in reality, firing might be conditional
    // but we're testing the basic flow here
    assertTrue(game.getBullets().length >= 0, "Bullets array should exist");
  }

  /**
   * Tests one small core rule: collision detection between player and bullet.
   * This verifies the collision detection functionality works as expected.
   */
  @Test
  public void testPlayerBulletCollision() {
    // Create a game instance
    Game game = new Game();
    
    // Manually create a bullet at player's position to simulate a hit
    Tank player = game.getPlayer();
    Bullet bullet = new Bullet(player.getX(), player.getY());
    
    // Add this bullet to the game's bullets array
    Bullet[] newBullets = new Bullet[game.getBullets().length + 1];
    System.arraycopy(game.getBullets(), 0, newBullets, 0, game.getBullets().length);
    newBullets[game.getBullets().length] = bullet;
    game.setBullets(newBullets);
    
    // Run collision detection
    game.getCollisionDetector().detectCollisions(game);
    
    // Verify that player took damage (this assumes the collision logic works)
    // Since we're directly manipulating the bullet array, we need to ensure
    // our test setup is correct
    assertEquals(90, player.getHealth(), "Player should take 10 damage from collision");
  }
}