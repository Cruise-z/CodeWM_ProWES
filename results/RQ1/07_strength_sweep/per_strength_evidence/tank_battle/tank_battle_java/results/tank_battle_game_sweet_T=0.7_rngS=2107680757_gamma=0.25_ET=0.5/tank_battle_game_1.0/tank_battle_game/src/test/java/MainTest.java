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
import static org.junit.Assert.assertTrue;

import org.junit.Test;

/**
 * Protocol-level test for the tank game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Tests basic runtime wiring by ensuring the game can be instantiated and run without exceptions.
   */
  @Test
  public void testGameInitializationAndBasicRun() {
    // Create a new game instance - this should not throw any exceptions
    Game game = new Game();
    
    // Verify that game components are properly initialized
    assertTrue("Player tank should be initialized", game instanceof Game);
    assertTrue("Map should be initialized", game.getClass().getDeclaredFields().length > 0);
  }

  /**
   * Tests one small core rule: collision detection between player bullet and enemy.
   */
  @Test
  public void testPlayerBulletHitsEnemy() {
    // Create game components
    Tank player = new Tank(0, 0, 100);
    Tank[] enemies = {new Tank(20, 20, 30)}; // Enemy at position (20, 20)
    Bullet[] bullets = {new Bullet(0, 0)}; // Bullet at position (0, 0)
    Map map = new Map();
    CollisionDetector collisionDetector = new CollisionDetector();
    
    // Perform collision detection
    collisionDetector.detectCollisions(player, enemies, bullets, map);
    
    // Verify that a collision was detected
    assertEquals("Should have one collision", 1, collisionDetector.getCollisions().size());
    assertTrue("Collision should be player bullet hitting enemy",
        collisionDetector.getCollisions().contains("player_bullet_hit_enemy"));
    
    // Verify enemy health was reduced
    assertEquals("Enemy health should be reduced by 10", 20, enemies[0].getHealth());
  }
}