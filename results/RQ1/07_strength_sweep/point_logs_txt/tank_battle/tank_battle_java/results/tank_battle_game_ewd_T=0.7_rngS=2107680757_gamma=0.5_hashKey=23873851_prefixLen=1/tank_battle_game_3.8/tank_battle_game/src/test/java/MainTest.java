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

import java.awt.Rectangle;
import java.util.List;

import org.junit.Test;

/**
 * Protocol test for the tank game. This test verifies basic runtime wiring
 * and one small core rule.
 */
public class MainTest {

  /**
   * Tests that the game can be instantiated and run without throwing exceptions.
   */
  @Test
  public void testGameInstantiationAndBasicRun() {
    // Verify that Game can be instantiated
    Game game = new Game();
    assertNotNull("Game should be instantiated successfully", game);
    
    // Verify that all game components are initialized
    assertNotNull("Player tank should be initialized", game.player);
    assertNotNull("Enemies array should be initialized", game.enemies);
    assertNotNull("Bullets array should be initialized", game.bullets);
    assertNotNull("Map should be initialized", game.map);
    assertNotNull("Collision detector should be initialized", game.collisionDetector);
    assertNotNull("Score board should be initialized", game.scoreBoard);
  }

  /**
   * Tests the basic collision detection rule: bullet hitting enemy tank.
   */
  @Test
  public void testBulletHitsEnemyTankUpdatesScore() {
    // Create a game instance
    Game game = new Game();
    
    // Create a bullet at the same position as an enemy tank (collision)
    Tank enemy = game.enemies[0];
    Bullet bullet = new Bullet(enemy.getX(), enemy.getY());
    
    // Add the bullet to the game's bullet array
    game.bullets = game.addBullet(game.bullets, bullet);
    
    // Simulate the update cycle which should detect collision and update score
    game.update();
    
    // Verify that score was updated (should be 10 for one hit)
    assertEquals("Score should be incremented by 10 for one hit", 10, game.scoreBoard.getScore());
  }

  /**
   * Tests that tank movement works correctly.
   */
  @Test
  public void testTankMovement() {
    // Create a tank at a known position
    Tank tank = new Tank(100, 100);
    
    // Store initial position
    int initialY = tank.getY();
    
    // Move the tank
    tank.move();
    
    // Verify the tank moved downward (as implemented in the original code)
    assertEquals("Tank should move downward by speed amount", initialY + Tank.SPEED, tank.getY());
  }

  /**
   * Tests that bullet movement works correctly.
   */
  @Test
  public void testBulletMovement() {
    // Create a bullet at a known position
    Bullet bullet = new Bullet(100, 100);
    
    // Store initial position
    int initialY = bullet.getY();
    
    // Move the bullet
    bullet.move();
    
    // Verify the bullet moved upward (as implemented in the original code)
    assertEquals("Bullet should move upward by speed amount", initialY - Bullet.SPEED, bullet.getY());
  }

  /**
   * Tests that map boundaries are properly defined.
   */
  @Test
  public void testMapBoundaries() {
    // Create a map
    Map map = new Map();
    
    // Get boundaries
    Rectangle boundaries = map.getBoundaries();
    
    // Verify boundaries are correct
    assertEquals("Map width should be 800", 800, boundaries.width);
    assertEquals("Map height should be 600", 600, boundaries.height);
    assertEquals("Map x should be 0", 0, boundaries.x);
    assertEquals("Map y should be 0", 0, boundaries.y);
  }
}