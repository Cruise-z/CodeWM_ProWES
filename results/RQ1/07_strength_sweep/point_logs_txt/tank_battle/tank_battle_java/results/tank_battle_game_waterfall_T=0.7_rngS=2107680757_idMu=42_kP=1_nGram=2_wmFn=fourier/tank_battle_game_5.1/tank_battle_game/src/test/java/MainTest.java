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
   * Tests that the main class can be instantiated and run without throwing exceptions.
   * This ensures basic runtime wiring works correctly.
   */
  @Test
  public void testMainRuntimeWiring() {
    // This test ensures that the main class can be instantiated and run
    // without throwing exceptions. It verifies basic runtime wiring.
    assertDoesNotThrow(() -> {
      Main.main(new String[]{});
    });
  }

  /**
   * Tests a small core rule: collision detection between a tank and a bullet.
   * This test focuses on the collision detection logic in CollisionDetector.
   */
  @Test
  public void testTankBulletCollisionDetection() {
    // Create test objects
    Tank tank = new Tank(100, 100);
    Bullet bullet = new Bullet(105, 105);  // Close enough to collide
    Map map = new Map();
    Tank[] enemies = {tank};
    Bullet[] bullets = {bullet};
    
    // Create collision detector
    CollisionDetector collisionDetector = new CollisionDetector();
    
    // Store initial health values
    int initialTankHealth = tank.getHealth();
    int initialBulletHealth = 100; // Bullets don't have health in current design
    
    // Execute collision detection
    collisionDetector.detectCollisions(tank, enemies, bullets, map);
    
    // Verify collision resulted in damage to both entities
    // Note: Current implementation modifies health in-place
    assertTrue(tank.getHealth() < initialTankHealth, 
        "Tank health should decrease after collision with bullet");
  }
}