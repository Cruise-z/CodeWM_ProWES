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
   * Tests that the game can be instantiated and run without exceptions.
   * This validates the basic runtime wiring.
   */
  @Test
  public void testGameInstantiationAndBasicRun() {
    // Create a new game instance - this should not throw any exceptions
    Game game = new Game();
    
    // Verify that all components are properly initialized
    assertNotNull("Player tank should not be null", game.getPlayer());
    assertNotNull("Enemies array should not be null", game.getEnemies());
    assertNotNull("Map should not be null", game.getMap());
    assertNotNull("Collision detector should not be null", game.getCollisionDetector());
    assertNotNull("Score board should not be null", game.getScoreBoard());
    
    // Verify initial state
    assertEquals("Player should start at position (100, 100)", 100, game.getPlayer().getX());
    assertEquals("Player should start at position (100, 100)", 100, game.getPlayer().getY());
    
    // Verify enemy positions
    Tank[] enemies = game.getEnemies();
    assertEquals("Should have 3 enemies", 3, enemies.length);
    assertEquals("First enemy should start at position (200, 200)", 200, enemies[0].getX());
    assertEquals("First enemy should start at position (200, 200)", 200, enemies[0].getY());
    
    // Verify initial score
    assertEquals("Initial score should be 0", 0, game.getScoreBoard().getScore());
  }

  /**
   * Tests a small core rule: tank movement.
   * This validates that tanks can move as expected.
   */
  @Test
  public void testTankMovement() {
    // Create a tank at position (50, 50)
    Tank tank = new Tank(50, 50);
    
    // Store initial position
    int initialX = tank.getX();
    int initialY = tank.getY();
    
    // Move the tank
    tank.move();
    
    // Verify movement occurred
    assertEquals("Tank X position should have increased by 1", initialX + 1, tank.getX());
    assertEquals("Tank Y position should have increased by 1", initialY + 1, tank.getY());
  }

  /**
   * Tests bullet creation and movement.
   * This validates bullet behavior in the game.
   */
  @Test
  public void testBulletCreationAndMovement() {
    // Create a bullet at position (100, 100)
    Bullet bullet = new Bullet(100, 100);
    
    // Store initial position
    int initialX = bullet.getX();
    int initialY = bullet.getY();
    
    // Move the bullet
    bullet.move();
    
    // Verify movement occurred
    assertEquals("Bullet X position should have increased by 2", initialX + 2, bullet.getX());
    assertEquals("Bullet Y position should have increased by 2", initialY + 2, bullet.getY());
  }

  /**
   * Tests map boundaries.
   * This validates that the map correctly defines its boundaries.
   */
  @Test
  public void testMapBoundaries() {
    // Create a map
    Map map = new Map();
    
    // Get boundaries
    java.awt.Rectangle boundaries = map.getBoundaries();
    
    // Verify boundaries
    assertEquals("Map width should be 800", 800, boundaries.width);
    assertEquals("Map height should be 600", 600, boundaries.height);
    assertEquals("Map x should be 0", 0, boundaries.x);
    assertEquals("Map y should be 0", 0, boundaries.y);
  }

  /**
   * Tests collision detection between tank and bullet.
   * This validates a core game rule.
   */
  @Test
  public void testCollisionDetection() {
    // Create a game
    Game game = new Game();
    
    // Create a bullet at the same position as the player
    Bullet bullet = new Bullet(100, 100);
    
    // Add bullet to game
    game.addBullet(bullet);
    
    // Create a collision detector
    CollisionDetector collisionDetector = game.getCollisionDetector();
    
    // Perform collision detection
    collisionDetector.detectCollisions(game);
    
    // Verify that the player health was reduced
    assertEquals("Player health should be reduced by 10", 90, game.getPlayer().getHealth());
    
    // Verify that the bullet was removed
    Bullet[] bullets = game.getBullets();
    assertEquals("Bullet should be removed after collision", 0, bullets.length);
  }

  /**
   * Tests score updates when enemy is destroyed.
   * This validates a core scoring rule.
   */
  @Test
  public void testScoreUpdateOnEnemyDestroy() {
    // Create a game
    Game game = new Game();
    
    // Get the score board
    ScoreBoard scoreBoard = game.getScoreBoard();
    
    // Set an enemy to dead
    Tank[] enemies = game.getEnemies();
    enemies[0].setHealth(0);
    
    // Update score
    scoreBoard.updateScore(game);
    
    // Verify score was updated
    assertEquals("Score should increase by 100 for destroying an enemy", 100, scoreBoard.getScore());
  }
}