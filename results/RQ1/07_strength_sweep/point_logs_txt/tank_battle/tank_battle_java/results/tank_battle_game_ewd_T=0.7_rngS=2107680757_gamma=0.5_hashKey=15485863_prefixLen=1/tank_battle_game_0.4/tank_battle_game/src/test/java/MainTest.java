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
   * Tests that the game can be instantiated and run without throwing exceptions.
   * This verifies basic runtime wiring.
   */
  @Test
  public void testGameInitializationAndBasicRun() {
    // Create a game instance
    Game game = new Game();
    
    // Verify that all required components are properly initialized
    assertNotNull("Player tank should not be null", game.getPlayer());
    assertNotNull("Enemies array should not be null", game.getEnemies());
    assertNotNull("Map should not be null", game.getMap());
    assertNotNull("Collision detector should not be null", game.getCollisionDetector());
    assertNotNull("Score board should not be null", game.getScoreBoard());
    
    // Verify that the game has default values set correctly
    assertEquals("Player should start at x=100", 100, game.getPlayer().getX());
    assertEquals("Player should start at y=100", 100, game.getPlayer().getY());
    assertEquals("There should be 3 enemies", 3, game.getEnemies().length);
    
    // Verify that enemies are properly initialized
    for (int i = 0; i < game.getEnemies().length; i++) {
      assertNotNull("Enemy " + i + " should not be null", game.getEnemies()[i]);
      assertEquals("Enemy " + i + " should start at correct x position", 
          200 + i * 100, game.getEnemies()[i].getX());
      assertEquals("Enemy " + i + " should start at correct y position", 
          200, game.getEnemies()[i].getY());
    }
    
    // Verify that initially there are no bullets
    assertEquals("Initially there should be no bullets", 0, game.getBullets().length);
  }

  /**
   * Tests one small core rule: bullet movement.
   * This verifies that bullets move correctly when fired.
   */
  @Test
  public void testBulletMovement() {
    // Create a tank and fire a bullet
    Tank tank = new Tank(100, 100);
    Bullet bullet = tank.fire();
    
    // Verify bullet is created with correct initial position
    assertEquals("Bullet should start at tank's x position", 140, bullet.getX());
    assertEquals("Bullet should start at tank's y position", 120, bullet.getY());
    
    // Move the bullet
    bullet.move();
    
    // Verify bullet moved correctly
    assertEquals("Bullet should have moved right by 10 units", 150, bullet.getX());
    assertEquals("Bullet y position should remain unchanged", 120, bullet.getY());
  }

  /**
   * Tests that the game can be started and stopped.
   */
  @Test
  public void testGameStartStop() {
    Game game = new Game();
    
    // Initially game should not be running
    assertTrue("Game should not be running initially", !game.isRunning());
    
    // Start the game (this would normally run the game loop)
    // We're just testing the state change here
    game.setRunning(true);
    assertTrue("Game should be running after setting to true", game.isRunning());
    
    // Stop the game
    game.setRunning(false);
    assertTrue("Game should not be running after setting to false", !game.isRunning());
  }
}