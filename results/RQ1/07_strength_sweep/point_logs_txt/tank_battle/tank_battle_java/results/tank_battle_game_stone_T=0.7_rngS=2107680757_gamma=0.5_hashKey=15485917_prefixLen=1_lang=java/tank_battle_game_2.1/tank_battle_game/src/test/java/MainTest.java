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

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

/**
 * Protocol-level test for the tank game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Test that the game can be instantiated and run without throwing exceptions.
   * This validates the basic runtime wiring.
   */
  @Test
  public void testGameInstantiationAndBasicRun() {
    // Verify that we can create a Game instance
    Game game = new Game();
    assertNotNull("Game instance should not be null", game);
    
    // Verify that the game components are properly initialized
    assertNotNull("Player tank should be initialized", game.getPlayer());
    assertNotNull("Enemies array should be initialized", game.getEnemies());
    assertNotNull("Bullets array should be initialized", game.getBullets());
    assertNotNull("Map should be initialized", game.getMap());
    assertNotNull("Collision detector should be initialized", game.getCollisionDetector());
    assertNotNull("Score board should be initialized", game.getScoreBoard());
  }

  /**
   * Test the core rule: collision detection between bullet and tank.
   * This validates one small core rule implementation.
   */
  @Test
  public void testSimpleCollisionDetection() {
    // Create a simple scenario for collision detection
    Tank player = new Tank(100, 100);
    Bullet bullet = new Bullet(115, 115); // Position inside tank area
    
    // Create a mock map with known boundaries
    Map map = new Map();
    Map.Rectangle mapBounds = map.getBoundaries();
    
    // Create a collision detector
    CollisionDetector detector = new CollisionDetector();
    
    // Verify that our simple collision detection works
    boolean isColliding = detector.isColliding(bullet, player);
    assertTrue("Bullet should collide with tank at this position", isColliding);
    
    // Verify that a bullet outside the tank doesn't collide
    Bullet bulletOutside = new Bullet(200, 200);
    boolean isNotColliding = !detector.isColliding(bulletOutside, player);
    assertTrue("Bullet should not collide with tank at this position", isNotColliding);
    
    // Verify map boundary detection
    Bullet bulletOutOfBounds = new Bullet(-10, -10);
    boolean isOutOfBounds = detector.isOutOfBounds(bulletOutOfBounds, mapBounds);
    assertTrue("Bullet should be out of bounds", isOutOfBounds);
  }
}