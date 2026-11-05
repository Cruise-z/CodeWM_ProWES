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
  public void testGameInitialization() {
    // Test that we can create a game instance
    Game game = new Game();
    assertNotNull("Game should be initialized", game);
    
    // Test that game components are properly initialized
    assertNotNull("Player tank should be initialized", game.getPlayer());
    assertNotNull("Enemies array should be initialized", game.getEnemies());
    assertEquals("Enemies array should have 3 elements", 3, game.getEnemies().length);
    assertNotNull("Map should be initialized", game.getMap());
    assertNotNull("Collision detector should be initialized", game.getCollisionDetector());
    assertNotNull("Score board should be initialized", game.getScoreBoard());
  }

  /**
   * Tests the core rule of bullet movement.
   * This verifies one small core rule.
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
    
    // Verify updated position (should move upward by SPEED=10)
    assertEquals("Bullet X position should remain 100", 100, bullet.getX());
    assertEquals("Bullet Y position should be 90 after moving up", 90, bullet.getY());
  }

  /**
   * Tests the core rule of tank movement.
   * This verifies one small core rule.
   */
  @Test
  public void testTankMovement() {
    // Create a tank at position (50, 50)
    Tank tank = new Tank(50, 50);
    
    // Verify initial position
    assertEquals("Tank X position should be 50", 50, tank.getX());
    assertEquals("Tank Y position should be 50", 50, tank.getY());
    
    // Move the tank
    tank.move();
    
    // Verify updated position (should move right by SPEED=5)
    assertEquals("Tank X position should be 55 after moving right", 55, tank.getX());
    assertEquals("Tank Y position should remain 50", 50, tank.getY());
  }

  /**
   * Tests the core rule of map boundaries.
   * This verifies one small core rule.
   */
  @Test
  public void testMapBoundaries() {
    // Create a default map
    Map map = new Map();
    
    // Verify default dimensions
    assertEquals("Map width should be 800", 800, map.getWidth());
    assertEquals("Map height should be 600", 600, map.getHeight());
    
    // Get boundaries rectangle
    java.awt.Rectangle boundaries = map.getBoundaries();
    
    // Verify boundaries
    assertEquals("Boundaries X should be 0", 0, boundaries.x);
    assertEquals("Boundaries Y should be 0", 0, boundaries.y);
    assertEquals("Boundaries width should be 800", 800, boundaries.width);
    assertEquals("Boundaries height should be 600", 600, boundaries.height);
    
    // Test that positions within boundaries are considered inside
    assertTrue("Position (100, 100) should be inside boundaries", 
        boundaries.contains(100, 100));
    
    // Test that positions outside boundaries are considered outside
    assertTrue("Position (0, 0) should be inside boundaries", 
        boundaries.contains(0, 0));
    assertTrue("Position (799, 599) should be inside boundaries", 
        boundaries.contains(799, 599));
    assertTrue("Position (-1, 100) should be outside boundaries", 
        !boundaries.contains(-1, 100));
    assertTrue("Position (100, -1) should be outside boundaries", 
        !boundaries.contains(100, -1));
  }
}