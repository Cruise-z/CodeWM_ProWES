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
   * Tests that the game can be instantiated and run without throwing exceptions.
   * This validates the basic runtime wiring.
   */
  @Test
  public void testGameInitializationAndBasicRun() {
    // Create a game instance - this should not throw any exceptions
    Game game = new Game();
    
    // Verify that the game components are properly initialized
    assertTrue(game instanceof Game, "Game should be instantiable");
    
    // Verify that the player tank is initialized
    assertEquals(100, game.getPlayerX(), "Player tank X position should be initialized correctly");
    assertEquals(100, game.getPlayerY(), "Player tank Y position should be initialized correctly");
    
    // Verify that enemy tanks are initialized
    assertEquals(3, game.getEnemyCount(), "There should be 3 enemy tanks");
    
    // Verify that the map is initialized
    assertEquals(800, game.getMapWidth(), "Map width should be initialized correctly");
    assertEquals(600, game.getMapHeight(), "Map height should be initialized correctly");
    
    // Verify that collision detector and score board are initialized
    assertTrue(game.getCollisionDetector() != null, "Collision detector should be initialized");
    assertTrue(game.getScoreBoard() != null, "Score board should be initialized");
  }

  /**
   * Tests a small core rule: bullet movement and collision detection.
   * This validates the core game logic functionality.
   */
  @Test
  public void testBulletMovementAndSimpleCollision() {
    // Create a game instance
    Game game = new Game();
    
    // Create a bullet at a specific position
    Bullet bullet = new Bullet(100, 100);
    
    // Move the bullet
    bullet.move();
    
    // Verify bullet moved correctly
    assertEquals(101, bullet.getX(), "Bullet X position should increment by 1");
    assertEquals(100, bullet.getY(), "Bullet Y position should remain unchanged");
    
    // Create a tank at the same position as the bullet
    Tank tank = new Tank(101, 100);
    
    // Test collision detection logic
    CollisionDetector collisionDetector = new CollisionDetector();
    ScoreBoard scoreBoard = new ScoreBoard();
    
    // Create arrays for testing
    Bullet[] bullets = {bullet};
    Tank[] enemies = {null, null, null}; // Empty enemy array
    Tank player = tank; // Tank at same position as bullet
    
    // Run collision detection
    collisionDetector.detectCollisions(bullets, enemies, player, scoreBoard);
    
    // Verify score was updated
    assertEquals(10, scoreBoard.getScore(), "Score should increase by 10 when player is hit");
  }
}