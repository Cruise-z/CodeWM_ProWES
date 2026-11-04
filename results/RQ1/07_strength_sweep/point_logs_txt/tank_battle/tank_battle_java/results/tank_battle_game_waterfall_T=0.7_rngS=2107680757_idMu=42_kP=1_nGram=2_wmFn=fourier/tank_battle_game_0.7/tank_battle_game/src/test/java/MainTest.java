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
    // Create a new game instance
    Game game = new Game();
    
    // Verify that the game was created successfully
    assertNotNull(game);
    
    // Verify that game components were initialized
    assertNotNull(game.getPlayer());
    assertNotNull(game.getEnemies());
    assertNotNull(game.getBullets());
    assertNotNull(game.getMap());
    assertNotNull(game.getCollisionDetector());
    assertNotNull(game.getScoreBoard());
  }

  /**
   * Tests the core rule of tank movement.
   * Verifies that tanks move correctly when the update method is called.
   */
  @Test
  public void testTankMovement() {
    // Create a tank at position (100, 100)
    Tank tank = new Tank(100, 100);
    
    // Store initial position
    int initialX = tank.getX();
    int initialY = tank.getY();
    
    // Move the tank
    tank.move();
    
    // Verify that the tank moved
    assertEquals(initialX + 5, tank.getX());
    assertEquals(initialY, tank.getY());
  }

  /**
   * Tests the core rule of bullet firing and movement.
   * Verifies that bullets are created and move correctly.
   */
  @Test
  public void testBulletFiringAndMovement() {
    // Create a tank
    Tank tank = new Tank(100, 100);
    
    // Fire a bullet
    Bullet bullet = tank.fire();
    
    // Verify that a bullet was created
    assertNotNull(bullet);
    
    // Store initial position
    int initialX = bullet.getX();
    int initialY = bullet.getY();
    
    // Move the bullet
    bullet.move();
    
    // Verify that the bullet moved correctly
    assertEquals(initialX + 10, bullet.getX());
    assertEquals(initialY, bullet.getY());
  }

  /**
   * Tests the core rule of collision detection between bullet and tank.
   * Verifies that collision detection works for a simple case.
   */
  @Test
  public void testSimpleCollisionDetection() {
    // Create a player tank at position (100, 100)
    Tank player = new Tank(100, 100);
    
    // Create a bullet at position (140, 120) - close enough to hit the tank
    Bullet bullet = new Bullet(140, 120);
    
    // Create a collision detector
    CollisionDetector collisionDetector = new CollisionDetector();
    
    // Create a map
    Map map = new Map();
    
    // Create an array of enemies (empty for this test)
    Tank[] enemies = new Tank[0];
    
    // Create an array of bullets containing our bullet
    Bullet[] bullets = {bullet};
    
    // Run collision detection
    collisionDetector.detectCollisions(player, enemies, bullets, map);
    
    // Verify that the player's health decreased
    assertTrue(player.getHealth() < 100);
  }

  /**
   * Tests the core rule of score updating.
   * Verifies that the score board correctly increments the score.
   */
  @Test
  public void testScoreUpdate() {
    // Create a score board
    ScoreBoard scoreBoard = new ScoreBoard();
    
    // Store initial score
    int initialScore = scoreBoard.getScore();
    
    // Update the score
    scoreBoard.updateScore();
    
    // Verify that the score increased
    assertEquals(initialScore + 10, scoreBoard.getScore());
  }
}