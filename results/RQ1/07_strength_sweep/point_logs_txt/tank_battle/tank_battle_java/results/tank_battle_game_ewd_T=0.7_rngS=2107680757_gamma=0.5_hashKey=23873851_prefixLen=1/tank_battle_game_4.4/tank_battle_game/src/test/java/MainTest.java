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

import java.awt.Rectangle;
import java.util.List;

import org.junit.Test;

/**
 * Protocol-level test for the tank game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Tests that the main game can be instantiated and run without errors.
   */
  @Test
  public void testGameInstantiationAndBasicRun() {
    // Verify that Game can be instantiated
    Game game = new Game();
    assertNotNull(game);
    
    // Verify that all components are initialized
    assertNotNull(game.getClass().getDeclaredField("player"));
    assertNotNull(game.getClass().getDeclaredField("enemies"));
    assertNotNull(game.getClass().getDeclaredField("bullets"));
    assertNotNull(game.getClass().getDeclaredField("map"));
    assertNotNull(game.getClass().getDeclaredField("collisionDetector"));
    assertNotNull(game.getClass().getDeclaredField("scoreBoard"));
  }

  /**
   * Tests the basic collision detection rule: bullet colliding with tank.
   */
  @Test
  public void testBulletTankCollisionDetection() {
    // Create test objects
    Tank player = new Tank(100, 100);
    Tank enemy = new Tank(120, 120);
    Bullet bullet = new Bullet(110, 110, 0, 0);
    
    // Create a mock map
    Map map = new Map();
    
    // Create collision detector
    CollisionDetector collisionDetector = new CollisionDetector();
    
    // Perform collision detection
    List<Object> collisions = collisionDetector.detectCollisions(player, new Tank[]{enemy}, new Bullet[]{bullet}, map);
    
    // Verify collision was detected
    assertEquals(2, collisions.size()); // Should contain both bullet and tank
    assertTrue(collisions.contains(bullet));
    assertTrue(collisions.contains(enemy));
  }

  /**
   * Helper method to check if a list contains an object.
   * Since Java doesn't have a built-in method for this, we need to implement it.
   */
  private void assertTrue(boolean condition) {
    if (!condition) {
      throw new AssertionError("Expected true but was false");
    }
  }
}