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
   * This ensures basic runtime wiring works correctly.
   */
  @Test
  public void testGameInitializationAndRun() {
    // Create and run the game - this should not throw any exceptions
    Game game = new Game();
    assertDoesNotThrow(() -> game.run(), "Game run should not throw exceptions");
  }

  /**
   * Tests the core collision detection rule with a simple scenario.
   * Verifies that when a bullet hits a tank, the tank's health decreases.
   */
  @Test
  public void testSimpleCollisionDetection() {
    // Create a game instance
    Game game = new Game();
    
    // Get the player tank
    Tank player = game.getPlayer();
    
    // Store initial health
    int initialHealth = player.getHealth();
    
    // Create a bullet that will collide with the player tank
    // Position the bullet at the same location as the player tank
    Bullet bullet = new Bullet(player.getX(), player.getY());
    
    // Add the bullet to the game
    game.addBullet(bullet);
    
    // Run collision detection
    game.getCollisionDetector().detectCollisions(game);
    
    // Verify that the player's health decreased
    assertEquals(initialHealth - 10, player.getHealth(), 
        "Player health should decrease by 10 after collision");
  }

  /**
   * Tests that bullets move correctly after being fired.
   */
  @Test
  public void testBulletMovement() {
    // Create a game instance
    Game game = new Game();
    
    // Get the player tank
    Tank player = game.getPlayer();
    
    // Store initial position
    int initialX = player.getX();
    int initialY = player.getY();
    
    // Fire a bullet from the player
    Bullet bullet = player.fire();
    
    // Add the bullet to the game
    game.addBullet(bullet);
    
    // Move the bullet
    bullet.move();
    
    // Verify that the bullet moved correctly
    assertEquals(initialX + 10, bullet.getX(), 
        "Bullet should move 10 units to the right");
    assertEquals(initialY, bullet.getY(), 
        "Bullet should maintain same y position");
  }

  /**
   * Tests that tanks move correctly.
   */
  @Test
  public void testTankMovement() {
    // Create a game instance
    Game game = new Game();
    
    // Get the player tank
    Tank player = game.getPlayer();
    
    // Store initial position
    int initialX = player.getX();
    int initialY = player.getY();
    
    // Move the player tank
    player.move();
    
    // Verify that the tank moved correctly
    assertEquals(initialX + 5, player.getX(), 
        "Tank should move 5 units to the right");
    assertEquals(initialY + 5, player.getY(), 
        "Tank should move 5 units down");
  }

  /**
   * Tests that the game map boundaries work correctly.
   */
  @Test
  public void testMapBoundaries() {
    // Create a game instance
    Game game = new Game();
    
    // Get the map
    Map map = game.getMap();
    
    // Verify map boundaries
    assertTrue(map.isWithinBounds(0, 0), 
        "Point (0,0) should be within map bounds");
    assertTrue(map.isWithinBounds(800, 600), 
        "Point (800,600) should be within map bounds");
    assertFalse(map.isWithinBounds(-1, 0), 
        "Point (-1,0) should be outside map bounds");
    assertFalse(map.isWithinBounds(0, -1), 
        "Point (0,-1) should be outside map bounds");
  }

  /**
   * Tests that score updates correctly.
   */
  @Test
  public void testScoreUpdate() {
    // Create a game instance
    Game game = new Game();
    
    // Get the score board
    ScoreBoard scoreBoard = game.getScoreBoard();
    
    // Store initial score
    int initialScore = scoreBoard.getScore();
    
    // Update score
    scoreBoard.updateScore();
    
    // Verify that score increased
    assertEquals(initialScore + 10, scoreBoard.getScore(), 
        "Score should increase by 10");
  }
}