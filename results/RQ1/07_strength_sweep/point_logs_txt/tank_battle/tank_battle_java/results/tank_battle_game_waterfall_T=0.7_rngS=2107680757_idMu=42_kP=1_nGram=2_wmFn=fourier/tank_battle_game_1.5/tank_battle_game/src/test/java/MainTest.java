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

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

/**
 * Protocol-level test for the tank game.
 * Tests basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Tests that the game can be instantiated and run without throwing exceptions.
   * This verifies basic runtime wiring.
   */
  @Test
  public void testGameInitializationAndBasicRun() {
    // Given: A new game instance
    Game game = new Game();

    // When: Running the game once
    game.run();

    // Then: No exceptions should be thrown and the game should be initialized
    assertNotNull(game);
  }

  /**
   * Tests the basic collision detection rule between a bullet and a tank.
   * This verifies one small core rule.
   */
  @Test
  public void testSimpleCollisionDetection() {
    // Given: A bullet and a tank at the same position
    Bullet bullet = new Bullet(100, 100);
    Tank tank = new Tank(100, 100);

    // When: Creating a collision detector and checking for collision
    CollisionDetector detector = new CollisionDetector();
    
    // Simulate what happens in detectCollisions when a bullet hits a tank
    // We directly test the collision logic here
    boolean isColliding = detector.isColliding(bullet, tank);

    // Then: The bullet and tank should be considered colliding
    assertTrue(isColliding, "Bullet and tank at same position should collide");
  }

  /**
   * Tests that a tank can fire a bullet correctly.
   */
  @Test
  public void testTankFiring() {
    // Given: A tank at position (50, 50)
    Tank tank = new Tank(50, 50);

    // When: The tank fires
    Bullet bullet = tank.fire();

    // Then: A bullet should be created at the tank's position
    assertNotNull(bullet, "Tank should fire a bullet");
    assertEquals(50, bullet.getX(), "Bullet X position should match tank X");
    assertEquals(50, bullet.getY(), "Bullet Y position should match tank Y");
  }

  /**
   * Tests that a bullet moves correctly.
   */
  @Test
  public void testBulletMovement() {
    // Given: A bullet at position (100, 100)
    Bullet bullet = new Bullet(100, 100);

    // When: The bullet moves
    bullet.move();

    // Then: The bullet should have moved upward
    assertEquals(100, bullet.getX(), "Bullet X position should remain unchanged");
    assertEquals(95, bullet.getY(), "Bullet Y position should decrease by move distance");
  }
}