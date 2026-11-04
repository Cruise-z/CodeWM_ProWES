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
 * Protocol-level test for the tank game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Tests that the game can be initialized and run without exceptions.
   * This validates the basic runtime wiring of the game components.
   */
  @Test
  public void testGameInitializationAndBasicRun() {
    // Create a new game instance - this should not throw any exceptions
    Game game = new Game();
    
    // Verify that the game components are properly initialized
    assertTrue(game instanceof Game);
    
    // Verify that the player tank exists and has correct initial position
    Tank player = game.getPlayer();
    assertEquals(100, player.getX());
    assertEquals(100, player.getY());
    
    // Verify that enemies are initialized
    Tank[] enemies = game.getEnemies();
    assertEquals(10, enemies.length);
    
    // Verify that the map is initialized
    Map map = game.getMap();
    assertEquals(800, map.getWidth());
    assertEquals(600, map.getHeight());
    
    // Verify that collision detector and score board are initialized
    CollisionDetector collisionDetector = game.getCollisionDetector();
    ScoreBoard scoreBoard = game.getScoreBoard();
    assertTrue(collisionDetector instanceof CollisionDetector);
    assertTrue(scoreBoard instanceof ScoreBoard);
  }

  /**
   * Tests a small core rule: collision detection between player and enemy tanks.
   * This validates the collision detection functionality.
   */
  @Test
  public void testPlayerEnemyCollisionDetection() {
    // Create a simple game scenario for testing
    Game game = new Game();
    
    // Get the player and an enemy tank
    Tank player = game.getPlayer();
    Tank[] enemies = game.getEnemies();
    Tank enemy = enemies[0];
    
    // Move player and enemy to the same position to trigger collision
    player.move(); // Move player to (110, 100)
    enemy.move(); // Move enemy to (250, 200) - they won't collide yet
    
    // Now let's simulate a collision by manually setting their positions
    // We directly access the positions since we're testing internal logic
    int playerX = player.getX();
    int playerY = player.getY();
    int enemyX = enemy.getX();
    int enemyY = enemy.getY();
    
    // Make them collide by setting same positions
    player.setX(enemyX);
    player.setY(enemyY);
    
    // Create a collision detector instance to test the collision logic
    CollisionDetector collisionDetector = new CollisionDetector();
    
    // Perform collision detection
    collisionDetector.detectCollisions(player, enemies, null, game.getMap());
    
    // Verify that both tanks took damage
    assertTrue(player.getHealth() < 100); // Player should have taken damage
    assertTrue(enemy.getHealth() < 100);  // Enemy should have taken damage
    
    // Verify that the game is not over due to the collision
    assertFalse(game.isGameOver());
  }

  /**
   * Tests that the game correctly identifies when it should end.
   * This validates the game over condition logic.
   */
  @Test
  public void testGameOverCondition() {
    // Create a new game
    Game game = new Game();
    
    // Initially, the game should not be over
    assertFalse(game.isGameOver());
    
    // Get the player tank
    Tank player = game.getPlayer();
    
    // Destroy the player tank by reducing its health to zero
    player.takeDamage(100);
    
    // Verify that the game is now over because the player is destroyed
    assertTrue(game.isGameOver());
  }

  /**
   * Tests bullet firing and movement.
   * This validates the tank firing functionality.
   */
  @Test
  public void testBulletFiring() {
    // Create a new game
    Game game = new Game();
    
    // Get the player tank
    Tank player = game.getPlayer();
    
    // Fire a bullet
    Bullet bullet = player.fire();
    
    // Verify that a bullet was created
    assertTrue(bullet instanceof Bullet);
    
    // Verify that the bullet started at the player's position
    assertEquals(player.getX(), bullet.getX());
    assertEquals(player.getY(), bullet.getY());
    
    // Move the bullet and verify its position changes
    bullet.move();
    assertEquals(player.getX() + 5, bullet.getX()); // MOVE_DISTANCE is 5
  }
}