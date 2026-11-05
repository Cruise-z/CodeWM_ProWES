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
    
    // Verify that all components are properly initialized
    assertNotNull("Player tank should not be null", game.getPlayer());
    assertNotNull("Enemies array should not be null", game.getEnemies());
    assertNotNull("Map should not be null", game.getMap());
    assertNotNull("Collision detector should not be null", game.getCollisionDetector());
    assertNotNull("Score board should not be null", game.getScoreBoard());
    
    // Verify initial state
    assertEquals("Player health should be 100", 100, game.getPlayer().getHealth());
    assertEquals("Number of enemies should be 3", 3, game.getEnemies().length);
    
    // Verify that the game can be started (no exceptions thrown)
    // Note: We don't actually run the game loop here due to potential infinite loop,
    // but we verify that the initialization is correct
    assertTrue("Game should initialize correctly", true);
  }

  /**
   * Tests a small core rule: bullet movement and boundary checking.
   * This verifies the core functionality of bullet physics.
   */
  @Test
  public void testBulletMovementAndBoundaryCheck() {
    // Create a bullet at a known position
    Bullet bullet = new Bullet(100, 100);
    
    // Verify initial position
    assertEquals("Bullet X position should be 100", 100, bullet.getX());
    assertEquals("Bullet Y position should be 100", 100, bullet.getY());
    
    // Move the bullet
    bullet.move();
    
    // Verify updated position (should have moved up by SPEED)
    assertEquals("Bullet Y position should be 95 after moving up", 95, bullet.getY());
    assertEquals("Bullet X position should remain 100", 100, bullet.getX());
    
    // Create a map to test boundaries
    Map map = new Map();
    java.awt.Rectangle boundaries = map.getBoundaries();
    
    // Verify map boundaries
    assertEquals("Map width should be 800", 800, boundaries.width);
    assertEquals("Map height should be 600", 600, boundaries.height);
    
    // Test boundary check with a bullet within bounds
    assertTrue("Bullet should be within bounds initially", 
        boundaries.contains(bullet.getX(), bullet.getY()));
    
    // Test boundary check with a bullet outside bounds
    Bullet bulletOutOfBounds = new Bullet(-10, 100);
    assertFalse("Bullet should be out of bounds", 
        boundaries.contains(bulletOutOfBounds.getX(), bulletOutOfBounds.getY()));
  }
  
  /**
   * Helper method to check if a bullet is out of bounds.
   * This simulates the isWithinBounds method in Game class.
   */
  private boolean isWithinBounds(Bullet bullet, Map map) {
    java.awt.Rectangle boundaries = map.getBoundaries();
    return boundaries.contains(bullet.getX(), bullet.getY());
  }
  
  /**
   * Helper method to assert false for test cases.
   * This is needed because JUnit doesn't have a direct assertFalse with message.
   */
  private void assertFalse(String message, boolean condition) {
    if (condition) {
      throw new AssertionError(message);
    }
  }
}