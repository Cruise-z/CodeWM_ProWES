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
 * Protocol test for the tank game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Tests that the game can be instantiated and run without throwing exceptions.
   * This verifies basic runtime wiring.
   */
  @Test
  public void testGameInitializationAndBasicRun() {
    // Verify that Game can be instantiated
    Game game = new Game();
    assertNotNull("Game should be instantiable", game);
    
    // Verify that all components are properly initialized
    // Note: We're not testing the actual run() method here since it contains
    // an infinite loop. Instead, we verify initialization.
    assertNotNull("Player tank should be initialized", game.getPlayer());
    assertNotNull("Enemies should be initialized", game.getEnemies());
    assertNotNull("Map should be initialized", game.getMap());
    assertNotNull("Collision detector should be initialized", game.getCollisionDetector());
    assertNotNull("Score board should be initialized", game.getScoreBoard());
  }

  /**
   * Tests one small core rule: bullet movement.
   * Verifies that bullets move correctly after being fired.
   */
  @Test
  public void testBulletMovement() {
    // Create a tank at a known position
    Tank tank = new Tank(100, 100);
    
    // Fire a bullet
    Bullet bullet = tank.fire();
    
    // Verify bullet was created
    assertNotNull("Bullet should be fired", bullet);
    
    // Store initial position
    int initialX = bullet.getX();
    int initialY = bullet.getY();
    
    // Move the bullet
    bullet.move();
    
    // Verify bullet moved correctly
    assertEquals("Bullet should move by MOVE_DISTANCE", 
                 initialX + Bullet.MOVE_DISTANCE, bullet.getX());
    assertEquals("Bullet Y position should remain unchanged", 
                 initialY, bullet.getY());
  }

  /**
   * Tests one small core rule: tank movement.
   * Verifies that tanks move correctly.
   */
  @Test
  public void testTankMovement() {
    // Create a tank at a known position
    Tank tank = new Tank(100, 100);
    
    // Store initial position
    int initialX = tank.getX();
    int initialY = tank.getY();
    
    // Move the tank
    tank.move();
    
    // Verify tank moved correctly
    assertEquals("Tank should move by MOVE_DISTANCE", 
                 initialX + Tank.MOVE_DISTANCE, tank.getX());
    assertEquals("Tank Y position should remain unchanged", 
                 initialY, tank.getY());
  }

  /**
   * Tests one small core rule: map boundary checking.
   * Verifies that the map correctly determines if coordinates are within bounds.
   */
  @Test
  public void testMapBoundaryChecking() {
    // Create a map with default dimensions
    Map map = new Map();
    
    // Test coordinates within bounds
    assertTrue("Coordinates (100, 100) should be within bounds", 
               map.isWithinBounds(100, 100));
    
    // Test coordinates at boundary
    assertTrue("Coordinates at boundary should be within bounds", 
               map.isWithinBounds(0, 0));
    assertTrue("Coordinates at boundary should be within bounds", 
               map.isWithinBounds(map.getWidth(), map.getHeight()));
    
    // Test coordinates outside bounds
    assertFalse("Coordinates (1000, 1000) should be outside bounds", 
                map.isWithinBounds(1000, 1000));
    assertFalse("Coordinates (-10, -10) should be outside bounds", 
                map.isWithinBounds(-10, -10));
  }

  /**
   * Helper method to avoid importing junit.Assert
   */
  private void assertFalse(String message, boolean condition) {
    assertTrue(message, !condition);
  }
}