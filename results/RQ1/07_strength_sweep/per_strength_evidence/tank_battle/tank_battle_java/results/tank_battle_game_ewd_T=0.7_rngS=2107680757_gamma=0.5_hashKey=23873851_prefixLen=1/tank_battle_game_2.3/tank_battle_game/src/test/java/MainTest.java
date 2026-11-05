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
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

/**
 * Protocol test for the tank game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Tests that the main game can be instantiated and run without throwing exceptions.
   * This verifies basic runtime wiring.
   */
  @Test
  public void testGameInitializationAndBasicRun() {
    // Verify that we can instantiate the game
    Game game = new Game();
    assertNotNull("Game should be instantiated successfully", game);
    
    // Verify that game components are properly initialized
    assertNotNull("Player tank should be initialized", game.getPlayer());
    assertNotNull("Enemies array should be initialized", game.getEnemies());
    assertEquals("Enemies array should have 3 elements", 3, game.getEnemies().length);
    assertNotNull("Map should be initialized", game.getMap());
    assertNotNull("Collision detector should be initialized", game.getCollisionDetector());
    assertNotNull("Score board should be initialized", game.getScoreBoard());
    
    // Verify that bullets array is initialized correctly
    assertNotNull("Bullets array should be initialized", game.getBullets());
  }

  /**
   * Tests one small core rule: bullet movement after firing.
   * This verifies the basic functionality of tank firing and bullet movement.
   */
  @Test
  public void testBulletMovementAfterFiring() {
    // Create a game instance
    Game game = new Game();
    
    // Get player tank
    Tank player = game.getPlayer();
    assertNotNull("Player tank should exist", player);
    
    // Store initial positions
    int initialPlayerX = player.getX();
    int initialPlayerY = player.getY();
    
    // Fire a bullet
    Bullet bullet = player.fire();
    assertNotNull("Bullet should be fired successfully", bullet);
    
    // Verify bullet starts at tank's position
    assertEquals("Bullet X position should match tank's X", initialPlayerX, bullet.getX());
    assertEquals("Bullet Y position should match tank's Y", initialPlayerY, bullet.getY());
    
    // Move the bullet
    bullet.move();
    
    // Verify bullet moved upwards (as per implementation)
    assertEquals("Bullet Y should decrease by MOVE_DISTANCE", 
                 initialPlayerY - Bullet.MOVE_DISTANCE, bullet.getY());
    assertEquals("Bullet X should remain unchanged", initialPlayerX, bullet.getX());
  }
}