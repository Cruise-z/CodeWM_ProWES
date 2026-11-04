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
 * Protocol test for the tank game. This test ensures basic runtime wiring
 * and validates one small core rule from the game logic.
 */
public class MainTest {

  /**
   * Tests that the game can be instantiated and run without throwing exceptions.
   * This validates the basic runtime wiring.
   */
  @Test
  public void testGameInstantiationAndBasicRun() {
    // Create a new game instance - this should not throw any exceptions
    Game game = new Game();
    
    // Run the game once - this should not throw any exceptions
    game.run();
    
    // Verify that the game components were initialized properly
    assertNotNull(game);
    assertNotNull(game.player);
    assertNotNull(game.enemies);
    assertNotNull(game.bullets);
    assertNotNull(game.map);
    assertNotNull(game.collisionDetector);
    assertNotNull(game.scoreBoard);
  }

  /**
   * Tests one small core rule: collision detection between a tank and a bullet.
   * This validates the collision detection logic without requiring external dependencies.
   */
  @Test
  public void testTankBulletCollisionDetection() {
    // Create a tank at position (0, 0)
    Tank tank = new Tank(0, 0);
    
    // Create a bullet at the same position (should collide)
    Bullet bullet = new Bullet(0, 0);
    
    // Create a collision detector
    CollisionDetector collisionDetector = new CollisionDetector();
    
    // Manually check the collision condition
    boolean isColliding = collisionDetector.isColliding(tank, bullet);
    
    // Assert that they are colliding since they are at the exact same position
    assertTrue(isColliding, "Tank and bullet at the same position should be colliding");
    
    // Create a bullet at a position further away (should not collide)
    Bullet distantBullet = new Bullet(20, 20);
    boolean isNotColliding = collisionDetector.isColliding(tank, distantBullet);
    
    // Assert that they are not colliding due to distance
    assertFalse(isNotColliding, "Tank and bullet at different positions should not be colliding");
  }
}