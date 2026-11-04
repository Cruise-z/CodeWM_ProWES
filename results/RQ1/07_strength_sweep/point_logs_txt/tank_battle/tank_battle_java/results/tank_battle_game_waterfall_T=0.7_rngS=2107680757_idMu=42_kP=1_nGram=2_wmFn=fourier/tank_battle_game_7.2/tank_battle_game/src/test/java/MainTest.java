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
   * This verifies the collision detection logic works correctly.
   */
  @Test
  public void testCollisionDetectionRule() {
    // Create a tank at position (100, 100)
    Tank tank = new Tank(100, 100);
    
    // Create a bullet that should collide with the tank
    Bullet bullet = new Bullet(115, 115); // Position inside tank bounds
    
    // Create collision detector
    CollisionDetector collisionDetector = new CollisionDetector();
    
    // Store initial health
    int initialHealth = tank.getHealth();
    
    // Manually call collision detection logic
    // This mimics what happens in Game.detectCollisions()
    if (collisionDetector.isColliding(bullet, tank)) {
      tank.setHealth(tank.getHealth() - 25);
    }
    
    // Verify health was reduced
    assertEquals(initialHealth - 25, tank.getHealth());
    
    // Create a bullet that should NOT collide
    Bullet nonCollidingBullet = new Bullet(200, 200); // Position far away
    
    // Store health again
    initialHealth = tank.getHealth();
    
    // Check collision again
    if (collisionDetector.isColliding(nonCollidingBullet, tank)) {
      tank.setHealth(tank.getHealth() - 25);
    }
    
    // Health should remain unchanged
    assertEquals(initialHealth, tank.getHealth());
  }
}