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
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

/**
 * Protocol-level test for the tank game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Tests basic runtime wiring by ensuring the game can be instantiated and run without exceptions.
   */
  @Test
  public void testGameInitializationAndBasicRun() {
    // Create a new game instance - this tests the basic runtime wiring
    Game game = new Game();
    
    // Verify that the game initializes correctly
    assertTrue(game != null, "Game should be initialized successfully");
    
    // Test that the player tank is properly created
    Tank player = game.getPlayer();
    assertTrue(player != null, "Player tank should be initialized");
    
    // Test that enemy tanks are properly created
    Tank[] enemies = game.getEnemies();
    assertTrue(enemies != null, "Enemy tanks array should be initialized");
    assertEquals(3, enemies.length, "There should be 3 enemy tanks");
    
    // Test that the map is properly created
    Map map = game.getMap();
    assertTrue(map != null, "Map should be initialized");
    
    // Test that the collision detector is properly created
    CollisionDetector collisionDetector = game.getCollisionDetector();
    assertTrue(collisionDetector != null, "Collision detector should be initialized");
    
    // Test that the score board is properly created
    ScoreBoard scoreBoard = game.getScoreBoard();
    assertTrue(scoreBoard != null, "Score board should be initialized");
  }

  /**
   * Tests one small core rule: bullet movement and collision detection.
   */
  @Test
  public void testBulletMovementAndSimpleCollision() {
    // Create a new game instance
    Game game = new Game();
    
    // Create a bullet at the player's position
    Tank player = game.getPlayer();
    Bullet bullet = player.fire();
    
    // Add the bullet to the game
    game.addBullet(bullet);
    
    // Verify bullet was added
    Bullet[] bullets = game.getBullets();
    assertEquals(1, bullets.length, "There should be one bullet after firing");
    
    // Move the bullet once
    bullet.move();
    
    // Verify bullet moved
    assertEquals(101, bullet.getX(), "Bullet X position should have increased by 1");
    
    // Test collision detection with a tank at the same position
    Tank testTank = new Tank(101, 100); // Position matching the bullet
    game.addEnemy(testTank); // Add to game for collision testing
    
    // Simulate collision detection (this uses the actual implementation)
    game.getCollisionDetector().detectCollisions(game);
    
    // Verify that the bullet was removed due to collision
    bullets = game.getBullets();
    assertEquals(0, bullets.length, "Bullet should be removed after collision");
    
    // Verify that the tank health was reduced
    assertEquals(90, testTank.getHealth(), "Tank health should be reduced by 10 after hit");
  }
}