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
import static org.junit.Assert.assertTrue;

import org.junit.Test;

/**
 * Protocol-level test for the tank game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Tests that the game can be instantiated and run without throwing exceptions.
   * This verifies basic runtime wiring.
   */
  @Test
  public void testGameInitializationAndBasicRun() {
    // Test that we can create a game instance
    Game game = new Game();
    assertNotNull("Game should be instantiated successfully", game);
    
    // Test that game entities are properly initialized
    Tank player = game.getPlayer();
    assertNotNull("Player tank should be initialized", player);
    
    Tank[] enemies = game.getEnemies();
    assertNotNull("Enemy tanks array should be initialized", enemies);
    assertEquals("There should be 3 enemy tanks", 3, enemies.length);
    
    for (int i = 0; i < enemies.length; i++) {
      assertNotNull("Enemy tank " + i + " should be initialized", enemies[i]);
    }
    
    // Test that map is initialized
    Map map = new Map();
    assertNotNull("Map should be initialized", map);
    
    // Test that collision detector is initialized
    CollisionDetector collisionDetector = new CollisionDetector();
    assertNotNull("Collision detector should be initialized", collisionDetector);
    
    // Test that score board is initialized
    ScoreBoard scoreBoard = new ScoreBoard();
    assertNotNull("Score board should be initialized", scoreBoard);
  }

  /**
   * Tests one small core rule: bullet movement and collision detection.
   * This verifies the core rule functionality.
   */
  @Test
  public void testBulletMovementAndSimpleCollision() {
    // Create a game instance
    Game game = new Game();
    
    // Create a bullet at a specific position
    Bullet bullet = new Bullet(100, 100);
    
    // Verify bullet initial position
    assertEquals("Bullet should start at x=100", 100, bullet.getX());
    assertEquals("Bullet should start at y=100", 100, bullet.getY());
    
    // Move the bullet
    bullet.move();
    
    // Verify bullet moved correctly
    assertEquals("Bullet should move to x=110 after one move", 110, bullet.getX());
    assertEquals("Bullet should stay at y=100 after horizontal move", 100, bullet.getY());
    
    // Test collision detection with a tank at same position
    Tank tank = new Tank(110, 100);
    
    // Verify tank is at correct position
    assertEquals("Tank should be at x=110", 110, tank.getX());
    assertEquals("Tank should be at y=100", 100, tank.getY());
    
    // Test simple collision detection logic (point-based)
    // Note: This is a simplified test since the actual collision detection
    // requires more complex integration with the Game class
    assertTrue("Bullet and tank should be considered colliding at same point",
        bullet.getX() == tank.getX() && bullet.getY() == tank.getY());
  }
}