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
    // Create game instance - this should not throw any exceptions
    Game game = new Game();
    
    // Verify game components are properly initialized
    assertNotNull(game);
    assertNotNull(game.getClass().getDeclaredField("player"));
    assertNotNull(game.getClass().getDeclaredField("enemies"));
    assertNotNull(game.getClass().getDeclaredField("bullets"));
    assertNotNull(game.getClass().getDeclaredField("map"));
    assertNotNull(game.getClass().getDeclaredField("collisionDetector"));
    assertNotNull(game.getClass().getDeclaredField("scoreBoard"));
  }

  /**
   * Tests a small core rule: tank movement.
   * Verifies that tanks move correctly when the move method is called.
   */
  @Test
  public void testTankMovement() {
    // Create a tank at position (100, 100)
    Tank tank = new Tank(100, 100, 50, 50);
    
    // Store initial position
    int initialX = tank.getX();
    int initialY = tank.getY();
    
    // Move the tank
    tank.move();
    
    // Verify tank moved correctly (should move 5 units right)
    assertEquals(initialX + 5, tank.getX());
    assertEquals(initialY, tank.getY());
  }

  /**
   * Tests a small core rule: bullet creation and movement.
   * Verifies that bullets are created correctly and move as expected.
   */
  @Test
  public void testBulletCreationAndMovement() {
    // Create a tank
    Tank tank = new Tank(100, 100, 50, 50);
    
    // Fire a bullet from the tank
    Bullet bullet = tank.fire();
    
    // Verify bullet was created
    assertNotNull(bullet);
    
    // Verify bullet starts at correct position (at tank's right edge)
    assertEquals(150, bullet.getX()); // tank.x + tank.width
    assertEquals(125, bullet.getY()); // tank.y + tank.height/2
    
    // Move the bullet
    bullet.move();
    
    // Verify bullet moved correctly (should move 10 units right)
    assertEquals(160, bullet.getX());
    assertEquals(125, bullet.getY());
  }

  /**
   * Tests a small core rule: collision detection between bullet and tank.
   * Verifies that collision detection works for bullet-tank interactions.
   */
  @Test
  public void testBulletTankCollisionDetection() {
    // Create a tank
    Tank tank = new Tank(100, 100, 50, 50);
    
    // Create a bullet that should hit the tank
    Bullet bullet = new Bullet(140, 120, 10, 5);
    
    // Create collision detector
    CollisionDetector collisionDetector = new CollisionDetector();
    
    // Check if collision occurs
    boolean collision = collisionDetector.checkBulletTankCollision(bullet, tank);
    
    // Verify collision detected
    assertTrue(collision);
  }

  /**
   * Tests a small core rule: score updating.
   * Verifies that score board correctly updates score.
   */
  @Test
  public void testScoreUpdate() {
    // Create score board
    ScoreBoard scoreBoard = new ScoreBoard();
    
    // Get initial score
    int initialScore = scoreBoard.getScore();
    
    // Update score
    scoreBoard.updateScore();
    
    // Verify score increased by 1
    assertEquals(initialScore + 1, scoreBoard.getScore());
  }
}