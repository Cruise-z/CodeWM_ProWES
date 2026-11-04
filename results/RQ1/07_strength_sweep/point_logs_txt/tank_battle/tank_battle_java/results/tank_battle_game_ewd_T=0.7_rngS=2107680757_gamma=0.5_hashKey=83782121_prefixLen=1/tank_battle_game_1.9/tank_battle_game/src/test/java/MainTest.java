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
 * Protocol-level test for the Tank Game.
 * This test verifies the basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Tests that the game can be instantiated and run without throwing exceptions.
   * This verifies the basic runtime wiring.
   */
  @Test
  public void testGameInitializationAndBasicRun() {
    // Verify that we can create a game instance
    Game game = new Game();
    assertTrue(game != null, "Game should be instantiable");

    // Verify that the game components are properly initialized
    assertEquals(100, game.getPlayer().getHealth(), "Player should start with 100 health");
    assertEquals(10, game.getEnemies().length, "Should have 10 enemies");
    assertEquals(100, game.getBullets().length, "Should have 100 bullet slots");
  }

  /**
   * Tests a simple core rule: tank movement.
   * Verifies that tanks move correctly when their move method is called.
   */
  @Test
  public void testTankMovement() {
    // Create a tank at position (100, 100)
    Tank tank = new Tank(100, 100);
    
    // Store initial position
    int initialX = tank.getX();
    int initialY = tank.getY();
    
    // Move the tank
    tank.move();
    
    // Verify the tank moved correctly
    assertEquals(initialX + 5, tank.getX(), "Tank should move 5 units to the right");
    assertEquals(initialY, tank.getY(), "Tank should not move vertically");
  }

  /**
   * Tests bullet creation and movement.
   * Verifies that bullets are created correctly and move as expected.
   */
  @Test
  public void testBulletCreationAndMovement() {
    // Create a tank and fire a bullet
    Tank tank = new Tank(100, 100);
    Bullet bullet = tank.fire();
    
    // Verify bullet was created at correct position
    assertEquals(100, bullet.getX(), "Bullet should start at tank's x position");
    assertEquals(100, bullet.getY(), "Bullet should start at tank's y position");
    
    // Move the bullet
    bullet.move();
    
    // Verify bullet moved correctly
    assertEquals(110, bullet.getX(), "Bullet should move 10 units to the right");
    assertEquals(100, bullet.getY(), "Bullet should not move vertically");
  }
}