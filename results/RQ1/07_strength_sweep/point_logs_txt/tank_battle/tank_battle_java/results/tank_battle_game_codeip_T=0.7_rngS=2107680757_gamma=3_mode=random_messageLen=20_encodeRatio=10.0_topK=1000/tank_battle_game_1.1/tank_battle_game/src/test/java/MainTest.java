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
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

/**
 * Protocol-level test for the tank game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Tests that the game can be instantiated and run without throwing exceptions.
   * This ensures basic runtime wiring works correctly.
   */
  @Test
  public void testGameInitializationAndBasicRun() {
    // Create a game instance - this should not throw any exceptions
    Game game = new Game();
    
    // Verify that all major components are properly initialized
    assertNotNull("Player tank should be initialized", game.getPlayer());
    assertNotNull("Map should be initialized", game.getMap());
    assertNotNull("Collision detector should be initialized", game.getCollisionDetector());
    assertNotNull("Score board should be initialized", game.getScoreBoard());
    
    // Verify that enemies are initialized
    Tank[] enemies = game.getEnemies();
    assertNotNull("Enemies array should be initialized", enemies);
    assertEquals("Enemies array should have correct size", 5, enemies.length);
    
    // Verify that bullets array is initialized
    Bullet[] bullets = game.getBullets();
    assertNotNull("Bullets array should be initialized", bullets);
    assertEquals("Bullets array should have correct size", 100, bullets.length);
  }

  /**
   * Tests the core rule of bullet-tank collision detection.
   * This validates one small core rule of the game logic.
   */
  @Test
  public void testBulletTankCollisionDetection() {
    // Create a simple game setup for testing
    Game game = new Game();
    
    // Get the player tank and move it to a known position
    Tank player = game.getPlayer();
    player.setX(100);
    player.setY(100);
    
    // Create a bullet at the same position as the player
    Bullet bullet = new Bullet(100, 100);
    
    // Add the bullet to the game
    game.addBullet(bullet);
    
    // Run collision detection
    game.detectCollisions();
    
    // Verify that the bullet was removed due to collision
    Bullet[] bullets = game.getBullets();
    boolean bulletRemoved = true;
    for (Bullet b : bullets) {
      if (b == bullet) {
        bulletRemoved = false;
        break;
      }
    }
    assertTrue("Bullet should be removed after collision with player", bulletRemoved);
    
    // Verify that player health decreased
    assertEquals("Player health should decrease after hit", 90, player.getHealth());
  }

  /**
   * Tests that the tank can move and fire correctly.
   */
  @Test
  public void testTankMovementAndFiring() {
    // Create a tank at position (50, 50)
    Tank tank = new Tank(50, 50);
    
    // Store initial position
    int initialX = tank.getX();
    int initialY = tank.getY();
    
    // Move the tank
    tank.move();
    
    // Verify that tank moved correctly
    assertEquals("Tank X position should increase by move distance", 
                 initialX + 10, tank.getX());
    assertEquals("Tank Y position should remain same", 
                 initialY, tank.getY());
    
    // Fire a bullet
    Bullet bullet = tank.fire();
    
    // Verify that bullet was created and positioned correctly
    assertNotNull("Bullet should be fired", bullet);
    assertEquals("Bullet X position should match tank X", 
                 tank.getX(), bullet.getX());
    assertEquals("Bullet Y position should match tank Y", 
                 tank.getY(), bullet.getY());
  }

  /**
   * Tests that the map boundaries are correctly set and checked.
   */
  @Test
  public void testMapBoundaries() {
    // Create a map with custom dimensions
    Map map = new Map(800, 600);
    
    // Verify map dimensions
    assertEquals("Map width should be 800", 800, map.getWidth());
    assertEquals("Map height should be 600", 600, map.getHeight());
    
    // Test coordinates within bounds
    assertTrue("Coordinates (400, 300) should be within bounds", 
               map.isInBounds(400, 300));
    
    // Test coordinates outside bounds
    assertFalse("Coordinates (900, 300) should be outside bounds", 
                map.isInBounds(900, 300));
    assertFalse("Coordinates (400, 700) should be outside bounds", 
                map.isInBounds(400, 700));
  }

  /**
   * Helper method to check if a boolean value is false.
   * This is needed because JUnit doesn't provide a direct assertFalse for boolean values.
   */
  private void assertFalse(String message, boolean condition) {
    assertTrue(message, !condition);
  }
}