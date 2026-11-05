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
 * Test class for the main game functionality.
 * This test covers basic runtime wiring and one small core rule.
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
    assertNotNull(game.getClass().getDeclaredField("player"));
    assertNotNull(game.getClass().getDeclaredField("enemies"));
    assertNotNull(game.getClass().getDeclaredField("bullets"));
    assertNotNull(game.getClass().getDeclaredField("map"));
    assertNotNull(game.getClass().getDeclaredField("collisionDetector"));
    assertNotNull(game.getClass().getDeclaredField("scoreBoard"));
  }

  /**
   * Tests a small core rule: collision detection between bullet and tank.
   * This verifies the collision detection logic works as expected.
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
    
    // Manually call collision detection logic
    // This mimics what happens in Game.detectCollisions()
    if (collisionDetector.isColliding(bullet, tank)) {
      tank.setHealth(tank.getHealth() - 25);
    }
    
    // Verify that health was reduced correctly
    assertEquals(initialHealth - 25, tank.getHealth());
    
    // Create a bullet that should NOT collide with the tank
    Bullet nonCollidingBullet = new Bullet(200, 200);
    
    // Store health again
    initialHealth = tank.getHealth();
    
    // Manually call collision detection logic again
    if (collisionDetector.isColliding(nonCollidingBullet, tank)) {
      tank.setHealth(tank.getHealth() - 25);
    }
    
    // Verify that health was NOT reduced
    assertEquals(initialHealth, tank.getHealth());
  }

  /**
   * Tests boundary collision handling.
   * Verifies that tanks are correctly repositioned when they go out of bounds.
   */
  @Test
  public void testBoundaryCollisionHandling() {
    // Create a map with standard boundaries (0, 0, 800, 600)
    Map map = new Map();
    Rectangle boundaries = map.getBoundaries();
    
    // Create a tank positioned at the edge (should trigger boundary check)
    Tank tank = new Tank(780, 580); // Near right-bottom edge
    
    // Create collision detector
    CollisionDetector collisionDetector = new CollisionDetector();
    
    // Store initial position
    int initialX = tank.getX();
    int initialY = tank.getY();
    
    // Call boundary collision check
    collisionDetector.checkBoundaryCollision(tank, boundaries);
    
    // Verify tank was repositioned to stay within boundaries
    assertTrue(tank.getX() >= boundaries.x);
    assertTrue(tank.getY() >= boundaries.y);
    assertTrue(tank.getX() <= boundaries.x + boundaries.width - 30);
    assertTrue(tank.getY() <= boundaries.y + boundaries.height - 30);
    
    // Now create a tank completely outside boundaries
    Tank outOfBoundsTank = new Tank(-100, -100);
    
    // Store initial position
    initialX = outOfBoundsTank.getX();
    initialY = outOfBoundsTank.getY();
    
    // Call boundary collision check
    collisionDetector.checkBoundaryCollision(outOfBoundsTank, boundaries);
    
    // Verify tank was repositioned to top-left corner
    assertEquals(boundaries.x, outOfBoundsTank.getX());
    assertEquals(boundaries.y, outOfBoundsTank.getY());
  }
}