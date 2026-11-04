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
   * Tests that the game can be instantiated and run without throwing exceptions.
   * This verifies basic runtime wiring.
   */
  @Test
  public void testGameInstantiationAndBasicRun() {
    // Verify that Game can be instantiated
    Game game = new Game();
    assertNotNull("Game should be instantiated successfully", game);
    
    // Verify that game components are initialized
    assertNotNull("Player tank should be initialized", game.getPlayer());
    assertNotNull("Enemies array should be initialized", game.getEnemies());
    assertEquals("Enemies array should have 3 elements", 3, game.getEnemies().length);
    assertNotNull("Map should be initialized", game.getMap());
    assertNotNull("Collision detector should be initialized", game.getCollisionDetector());
    assertNotNull("Score board should be initialized", game.getScoreBoard());
  }

  /**
   * Tests the basic tank movement functionality.
   * This verifies one small core rule related to tank behavior.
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
    
    // Verify that tank moved correctly
    assertEquals("Tank should have moved by SPEED units in X direction", 
                 initialX + Tank.SPEED, tank.getX());
    assertEquals("Tank Y position should remain unchanged", initialY, tank.getY());
  }

  /**
   * Tests the basic bullet creation and movement functionality.
   * This verifies one small core rule related to bullet behavior.
   */
  @Test
  public void testBulletCreationAndMovement() {
    // Create a bullet at position (50, 50)
    Bullet bullet = new Bullet(50, 50);
    
    // Store initial position
    int initialX = bullet.getX();
    int initialY = bullet.getY();
    
    // Move the bullet
    bullet.move();
    
    // Verify that bullet moved correctly
    assertEquals("Bullet should have moved by SPEED units in X direction", 
                 initialX + Bullet.SPEED, bullet.getX());
    assertEquals("Bullet Y position should remain unchanged", initialY, bullet.getY());
  }

  /**
   * Tests the basic collision detection between bullet and tank.
   * This verifies one small core rule related to collision detection.
   */
  @Test
  public void testCollisionDetection() {
    // Create a game instance
    Game game = new Game();
    
    // Create a bullet at the same position as the player tank
    Tank player = game.getPlayer();
    Bullet bullet = new Bullet(player.getX(), player.getY());
    
    // Add the bullet to the game
    game.addBullet(bullet);
    
    // Store initial player health
    int initialHealth = player.getHealth();
    
    // Run collision detection
    game.getCollisionDetector().detectCollisions(game);
    
    // Verify that player health decreased due to collision
    assertEquals("Player health should decrease by 10 due to collision", 
                 initialHealth - 10, player.getHealth());
  }
}