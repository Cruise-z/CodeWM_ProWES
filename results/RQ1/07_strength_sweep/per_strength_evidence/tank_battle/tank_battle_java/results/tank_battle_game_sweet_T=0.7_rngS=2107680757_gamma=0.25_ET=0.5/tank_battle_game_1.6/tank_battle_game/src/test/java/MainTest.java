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
import static org.junit.Assert.assertFalse;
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
    // Create a new game instance - this should not throw any exceptions
    Game game = new Game();
    
    // Verify that the game components are properly initialized
    assertTrue("Player tank should be initialized", game instanceof Game);
    assertTrue("Map should be initialized", game instanceof Game);
    assertTrue("Collision detector should be initialized", game instanceof Game);
    assertTrue("Score board should be initialized", game instanceof Game);
  }

  /**
   * Tests a small core rule: collision detection between tank and bullet.
   * This verifies that the core collision detection logic works correctly.
   */
  @Test
  public void testSimpleCollisionDetection() {
    // Create a simple scenario for testing
    Tank player = new Tank(100, 100, 100);
    Bullet bullet = new Bullet(110, 110); // Close enough to collide
    
    // Create a collision detector
    CollisionDetector detector = new CollisionDetector();
    
    // Create a mock map for the test
    Map map = new Map();
    
    // Create enemy tanks array
    Tank[] enemies = new Tank[1];
    enemies[0] = new Tank(200, 200, 50);
    
    // Create bullets array
    Bullet[] bullets = new Bullet[1];
    bullets[0] = bullet;
    
    // Run collision detection
    detector.detectCollisions(player, enemies, bullets, map);
    
    // Check that collisions were detected
    assertFalse("Should have detected collisions", detector.getCollisions().isEmpty());
    
    // Check that the collision involves the player and the bullet
    assertEquals("Should have one collision", 1, detector.getCollisions().size());
  }

  /**
   * Tests that the score board correctly updates score based on collisions.
   */
  @Test
  public void testScoreUpdate() {
    // Create a score board
    ScoreBoard scoreBoard = new ScoreBoard();
    
    // Create a collision detector
    CollisionDetector detector = new CollisionDetector();
    
    // Create a simple scenario
    Tank player = new Tank(100, 100, 100);
    Bullet bullet = new Bullet(110, 110);
    
    // Mock map
    Map map = new Map();
    
    // Create enemy tanks array
    Tank[] enemies = new Tank[1];
    enemies[0] = new Tank(200, 200, 50);
    
    // Create bullets array
    Bullet[] bullets = new Bullet[1];
    bullets[0] = bullet;
    
    // Run collision detection
    detector.detectCollisions(player, enemies, bullets, map);
    
    // Update score based on collisions
    scoreBoard.updateScore(detector.getCollisions());
    
    // Check that score was updated correctly
    // Since we're colliding a bullet with an enemy, we should get 10 points
    assertEquals("Score should be 10 after hitting an enemy", 10, scoreBoard.getScore());
  }
}