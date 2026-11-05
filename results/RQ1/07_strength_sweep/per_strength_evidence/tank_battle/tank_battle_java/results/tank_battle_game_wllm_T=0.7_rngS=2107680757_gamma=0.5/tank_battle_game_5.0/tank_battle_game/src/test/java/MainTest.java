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
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

/**
 * Protocol-level test for the tank game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Tests that the game can be instantiated and run without exceptions.
   * This validates the basic runtime wiring.
   */
  @Test
  public void testGameInitializationAndBasicRun() {
    // Create a new game instance - this should not throw any exceptions
    Game game = new Game();
    
    // Verify that the game components are properly initialized
    assertTrue(game instanceof Game);
    
    // Verify that the player tank exists
    assertEquals(100, game.getPlayerX());
    assertEquals(100, game.getPlayerY());
    
    // Verify that enemies are initialized
    assertEquals(10, game.getEnemyCount());
    
    // Verify that the map boundaries are set correctly
    assertEquals(0, game.getMapMinX());
    assertEquals(0, game.getMapMinY());
    assertEquals(800, game.getMapMaxX());
    assertEquals(600, game.getMapMaxY());
  }

  /**
   * Tests a simple collision scenario.
   * This validates one small core rule: bullet-tank collision detection.
   */
  @Test
  public void testSimpleCollisionDetection() {
    // Create a simple game scenario
    Game game = new Game();
    
    // Create a bullet at the same position as the player
    Bullet bullet = new Bullet(100, 100);
    
    // Create a collision detector
    CollisionDetector detector = new CollisionDetector();
    
    // Verify that the collision is detected
    assertTrue(detector.isColliding(bullet, game.getPlayerTank()));
    
    // Verify that the player takes damage when hit
    int initialHealth = game.getPlayerHealth();
    game.handleBulletHit(bullet);
    assertEquals(initialHealth - 10, game.getPlayerHealth());
  }
}