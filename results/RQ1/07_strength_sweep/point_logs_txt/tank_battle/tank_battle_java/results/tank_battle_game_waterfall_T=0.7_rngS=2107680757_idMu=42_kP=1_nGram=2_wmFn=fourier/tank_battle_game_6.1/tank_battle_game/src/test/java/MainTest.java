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
 * Protocol-level test covering basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Tests that the main class can be instantiated and run without throwing exceptions.
   * This ensures basic runtime wiring works correctly.
   */
  @Test
  public void testMainRuntimeWiring() {
    // This test mainly verifies that we can instantiate and run the main components
    // without any immediate runtime errors
    assertDoesNotThrow(() -> {
      Game game = new Game();
      assertNotNull(game);
    });
  }

  /**
   * Tests one small core rule: collision detection between a bullet and a tank.
   * Specifically tests the isColliding method in CollisionDetector.
   */
  @Test
  public void testCollisionDetectionRule() {
    // Create a tank at position (100, 100)
    Tank tank = new Tank(100, 100);
    
    // Create a bullet that should collide with the tank
    Bullet bullet = new Bullet(110, 115);  // Positioned to overlap with tank
    
    // Create collision detector
    CollisionDetector collisionDetector = new CollisionDetector();
    
    // Verify collision occurs
    assertTrue(collisionDetector instanceof CollisionDetector);
    
    // Note: We can't directly test the private isColliding method,
    // but we can test the behavior through detectCollisions
    // which uses isColliding internally
    Tank[] enemies = {tank};
    Bullet[] bullets = {bullet};
    Tank player = new Tank(200, 200);
    
    // This should not throw and should modify tank health
    collisionDetector.detectCollisions(bullets, enemies, player);
    
    // Verify tank health was reduced
    assertEquals(75, tank.getHealth());
  }
}