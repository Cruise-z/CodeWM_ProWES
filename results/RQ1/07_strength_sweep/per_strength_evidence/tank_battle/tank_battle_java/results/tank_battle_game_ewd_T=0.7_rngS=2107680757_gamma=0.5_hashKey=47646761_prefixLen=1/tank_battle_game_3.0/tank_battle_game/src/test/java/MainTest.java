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
 * This test verifies the basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Tests that the game can be instantiated and run without exceptions.
   * This verifies the basic runtime wiring.
   */
  @Test
  public void testGameInitializationAndRun() {
    // Create a game instance - this should not throw any exceptions
    Game game = new Game();
    
    // Run the game once - this should not throw any exceptions
    assertDoesNotThrow(() -> game.run(), "Game run should not throw exceptions");
  }

  /**
   * Tests the basic tank movement and firing functionality.
   * This verifies one small core rule.
   */
  @Test
  public void testTankMovementAndFiring() {
    // Create a tank at position (100, 100)
    Tank tank = new Tank(100, 100);
    
    // Verify initial position
    assertEquals(100, tank.getX(), "Tank X position should be initialized correctly");
    assertEquals(100, tank.getY(), "Tank Y position should be initialized correctly");
    
    // Move the tank
    tank.move();
    
    // Verify updated position
    assertEquals(110, tank.getX(), "Tank X position should be incremented by 10 after move");
    assertEquals(110, tank.getY(), "Tank Y position should be incremented by 10 after move");
    
    // Fire a bullet
    Bullet bullet = tank.fire();
    
    // Verify bullet was created
    assertNotNull(bullet, "Bullet should be created when firing");
    
    // Verify bullet initial position matches tank's position
    assertEquals(100, bullet.getX(), "Bullet X position should match tank's X position");
    assertEquals(100, bullet.getY(), "Bullet Y position should match tank's Y position");
  }

  /**
   * Tests the basic bullet movement functionality.
   * This verifies another small core rule.
   */
  @Test
  public void testBulletMovement() {
    // Create a bullet at position (100, 100)
    Bullet bullet = new Bullet(100, 100);
    
    // Verify initial position
    assertEquals(100, bullet.getX(), "Bullet X position should be initialized correctly");
    assertEquals(100, bullet.getY(), "Bullet Y position should be initialized correctly");
    
    // Move the bullet
    bullet.move();
    
    // Verify updated position (should move upward by SPEED=20)
    assertEquals(100, bullet.getX(), "Bullet X position should remain unchanged after move");
    assertEquals(80, bullet.getY(), "Bullet Y position should be decremented by 20 after move");
  }

  /**
   * Tests the basic map boundaries functionality.
   * This verifies another small core rule.
   */
  @Test
  public void testMapBoundaries() {
    // Create a map
    Map map = new Map();
    
    // Get the boundaries
    Map.Rectangle boundaries = map.getBoundaries();
    
    // Verify boundaries
    assertEquals(0, boundaries.getX(), "Map X coordinate should be 0");
    assertEquals(0, boundaries.getY(), "Map Y coordinate should be 0");
    assertEquals(800, boundaries.getWidth(), "Map width should be 800");
    assertEquals(600, boundaries.getHeight(), "Map height should be 600");
  }

  /**
   * Tests the basic collision detection functionality.
   * This verifies another small core rule.
   */
  @Test
  public void testCollisionDetection() {
    // Create a game instance
    Game game = new Game();
    
    // Create a player tank
    Tank player = new Tank(100, 100);
    
    // Create an enemy tank
    Tank enemy = new Tank(120, 120);
    
    // Create a bullet that hits the enemy tank
    Bullet bullet = new Bullet(120, 120);
    
    // Create empty arrays for testing
    Tank[] enemies = {enemy};
    Bullet[] bullets = {bullet};
    
    // Create a collision detector
    CollisionDetector collisionDetector = new CollisionDetector();
    
    // Detect collisions
    collisionDetector.detectCollisions(player, enemies, bullets, game.getMap());
    
    // Verify that enemy health decreased
    assertEquals(90, enemy.getHealth(), "Enemy health should decrease by 10 after being hit");
    
    // Verify that bullet was removed from array (marked as null)
    assertNull(bullets[0], "Bullet should be removed from array after collision");
  }

  /**
   * Tests the basic score board functionality.
   * This verifies another small core rule.
   */
  @Test
  public void testScoreBoard() {
    // Create a score board
    ScoreBoard scoreBoard = new ScoreBoard();
    
    // Verify initial score
    assertEquals(0, scoreBoard.getScore(), "Initial score should be 0");
    
    // Update score
    scoreBoard.updateScore();
    
    // Verify score increased
    assertEquals(10, scoreBoard.getScore(), "Score should increase by 10 after update");
  }
}