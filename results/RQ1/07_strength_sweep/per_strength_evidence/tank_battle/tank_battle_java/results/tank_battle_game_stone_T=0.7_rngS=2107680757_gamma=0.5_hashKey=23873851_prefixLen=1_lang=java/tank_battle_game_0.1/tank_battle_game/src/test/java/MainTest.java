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
   * This verifies basic runtime wiring.
   */
  @Test
  public void testGameInitialization() {
    // Verify that Game can be instantiated
    Game game = new Game();
    assertNotNull("Game should be instantiated successfully", game);
  }

  /**
   * Test the core collision detection rule.
   * Verifies that a bullet collides with a tank when they are close enough.
   */
  @Test
  public void testCollisionDetectionRule() {
    // Create a collision detector
    CollisionDetector collisionDetector = new CollisionDetector();
    
    // Create a player tank at position (100, 100)
    Tank player = new Tank(100, 100);
    
    // Create an enemy tank at position (105, 105) - within collision radius
    Tank enemy = new Tank(105, 105);
    
    // Create a bullet at position (102, 102) - within collision radius of enemy
    Bullet bullet = new Bullet(102, 102);
    
    // Create a map
    Map map = new Map();
    
    // Create bullet array with our bullet
    Bullet[] bullets = {bullet};
    
    // Create enemy array with our enemy
    Tank[] enemies = {enemy};
    
    // Verify that the enemy has full health before collision
    assertEquals("Enemy should start with full health", 100, enemy.getHealth());
    
    // Run collision detection
    collisionDetector.detectCollisions(player, enemies, bullets, map);
    
    // Verify that the enemy took damage from the bullet
    assertEquals("Enemy should have taken damage", 75, enemy.getHealth());
  }
}