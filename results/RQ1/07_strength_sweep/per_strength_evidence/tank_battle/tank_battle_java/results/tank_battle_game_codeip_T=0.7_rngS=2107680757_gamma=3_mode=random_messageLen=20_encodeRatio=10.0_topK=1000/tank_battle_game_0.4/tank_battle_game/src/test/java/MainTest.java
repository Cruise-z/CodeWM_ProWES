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
 * Protocol test for the tank game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Tests that the game can be instantiated and run without throwing exceptions.
   * This verifies basic runtime wiring.
   */
  @Test
  public void testGameInstantiationAndBasicRun() {
    // Test that we can create a game instance
    Game game = new Game();
    assertNotNull("Game instance should not be null", game);
    
    // Test that game entities are properly initialized
    Tank player = game.getPlayer();
    assertNotNull("Player tank should not be null", player);
    
    Tank[] enemies = game.getEnemies();
    assertNotNull("Enemies array should not be null", enemies);
    assertEquals("Enemies array should have 3 elements", 3, enemies.length);
    
    for (Tank enemy : enemies) {
      assertNotNull("Each enemy should not be null", enemy);
    }
    
    Bullet[] bullets = game.getBullets();
    assertNotNull("Bullets array should not be null", bullets);
    
    Map map = game.getMap();
    assertNotNull("Map should not be null", map);
    
    CollisionDetector collisionDetector = game.getCollisionDetector();
    assertNotNull("Collision detector should not be null", collisionDetector);
    
    ScoreBoard scoreBoard = game.getScoreBoard();
    assertNotNull("Score board should not be null", scoreBoard);
  }

  /**
   * Tests one small core rule: bullet movement.
   * Verifies that bullets move correctly when fired.
   */
  @Test
  public void testBulletMovement() {
    // Create a tank at a known position
    Tank tank = new Tank(100, 200);
    
    // Fire a bullet from the tank
    Bullet bullet = tank.fire();
    
    // Verify bullet was created
    assertNotNull("Bullet should not be null after firing", bullet);
    
    // Verify bullet starts at tank's position
    assertEquals("Bullet X should match tank X", 100, bullet.getX());
    assertEquals("Bullet Y should match tank Y", 200, bullet.getY());
    
    // Move the bullet
    bullet.move();
    
    // Verify bullet moved correctly (should move upward by 10 units)
    assertEquals("Bullet X should remain unchanged", 100, bullet.getX());
    assertEquals("Bullet Y should decrease by 10", 190, bullet.getY());
  }

  /**
   * Tests one small core rule: tank movement.
   * Verifies that tanks move correctly.
   */
  @Test
  public void testTankMovement() {
    // Create a tank at a known position
    Tank tank = new Tank(100, 200);
    
    // Verify initial position
    assertEquals("Tank X should be 100", 100, tank.getX());
    assertEquals("Tank Y should be 200", 200, tank.getY());
    
    // Move the tank
    tank.move();
    
    // Verify tank moved correctly (should move right by 5 units)
    assertEquals("Tank X should increase by 5", 105, tank.getX());
    assertEquals("Tank Y should remain unchanged", 200, tank.getY());
  }

  /**
   * Tests one small core rule: map boundaries.
   * Verifies that map boundaries are correctly defined.
   */
  @Test
  public void testMapBoundaries() {
    // Create a map
    Map map = new Map();
    
    // Verify map boundaries
    Map.Rectangle boundaries = map.getBoundaries();
    assertNotNull("Map boundaries should not be null", boundaries);
    
    assertEquals("Min X should be 0", 0, boundaries.getX());
    assertEquals("Min Y should be 0", 0, boundaries.getY());
    assertEquals("Width should be 800", 800, boundaries.getWidth());
    assertEquals("Height should be 600", 600, boundaries.getHeight());
    
    // Test point containment
    assertTrue("Point (100, 100) should be within boundaries", 
               boundaries.contains(100, 100));
    assertTrue("Point (0, 0) should be within boundaries", 
               boundaries.contains(0, 0));
    assertTrue("Point (800, 600) should be within boundaries", 
               boundaries.contains(800, 600));
    assertTrue("Point (400, 300) should be within boundaries", 
               boundaries.contains(400, 300));
    
    // Test point outside boundaries
    assertTrue("Point (-1, 100) should be outside boundaries", 
               !boundaries.contains(-1, 100));
    assertTrue("Point (100, -1) should be outside boundaries", 
               !boundaries.contains(100, -1));
    assertTrue("Point (801, 100) should be outside boundaries", 
               !boundaries.contains(801, 100));
    assertTrue("Point (100, 601) should be outside boundaries", 
               !boundaries.contains(100, 601));
  }
}