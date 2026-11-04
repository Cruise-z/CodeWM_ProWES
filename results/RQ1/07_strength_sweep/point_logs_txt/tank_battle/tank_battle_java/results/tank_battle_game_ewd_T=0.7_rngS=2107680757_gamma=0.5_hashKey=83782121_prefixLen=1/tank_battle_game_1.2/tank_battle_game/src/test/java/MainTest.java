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

package com.example.tankgame;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

/**
 * Protocol-level test for the tank game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Tests that the game can be instantiated and run without throwing exceptions.
   * This verifies basic runtime wiring.
   */
  @Test
  public void testGameInitializationAndBasicRun() {
    // Create a game instance - this should not throw any exceptions
    Game game = new Game();
    
    // Verify that all required components are properly initialized
    assertNotNull(game.getPlayer());
    assertNotNull(game.getEnemies());
    assertNotNull(game.getBullets());
    assertNotNull(game.getMap());
    assertNotNull(game.getCollisionDetector());
    assertNotNull(game.getScoreBoard());
    
    // Run one iteration of the game loop
    assertDoesNotThrow(() -> game.run());
  }

  /**
   * Tests a simple core rule: bullet movement.
   * Verifies that bullets move correctly when added to the game.
   */
  @Test
  public void testBulletMovement() {
    // Create a game instance
    Game game = new Game();
    
    // Create a bullet at a specific position
    Bullet bullet = new Bullet(100, 100);
    
    // Add the bullet to the game
    game.addBullet(bullet);
    
    // Store initial position
    int initialX = bullet.getX();
    int initialY = bullet.getY();
    
    // Move bullets once
    game.moveBullets();
    
    // Verify bullet moved correctly
    assertTrue(bullet.getX() > initialX, "Bullet should have moved right");
    assertEquals(initialY, bullet.getY(), "Bullet should not have moved vertically");
  }

  /**
   * Tests tank movement and firing functionality.
   * Verifies that tanks can move and fire bullets correctly.
   */
  @Test
  public void testTankMovementAndFiring() {
    // Create a game instance
    Game game = new Game();
    
    // Get the player tank
    Tank player = game.getPlayer();
    
    // Store initial position
    int initialX = player.getX();
    int initialY = player.getY();
    
    // Move the player tank
    player.move();
    
    // Verify tank moved correctly
    assertTrue(player.getX() > initialX, "Player tank should have moved right");
    assertEquals(initialY, player.getY(), "Player tank should not have moved vertically");
    
    // Fire a bullet from the player
    Bullet bullet = player.fire();
    
    // Verify bullet was created
    assertNotNull(bullet, "Bullet should be created when firing");
    
    // Verify bullet starts at tank's position
    assertEquals(player.getX(), bullet.getX(), "Bullet should start at tank's X position");
    assertEquals(player.getY(), bullet.getY(), "Bullet should start at tank's Y position");
  }
}