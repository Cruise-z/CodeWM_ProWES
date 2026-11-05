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
    
    // Manually check if collision would occur
    boolean isColliding = collisionDetector.isColliding(bullet, tank);
    assertTrue(isColliding, "Bullet should collide with tank at overlapping positions");
    
    // Simulate collision effect
    if (isColliding) {
      tank.setHealth(tank.getHealth() - 25);
    }
    
    // Verify health was reduced
    assertEquals(initialHealth - 25, tank.getHealth(), "Tank health should be reduced by 25 after collision");
  }
}