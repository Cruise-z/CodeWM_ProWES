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
    assertEquals(800, game.getMap().getWidth(), "Map width should be 800");
    assertEquals(600, game.getMap().getHeight(), "Map height should be 600");
  }

  /**
   * Tests a simple core rule: bullet movement and collision detection.
   * This verifies one small core rule functionality.
   */
  @Test
  public void testBulletMovementAndSimpleCollision() {
    // Create a new game instance
    Game game = new Game();
    
    // Fire a bullet from the player
    Bullet playerBullet = game.getPlayer().fire();
    assertNotNull(playerBullet, "Player should be able to fire a bullet");
    
    // Add the bullet to the game's active bullets
    Bullet[] newBullets = new Bullet[game.getBullets().length + 1];
    System.arraycopy(game.getBullets(), 0, newBullets, 0, game.getBullets().length);
    newBullets[game.getBullets().length] = playerBullet;
    game.setBullets(newBullets);
    
    // Move the bullet
    playerBullet.move();
    
    // Verify bullet moved
    assertEquals(110, playerBullet.getX(), "Bullet should have moved 10 pixels to the right");
    assertEquals(100, playerBullet.getY(), "Bullet Y position should remain unchanged");
    
    // Move the player tank to collide with the bullet
    game.getPlayer().move(); // Move player to x=110
    game.getPlayer().move(); // Move player to x=120
    
    // Run collision detection
    game.getCollisionDetector().detectCollisions(game);
    
    // Verify player took damage (collision occurred)
    assertTrue(game.getPlayer().getHealth() < 100, "Player should have taken damage from collision");
    
    // Verify score was updated
    assertTrue(game.getScoreBoard().getScore() > 0, "Score should have been updated after collision");
  }
}