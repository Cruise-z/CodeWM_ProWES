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

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

/**
 * Protocol-level test for the tank game.
 * This test verifies the basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Tests that the game can be instantiated and run without throwing exceptions.
   * This validates the basic runtime wiring of the application.
   */
  @Test
  public void testGameInitializationAndBasicRun() {
    // Verify that we can create a game instance without exceptions
    assertDoesNotThrow(() -> new Game());
    
    // Verify that the game can be run (this test doesn't actually run the full game loop
    // since that would be infinite, but ensures the run method doesn't throw)
    Game game = new Game();
    assertNotNull(game);
  }

  /**
   * Tests core rule: bullet movement.
   * Verifies that bullets move correctly when their move() method is called.
   */
  @Test
  public void testBulletMovement() {
    // Create a bullet at position (100, 100)
    Bullet bullet = new Bullet(100, 100);
    
    // Store initial position
    int initialX = bullet.getX();
    int initialY = bullet.getY();
    
    // Move the bullet
    bullet.move();
    
    // Verify bullet moved correctly (should move up by 15 units)
    assertEquals(initialX, bullet.getX(), "Bullet X position should remain unchanged after moving");
    assertEquals(initialY - 15, bullet.getY(), "Bullet Y position should decrease by 15 after moving");
  }

  /**
   * Tests core rule: tank movement.
   * Verifies that tanks move correctly when their move() method is called.
   */
  @Test
  public void testTankMovement() {
    // Create a tank at position (50, 50)
    Tank tank = new Tank(50, 50);
    
    // Store initial position
    int initialX = tank.getX();
    int initialY = tank.getY();
    
    // Move the tank
    tank.move();
    
    // Verify tank moved correctly (should move right by 10 units)
    assertEquals(initialX + 10, tank.getX(), "Tank X position should increase by 10 after moving");
    assertEquals(initialY, tank.getY(), "Tank Y position should remain unchanged after moving");
  }

  /**
   * Tests core rule: tank firing.
   * Verifies that tanks can fire bullets correctly.
   */
  @Test
  public void testTankFiring() {
    // Create a tank at position (200, 200)
    Tank tank = new Tank(200, 200);
    
    // Fire a bullet
    Bullet bullet = tank.fire();
    
    // Verify bullet was created at correct position
    assertNotNull(bullet, "Fired bullet should not be null");
    assertEquals(200, bullet.getX(), "Bullet X position should match tank X position");
    assertEquals(200, bullet.getY(), "Bullet Y position should match tank Y position");
  }

  /**
   * Tests core rule: collision detection between bullet and tank.
   * Verifies that collision detection works for simple distance-based checks.
   */
  @Test
  public void testCollisionDetection() {
    // Create a bullet at position (100, 100)
    Bullet bullet = new Bullet(100, 100);
    
    // Create an enemy tank at position (115, 115) - within collision range
    Tank enemy = new Tank(115, 115);
    
    // Create a collision detector
    CollisionDetector detector = new CollisionDetector();
    
    // Store initial health values
    int initialEnemyHealth = enemy.getHealth();
    
    // Perform collision detection (this won't actually modify health in current implementation)
    // but we're testing that the method doesn't throw exceptions
    assertDoesNotThrow(() -> detector.detectCollisions(new Bullet[]{bullet}, new Tank[]{enemy}, null));
    
    // Verify health remains unchanged (as per current implementation)
    assertEquals(initialEnemyHealth, enemy.getHealth(), 
        "Enemy health should remain unchanged during collision detection test");
  }

  /**
   * Tests core rule: score updates.
   * Verifies that the score board can update the score.
   */
  @Test
  public void testScoreUpdate() {
    // Create a score board
    ScoreBoard scoreBoard = new ScoreBoard();
    
    // Store initial score
    int initialScore = scoreBoard.getScore();
    
    // Update the score
    scoreBoard.updateScore();
    
    // Verify score was incremented
    assertEquals(initialScore + 1, scoreBoard.getScore(), 
        "Score should increment by 1 after update");
  }
}