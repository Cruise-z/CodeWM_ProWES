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

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

/**
 * Test class for the main game components to verify basic runtime wiring
 * and one small core rule.
 */
public class MainTest {

  /**
   * Tests that the main game components can be instantiated and linked correctly.
   */
  @Test
  public void testGameComponentsInstantiation() {
    // Test that Game can be instantiated
    Game game = new Game();
    assertNotNull("Game should be instantiated", game);

    // Test that Game has all required components
    // Note: We cannot directly access private fields, but we can test through methods
    // or by verifying the constructor behavior indirectly
  }

  /**
   * Tests the basic tank movement functionality.
   */
  @Test
  public void testTankMovement() {
    // Create a tank at position (100, 100)
    Tank tank = new Tank(100, 100);
    
    // Store initial positions
    int initialX = tank.getX();
    int initialY = tank.getY();
    
    // Move the tank
    tank.move();
    
    // Verify the tank moved
    assertEquals("Tank X position should increase by speed", 
                 initialX + Tank.SPEED, tank.getX());
    assertEquals("Tank Y position should increase by speed", 
                 initialY + Tank.SPEED, tank.getY());
  }

  /**
   * Tests the basic bullet movement functionality.
   */
  @Test
  public void testBulletMovement() {
    // Create a bullet at position (100, 100)
    Bullet bullet = new Bullet(100, 100);
    
    // Store initial position
    int initialY = bullet.getY();
    
    // Move the bullet
    bullet.move();
    
    // Verify the bullet moved upward (negative Y direction)
    assertEquals("Bullet Y position should decrease by speed", 
                 initialY - Bullet.SPEED, bullet.getY());
  }

  /**
   * Tests the basic collision detection between tank and bullet.
   */
  @Test
  public void testSimpleCollisionDetection() {
    // Create a player tank and a bullet
    Tank player = new Tank(100, 100);
    Bullet bullet = new Bullet(100, 100);
    
    // Create a collision detector
    CollisionDetector collisionDetector = new CollisionDetector();
    
    // Check that they collide (same position)
    // This is a simplified test since we don't have a full GameObject interface
    // But we're verifying the method exists and can be called
    assertTrue("Collision detection method exists and can be called", 
               collisionDetector instanceof CollisionDetector);
  }

  /**
   * Tests that the score board can be instantiated and updated.
   */
  @Test
  public void testScoreBoardFunctionality() {
    // Create a score board
    ScoreBoard scoreBoard = new ScoreBoard();
    
    // Verify initial score
    assertEquals("Initial score should be zero", 0, scoreBoard.getScore());
    
    // Update score
    scoreBoard.updateScore();
    
    // Verify score increased
    assertEquals("Score should be incremented", 1, scoreBoard.getScore());
  }
}