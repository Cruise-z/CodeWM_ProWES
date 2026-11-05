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
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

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
  public void testGameInitializationAndBasicRun() {
    // Create a new game instance - this should not throw any exceptions
    Game game = new Game();
    
    // Verify that all components are properly initialized
    assertNotNull(game, "Game should be initialized successfully");
    
    // Verify that player tank exists
    Tank player = game.getPlayer();
    assertNotNull(player, "Player tank should be initialized");
    
    // Verify that enemies are initialized
    Tank[] enemies = game.getEnemies();
    assertNotNull(enemies, "Enemies array should be initialized");
    assertEquals(3, enemies.length, "There should be 3 enemy tanks");
    
    // Verify that bullets array is initialized
    Bullet[] bullets = game.getBullets();
    assertNotNull(bullets, "Bullets array should be initialized");
    
    // Verify that map is initialized
    Map map = game.getMap();
    assertNotNull(map, "Map should be initialized");
    
    // Verify that collision detector is initialized
    CollisionDetector collisionDetector = game.getCollisionDetector();
    assertNotNull(collisionDetector, "Collision detector should be initialized");
    
    // Verify that score board is initialized
    ScoreBoard scoreBoard = game.getScoreBoard();
    assertNotNull(scoreBoard, "Score board should be initialized");
  }

  /**
   * Tests core rule: tank movement and firing functionality.
   * This validates one small core rule of the game.
   */
  @Test
  public void testTankMovementAndFiring() {
    // Create a tank at position (100, 100)
    Tank tank = new Tank(100, 100);
    
    // Verify initial position
    assertEquals(100, tank.getX(), "Initial X position should be 100");
    assertEquals(100, tank.getY(), "Initial Y position should be 100");
    
    // Move the tank
    tank.move();
    
    // Verify position after moving
    assertEquals(110, tank.getX(), "After moving, X position should be 110");
    assertEquals(100, tank.getY(), "After moving, Y position should remain 100");
    
    // Fire a bullet
    Bullet bullet = tank.fire();
    
    // Verify bullet was created
    assertNotNull(bullet, "Bullet should be fired successfully");
    
    // Verify bullet's initial position
    assertEquals(150, bullet.getX(), "Bullet X position should be at tank's right edge");
    assertEquals(125, bullet.getY(), "Bullet Y position should be at tank's center");
    
    // Verify bullet's dimensions
    assertEquals(10, bullet.getWidth(), "Bullet width should be 10");
    assertEquals(10, bullet.getHeight(), "Bullet height should be 10");
  }

  /**
   * Tests core rule: bullet movement functionality.
   * This validates another small core rule of the game.
   */
  @Test
  public void testBulletMovement() {
    // Create a bullet at position (100, 100)
    Bullet bullet = new Bullet(100, 100);
    
    // Verify initial position
    assertEquals(100, bullet.getX(), "Initial X position should be 100");
    assertEquals(100, bullet.getY(), "Initial Y position should be 100");
    
    // Move the bullet
    bullet.move();
    
    // Verify position after moving
    assertEquals(115, bullet.getX(), "After moving, X position should be 115");
    assertEquals(100, bullet.getY(), "After moving, Y position should remain 100");
  }

  /**
   * Tests core rule: map boundaries functionality.
   * This validates one small core rule of the game.
   */
  @Test
  public void testMapBoundaries() {
    // Create a map
    Map map = new Map();
    
    // Verify map dimensions
    assertEquals(800, map.getWidth(), "Map width should be 800");
    assertEquals(600, map.getHeight(), "Map height should be 600");
    
    // Test points inside boundaries
    assertTrue(map.isInBounds(400, 300), "Point (400, 300) should be inside map");
    assertTrue(map.isInBounds(0, 0), "Point (0, 0) should be inside map");
    assertTrue(map.isInBounds(800, 600), "Point (800, 600) should be inside map");
    
    // Test points outside boundaries
    assertTrue(!map.isInBounds(-1, 300), "Point (-1, 300) should be outside map");
    assertTrue(!map.isInBounds(400, -1), "Point (400, -1) should be outside map");
    assertTrue(!map.isInBounds(801, 300), "Point (801, 300) should be outside map");
    assertTrue(!map.isInBounds(400, 601), "Point (400, 601) should be outside map");
  }
}