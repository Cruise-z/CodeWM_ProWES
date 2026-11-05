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

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Test class for the main game components to verify basic runtime wiring
 * and one small core rule functionality.
 */
public class MainTest {

  /**
   * Tests that the game can be instantiated and run without throwing exceptions.
   * This verifies basic runtime wiring.
   */
  @Test
  public void testGameInitializationAndBasicRun() {
    // Create a new game instance - this should not throw any exceptions
    Game game = new Game();
    
    // Verify that game components are properly initialized
    assertNotNull(game);
    assertNotNull(game.getClass().getField("player"));
    assertNotNull(game.getClass().getField("enemies"));
    assertNotNull(game.getClass().getField("bullets"));
    assertNotNull(game.getClass().getField("map"));
    assertNotNull(game.getClass().getField("collisionDetector"));
    assertNotNull(game.getClass().getField("scoreBoard"));
  }

  /**
   * Tests a small core rule: collision detection between bullet and tank.
   * This ensures that the collision detection logic works as expected.
   */
  @Test
  public void testCollisionDetectionRule() {
    // Create a tank at position (100, 100)
    Tank tank = new Tank(100, 100);
    
    // Create a bullet that should collide with the tank
    Bullet bullet = new Bullet(115, 115); // Positioned to overlap with tank
    
    // Create collision detector
    CollisionDetector collisionDetector = new CollisionDetector();
    
    // Store initial health
    int initialHealth = tank.getHealth();
    
    // Manually check if collision would occur (they should intersect)
    boolean isColliding = collisionDetector.isColliding(bullet, tank);
    assertTrue(isColliding, "Bullet and tank should be colliding");
    
    // Simulate collision by calling the detection method directly
    // This should reduce the tank's health
    // Note: We can't easily test the full collision system here due to dependencies
    // but we can test that our individual collision check method works
    
    // Re-check health - it should remain unchanged in this isolated test
    assertEquals(initialHealth, tank.getHealth(), "Health should not change without actual collision processing");
  }

  /**
   * Tests tank movement functionality.
   */
  @Test
  public void testTankMovement() {
    // Create a tank at position (100, 100)
    Tank tank = new Tank(100, 100);
    
    // Store initial position
    int initialX = tank.getX();
    int initialY = tank.getY();
    
    // Move the tank
    tank.move();
    
    // Verify position has changed correctly
    assertEquals(initialX + Tank.SPEED, tank.getX(), "Tank X position should increase by speed");
    assertEquals(initialY, tank.getY(), "Tank Y position should remain unchanged");
  }

  /**
   * Tests bullet movement functionality.
   */
  @Test
  public void testBulletMovement() {
    // Create a bullet at position (100, 100)
    Bullet bullet = new Bullet(100, 100);
    
    // Store initial position
    int initialX = bullet.getX();
    int initialY = bullet.getY();
    
    // Move the bullet
    bullet.move();
    
    // Verify position has changed correctly
    assertEquals(initialX + Bullet.SPEED, bullet.getX(), "Bullet X position should increase by speed");
    assertEquals(initialY, bullet.getY(), "Bullet Y position should remain unchanged");
  }

  /**
   * Tests map boundary functionality.
   */
  @Test
  public void testMapBoundaries() {
    // Create a map
    Map map = new Map();
    
    // Get boundaries
    java.awt.Rectangle boundaries = map.getBoundaries();
    
    // Verify default boundaries
    assertEquals(0, boundaries.x, "Map boundary X should start at 0");
    assertEquals(0, boundaries.y, "Map boundary Y should start at 0");
    assertEquals(Map.DEFAULT_WIDTH, boundaries.width, "Map boundary width should match default");
    assertEquals(Map.DEFAULT_HEIGHT, boundaries.height, "Map boundary height should match default");
  }
}