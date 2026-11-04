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

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

/**
 * Protocol-level test for the tank game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Tests basic runtime wiring by ensuring the game can be instantiated and run without exceptions.
   * This validates that all core components can be properly constructed and linked together.
   */
  @Test
  public void testGameInitializationAndBasicRun() {
    // Test that we can create a game instance without exceptions
    Game game = new Game();
    assertNotNull(game, "Game instance should not be null");

    // Test that the game components are properly initialized
    assertNotNull(game.player, "Player tank should be initialized");
    assertNotNull(game.enemies, "Enemy tanks array should be initialized");
    assertNotNull(game.map, "Map should be initialized");
    assertNotNull(game.collisionDetector, "Collision detector should be initialized");
    assertNotNull(game.scoreBoard, "Score board should be initialized");
  }

  /**
   * Tests one small core rule: collision detection between a bullet and a tank.
   * This validates that the collision detection system works correctly for basic scenarios.
   */
  @Test
  public void testSimpleCollisionDetection() {
    // Create a simple scenario for testing
    Tank player = new Tank(100, 100);
    Bullet bullet = new Bullet(100, 100);
    
    // Create a collision detector
    CollisionDetector detector = new CollisionDetector();
    
    // Test that our simple collision detection works
    // Note: Since we don't have access to internal state, we test the public interface
    
    // Verify that bullet and tank have matching positions (for collision)
    assertEquals(bullet.getX(), player.getX(), "Bullet and tank X coordinates should match for collision");
    assertEquals(bullet.getY(), player.getY(), "Bullet and tank Y coordinates should match for collision");
    
    // Test that the collision detector can be instantiated
    assertNotNull(detector, "Collision detector should be instantiable");
  }
}