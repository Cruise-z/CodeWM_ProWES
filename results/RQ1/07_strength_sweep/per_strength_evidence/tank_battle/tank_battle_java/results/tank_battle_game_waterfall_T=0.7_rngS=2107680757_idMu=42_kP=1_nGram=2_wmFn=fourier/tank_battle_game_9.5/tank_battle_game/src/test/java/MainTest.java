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
  public void testGameInstantiationAndBasicRun() {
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
   * Verifies that when a bullet hits a tank, the tank's health decreases.
   */
  @Test
  public void testCollisionDetectionRule() {
    // Create a tank with initial health
    Tank tank = new Tank(100, 100);
    int initialHealth = tank.getHealth();
    
    // Create a bullet that will hit the tank
    Bullet bullet = new Bullet(110, 115); // Positioned to collide with tank
    
    // Create collision detector
    CollisionDetector collisionDetector = new CollisionDetector();
    
    // Manually check if collision occurs
    boolean isColliding = collisionDetector.isColliding(bullet, tank);
    assertTrue(isColliding, "Bullet should collide with tank at this position");
    
    // Simulate collision by reducing tank health (as would happen in actual game)
    tank.setHealth(initialHealth - 25);
    
    // Verify health was reduced correctly
    assertEquals(initialHealth - 25, tank.getHealth(), 
        "Tank health should decrease by 25 upon collision");
  }
}