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
 * This test verifies the basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Tests that the game can be instantiated and run without throwing exceptions.
   * This verifies the basic runtime wiring.
   */
  @Test
  public void testGameInstantiationAndBasicRun() {
    // Verify that we can create a game instance
    Game game = new Game();
    assertNotNull("Game should be instantiated successfully", game);
    
    // Verify that game entities are properly initialized
    assertNotNull("Player tank should be initialized", game.getPlayer());
    assertNotNull("Enemies array should be initialized", game.getEnemies());
    assertEquals("Enemies array should have 3 elements", 3, game.getEnemies().length);
    assertNotNull("Map should be initialized", game.getMap());
    assertNotNull("Collision detector should be initialized", game.getCollisionDetector());
    assertNotNull("Score board should be initialized", game.getScoreBoard());
  }

  /**
   * Tests the core rule of bullet movement.
   * Verifies that bullets move correctly when their move() method is called.
   */
  @Test
  public void testBulletMovement() {
    // Create a bullet at position (100, 100)
    Bullet bullet = new Bullet(100, 100);
    
    // Verify initial position
    assertEquals("Bullet X position should be 100", 100, bullet.getX());
    assertEquals("Bullet Y position should be 100", 100, bullet.getY());
    
    // Move the bullet
    bullet.move();
    
    // Verify updated position
    assertEquals("Bullet X position should be 115 after moving", 115, bullet.getX());
    assertEquals("Bullet Y position should remain 100", 100, bullet.getY());
  }

  /**
   * Tests the core rule of tank movement.
   * Verifies that tanks move correctly when their move() method is called.
   */
  @Test
  public void testTankMovement() {
    // Create a tank at position (100, 100)
    Tank tank = new Tank(100, 100);
    
    // Verify initial position
    assertEquals("Tank X position should be 100", 100, tank.getX());
    assertEquals("Tank Y position should be 100", 100, tank.getY());
    
    // Move the tank
    tank.move();
    
    // Verify updated position
    assertEquals("Tank X position should be 110 after moving", 110, tank.getX());
    assertEquals("Tank Y position should remain 100", 100, tank.getY());
  }

  /**
   * Tests the core rule of bullet firing.
   * Verifies that tanks can fire bullets correctly.
   */
  @Test
  public void testTankFiring() {
    // Create a tank at position (100, 100)
    Tank tank = new Tank(100, 100);
    
    // Fire a bullet
    Bullet bullet = tank.fire();
    
    // Verify that a bullet was created
    assertNotNull("Bullet should be fired", bullet);
    
    // Verify bullet position matches tank position
    assertEquals("Bullet X position should match tank X", 100, bullet.getX());
    assertEquals("Bullet Y position should match tank Y", 100, bullet.getY());
  }

  /**
   * Tests the core rule of map boundaries.
   * Verifies that the map returns correct boundaries.
   */
  @Test
  public void testMapBoundaries() {
    // Create a map
    Map map = new Map();
    
    // Get boundaries
    Rectangle boundaries = map.getBoundaries();
    
    // Verify boundaries
    assertNotNull("Boundaries should not be null", boundaries);
    assertEquals("Map width should be 800", 800, boundaries.width);
    assertEquals("Map height should be 600", 600, boundaries.height);
    assertEquals("Map x should be 0", 0, boundaries.x);
    assertEquals("Map y should be 0", 0, boundaries.y);
  }
}