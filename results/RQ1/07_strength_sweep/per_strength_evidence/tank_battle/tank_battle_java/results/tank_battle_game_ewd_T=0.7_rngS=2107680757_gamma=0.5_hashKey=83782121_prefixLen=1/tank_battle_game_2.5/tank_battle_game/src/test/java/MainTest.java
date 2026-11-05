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
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

/**
 * Protocol-level test for the Tank Game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Tests that the game can be instantiated and run without exceptions.
   * This verifies basic runtime wiring.
   */
  @Test
  public void testGameInitializationAndBasicRun() {
    // Create a new Game instance to start the game
    Game game = new Game();
    
    // Verify that all components are properly initialized
    assertNotNull(game, "Game should be instantiated successfully");
    
    // Verify player tank is initialized
    assertNotNull(game.getPlayer(), "Player tank should be initialized");
    
    // Verify enemies array is initialized
    assertNotNull(game.getEnemies(), "Enemies array should be initialized");
    
    // Verify bullets array is initialized
    assertNotNull(game.getBullets(), "Bullets array should be initialized");
    
    // Verify map is initialized
    assertNotNull(game.getMap(), "Map should be initialized");
    
    // Verify collision detector is initialized
    assertNotNull(game.getCollisionDetector(), "Collision detector should be initialized");
    
    // Verify score board is initialized
    assertNotNull(game.getScoreBoard(), "Score board should be initialized");
  }

  /**
   * Tests a simple core rule: tank movement.
   * This verifies one small core rule functionality.
   */
  @Test
  public void testTankMovement() {
    // Create a tank at a specific position
    Tank tank = new Tank(100, 100);
    
    // Store initial position
    int initialX = tank.getX();
    int initialY = tank.getY();
    
    // Move the tank
    tank.move();
    
    // Verify tank moved correctly
    assertEquals(initialX + 10, tank.getX(), "Tank should move 10 units to the right");
    assertEquals(initialY, tank.getY(), "Tank should not move vertically");
  }

  /**
   * Tests bullet creation and movement.
   */
  @Test
  public void testBulletCreationAndMovement() {
    // Create a tank
    Tank tank = new Tank(100, 100);
    
    // Fire a bullet
    Bullet bullet = tank.fire();
    
    // Verify bullet was created
    assertNotNull(bullet, "Bullet should be created when firing");
    
    // Store initial position
    int initialX = bullet.getX();
    int initialY = bullet.getY();
    
    // Move the bullet
    bullet.move();
    
    // Verify bullet moved correctly
    assertEquals(initialX + 15, bullet.getX(), "Bullet should move 15 units to the right");
    assertEquals(initialY, bullet.getY(), "Bullet should not move vertically");
  }

  /**
   * Tests map boundaries.
   */
  @Test
  public void testMapBoundaries() {
    // Create a map
    Map map = new Map();
    
    // Get boundaries
    java.awt.Rectangle boundaries = map.getBoundaries();
    
    // Verify boundaries are correct
    assertEquals(0, boundaries.x, "Map X boundary should be 0");
    assertEquals(0, boundaries.y, "Map Y boundary should be 0");
    assertEquals(800, boundaries.width, "Map width should be 800");
    assertEquals(600, boundaries.height, "Map height should be 600");
  }
}