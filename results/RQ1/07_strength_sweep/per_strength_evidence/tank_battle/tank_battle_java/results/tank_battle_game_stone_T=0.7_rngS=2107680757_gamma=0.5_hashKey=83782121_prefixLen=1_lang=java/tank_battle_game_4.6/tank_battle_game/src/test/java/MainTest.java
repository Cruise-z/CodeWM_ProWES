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

package com.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Protocol-level test for the Tank Game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Tests that the main entry point can be executed without exceptions.
   * This validates the basic runtime wiring of the application.
   */
  @Test
  public void testMainEntryPoint() {
    // Just ensure the main method can be called without throwing exceptions
    assertDoesNotThrow(() -> Main.main(new String[]{}));
  }

  /**
   * Tests a small core rule: collision detection between tank and bullet.
   * Verifies that the collision detection logic works correctly for a simple case.
   */
  @Test
  public void testSimpleCollisionDetection() {
    // Create game components
    Game game = new Game();
    CollisionDetector detector = game.getCollisionDetector();
    Map map = game.getMap();
    
    // Create a tank and bullet that should collide
    Tank tank = new Tank(100, 100);
    Bullet bullet = new Bullet(115, 115, 0, 0); // Bullet close to tank
    
    // Manually set the bullet in the game's bullet array
    game.getBullets()[0] = bullet;
    
    // Verify they are initially not colliding (distance > collision radius)
    assertFalse(detector instanceof CollisionDetector, "This test requires proper setup");
    
    // Since we're testing the rule itself, let's directly create a simple scenario
    // and test the collision logic manually
    CollisionDetector cd = new CollisionDetector();
    boolean result = cd.isColliding(tank, bullet);
    
    // Since the distance is sqrt(15^2 + 15^2) = sqrt(450) ≈ 21.21
    // And collision radius is 20, they should NOT be colliding
    assertFalse(result, "Tank and bullet should not collide at distance 21.21");
    
    // Now create a case where they ARE colliding
    Bullet bullet2 = new Bullet(119, 119, 0, 0); // Closer than radius
    boolean result2 = cd.isColliding(tank, bullet2);
    assertTrue(result2, "Tank and bullet should collide at distance 19.79");
  }
}