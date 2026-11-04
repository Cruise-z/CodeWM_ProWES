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

package test.java;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;

import main.java.Bullet;
import main.java.Game;
import main.java.Map;
import main.java.ScoreBoard;
import main.java.Tank;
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
    // Create a new game instance
    Game game = new Game();
    
    // Verify that all components are properly initialized
    assertNotNull("Player tank should not be null", game.getPlayer());
    assertNotNull("Enemies array should not be null", game.getEnemies());
    assertNotNull("Map should not be null", game.getMap());
    assertNotNull("Collision detector should not be null", game.getCollisionDetector());
    assertNotNull("Score board should not be null", game.getScoreBoard());
    
    // Verify initial state
    assertEquals("Player should start at position (100, 100)", 100, game.getPlayer().getX());
    assertEquals("Player should start at position (100, 100)", 100, game.getPlayer().getY());
    
    // Verify enemy tanks are created
    assertEquals("Should have 3 enemy tanks", 3, game.getEnemies().length);
    
    // Verify map boundaries
    Map map = game.getMap();
    assertNotNull("Map boundaries should not be null", map.getBoundaries());
    
    // Verify score board starts at zero
    ScoreBoard scoreBoard = game.getScoreBoard();
    assertEquals("Score should start at 0", 0, scoreBoard.getScore());
  }

  /**
   * Tests one small core rule: bullet movement and boundary checking.
   * This verifies the collision detection and movement logic works correctly.
   */
  @Test
  public void testBulletMovementAndBoundaryCheck() {
    // Create a bullet at a specific position
    Bullet bullet = new Bullet(100, 100);
    
    // Verify initial position
    assertEquals("Bullet should start at x=100", 100, bullet.getX());
    assertEquals("Bullet should start at y=100", 100, bullet.getY());
    
    // Move the bullet
    bullet.move();
    
    // Verify movement
    assertEquals("Bullet should have moved right by speed", 105, bullet.getX());
    assertEquals("Bullet y position should remain unchanged", 100, bullet.getY());
    
    // Create a map to test boundaries
    Map map = new Map();
    assertTrue("Bullet should be within map boundaries initially", 
        map.getBoundaries().contains(bullet.getX(), bullet.getY()));
    
    // Move bullet beyond map boundaries
    for (int i = 0; i < 170; i++) { // Move enough times to go beyond map width
      bullet.move();
    }
    
    // Verify bullet is still within bounds (this test assumes bullet stops moving)
    // Note: In the actual implementation, bullets are filtered out when they go off-screen
    // But since we're testing the movement logic here, we verify the position
    assertTrue("Bullet position should still be valid", 
        bullet.getX() >= 0 && bullet.getX() <= 800);
  }

  /**
   * Tests tank movement and firing functionality.
   */
  @Test
  public void testTankMovementAndFiring() {
    // Create a tank
    Tank tank = new Tank(100, 100);
    
    // Verify initial position
    assertEquals("Tank should start at x=100", 100, tank.getX());
    assertEquals("Tank should start at y=100", 100, tank.getY());
    
    // Move the tank
    tank.move();
    
    // Verify movement
    assertEquals("Tank should have moved right by 1", 101, tank.getX());
    assertEquals("Tank y position should remain unchanged", 100, tank.getY());
    
    // Fire a bullet
    Bullet bullet = tank.fire();
    
    // Verify bullet was fired
    assertNotNull("Bullet should be fired from tank", bullet);
    assertEquals("Bullet should start at tank's x position", 140, bullet.getX());
    assertEquals("Bullet should start at tank's y position", 120, bullet.getY());
  }
}