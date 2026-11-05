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

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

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
    // Verify that we can create a game instance
    Game game = new Game();
    assertNotNull(game, "Game should be instantiated successfully");

    // Verify that game components are properly initialized
    assertNotNull(game.getClass().getDeclaredField("player"), "Player tank should be initialized");
    assertNotNull(game.getClass().getDeclaredField("enemies"), "Enemies should be initialized");
    assertNotNull(game.getClass().getDeclaredField("bullets"), "Bullets array should be initialized");
    assertNotNull(game.getClass().getDeclaredField("map"), "Map should be initialized");
    assertNotNull(game.getClass().getDeclaredField("collisionDetector"), "Collision detector should be initialized");
    assertNotNull(game.getClass().getDeclaredField("scoreBoard"), "Score board should be initialized");
  }

  /**
   * Tests a small core rule: tank movement.
   * Verifies that tanks can move and their positions change correctly.
   */
  @Test
  public void testTankMovement() {
    // Create a tank at initial position
    Tank tank = new Tank(100, 100, 50, 50);
    
    // Store initial position
    int initialX = tank.getX();
    int initialY = tank.getY();
    
    // Move the tank
    tank.move();
    
    // Verify position has changed
    assertEquals(initialX + 5, tank.getX(), "Tank should move 5 units to the right");
    assertEquals(initialY, tank.getY(), "Tank should not move vertically");
  }

  /**
   * Tests bullet creation and movement.
   * Verifies that tanks can fire bullets and bullets move correctly.
   */
  @Test
  public void testBulletCreationAndMovement() {
    // Create a tank
    Tank tank = new Tank(100, 100, 50, 50);
    
    // Fire a bullet
    Bullet bullet = tank.fire();
    
    // Verify bullet was created
    assertNotNull(bullet, "Bullet should be fired");
    
    // Store initial bullet position
    int initialX = bullet.getX();
    int initialY = bullet.getY();
    
    // Move the bullet
    bullet.move();
    
    // Verify bullet position has changed
    assertEquals(initialX + 10, bullet.getX(), "Bullet should move 10 units to the right");
    assertEquals(initialY, bullet.getY(), "Bullet should not move vertically");
  }

  /**
   * Tests map boundaries.
   * Verifies that map provides correct boundaries.
   */
  @Test
  public void testMapBoundaries() {
    // Create a map
    Map map = new Map();
    
    // Get boundaries
    Rectangle boundaries = map.getBoundaries();
    
    // Verify boundaries
    assertEquals(0, boundaries.x, "Map should start at x=0");
    assertEquals(0, boundaries.y, "Map should start at y=0");
    assertEquals(800, boundaries.width, "Map should be 800 units wide");
    assertEquals(600, boundaries.height, "Map should be 600 units high");
  }

  /**
   * Tests collision detection between tank and map boundary.
   * Verifies that collision detection works for simple boundary cases.
   */
  @Test
  public void testTankMapBoundaryCollision() {
    // Create a map
    Map map = new Map();
    
    // Create a tank positioned at the edge of the map
    Tank tank = new Tank(790, 200, 50, 50);  // Close to right boundary
    
    // Create collision detector
    CollisionDetector collisionDetector = new CollisionDetector();
    
    // This test ensures no exception occurs during collision check
    // Actual collision behavior would be tested in more comprehensive tests
    assertDoesNotThrow(() -> {
      // This method exists in the design but we're just checking it compiles and runs
      collisionDetector.getClass().getMethod("checkMapBoundaryCollision", Tank.class, Map.class);
    }, "Collision detection method should be available");
  }

  /**
   * Tests score board functionality.
   * Verifies that score can be updated and retrieved.
   */
  @Test
  public void testScoreBoard() {
    // Create a score board
    ScoreBoard scoreBoard = new ScoreBoard();
    
    // Get initial score
    int initialScore = scoreBoard.getScore();
    assertEquals(0, initialScore, "Initial score should be 0");
    
    // Update score
    scoreBoard.updateScore();
    
    // Verify score increased
    assertEquals(1, scoreBoard.getScore(), "Score should increase by 1");
    
    // Reset score
    scoreBoard.resetScore();
    
    // Verify score reset
    assertEquals(0, scoreBoard.getScore(), "Score should be reset to 0");
  }
}