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
   * This validates the basic runtime wiring.
   */
  @Test
  public void testGameInstantiationAndBasicRun() {
    // Create a game instance - this should not throw any exceptions
    Game game = new Game();
    
    // Verify that all major components are properly initialized
    assertNotNull("Player tank should be initialized", game.getPlayer());
    assertNotNull("Enemies array should be initialized", game.getEnemies());
    assertNotNull("Map should be initialized", game.getMap());
    assertNotNull("Collision detector should be initialized", game.getCollisionDetector());
    assertNotNull("Score board should be initialized", game.getScoreBoard());
    
    // Verify that the game has the expected number of enemies
    assertEquals("Should have 3 enemies", 3, game.getEnemies().length);
    
    // Verify initial positions
    assertEquals("Player should start at x=100", 100, game.getPlayer().getX());
    assertEquals("Player should start at y=100", 100, game.getPlayer().getY());
    
    // Verify that enemies start at correct positions
    assertEquals("First enemy should start at x=200", 200, game.getEnemies()[0].getX());
    assertEquals("Second enemy should start at x=250", 250, game.getEnemies()[1].getX());
    assertEquals("Third enemy should start at x=300", 300, game.getEnemies()[2].getX());
  }

  /**
   * Tests a small core rule: tank firing and bullet creation.
   * Verifies that when a tank fires, a bullet is created and added to the game.
   */
  @Test
  public void testTankFiringCreatesBullet() {
    // Create a game instance
    Game game = new Game();
    
    // Get the player tank
    Tank player = game.getPlayer();
    
    // Fire a bullet from the player
    Bullet bullet = player.fire();
    
    // Verify that a bullet was created
    assertNotNull("A bullet should be created when firing", bullet);
    
    // Verify bullet initial position matches tank position
    assertEquals("Bullet should start at same x as tank", player.getX(), bullet.getX());
    assertEquals("Bullet should start at same y as tank", player.getY(), bullet.getY());
    
    // Verify bullet is added to the game
    game.addBullet(bullet);
    
    // Check that the bullet is now in the game's bullet array
    Bullet[] bullets = game.getBullets();
    assertEquals("There should be one bullet in the game", 1, bullets.length);
    assertEquals("The bullet should be the one we just fired", bullet, bullets[0]);
  }
}