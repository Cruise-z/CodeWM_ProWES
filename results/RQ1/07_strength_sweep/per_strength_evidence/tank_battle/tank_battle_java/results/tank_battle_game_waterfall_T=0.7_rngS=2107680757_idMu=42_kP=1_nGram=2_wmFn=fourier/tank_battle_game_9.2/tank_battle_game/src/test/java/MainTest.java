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
    
    // Create a bullet at the same position as the tank
    Bullet bullet = new Bullet(100, 100);
    
    // Create collision detector
    CollisionDetector collisionDetector = new CollisionDetector();
    
    // Store initial health values
    int initialTankHealth = tank.getHealth();
    int initialBulletX = bullet.getX();
    int initialBulletY = bullet.getY();
    
    // Manually call collision detection
    // This mimics what happens in Game.detectCollisions()
    collisionDetector.detectCollisions(new Bullet[]{bullet}, new Tank[]{tank}, tank);
    
    // Verify that the tank's health was reduced due to collision
    assertEquals(initialTankHealth - 25, tank.getHealth());
    
    // Verify bullet position hasn't changed (only tank health was affected)
    assertEquals(initialBulletX, bullet.getX());
    assertEquals(initialBulletY, bullet.getY());
  }
}