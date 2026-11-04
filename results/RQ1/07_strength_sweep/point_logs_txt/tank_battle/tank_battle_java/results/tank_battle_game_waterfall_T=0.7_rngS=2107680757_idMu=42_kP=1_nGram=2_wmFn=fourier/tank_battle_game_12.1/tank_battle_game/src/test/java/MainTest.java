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
 * Test class for the main game functionality.
 * This test covers basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Tests that the main class can be instantiated and run without throwing exceptions.
   * This verifies basic runtime wiring.
   */
  @Test
  public void testMainClassInstantiationAndRun() {
    // This test ensures that the Main class can be instantiated and run
    // without throwing exceptions, verifying basic runtime wiring.
    assertDoesNotThrow(() -> {
      Main.main(new String[]{});
    });
  }

  /**
   * Tests the basic core rule of tank movement.
   * Verifies that tanks move correctly when the move method is called.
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
    
    // Verify tank moved correctly
    assertEquals(initialX + Tank.SPEED, tank.getX(), "Tank should move right by SPEED amount");
    assertEquals(initialY, tank.getY(), "Tank should not move vertically");
  }

  /**
   * Tests the basic core rule of bullet movement.
   * Verifies that bullets move correctly when the move method is called.
   */
  @Test
  public void testBulletMovement() {
    // Create a bullet at position (50, 50)
    Bullet bullet = new Bullet(50, 50);
    
    // Store initial position
    int initialX = bullet.getX();
    int initialY = bullet.getY();
    
    // Move the bullet
    bullet.move();
    
    // Verify bullet moved correctly
    assertEquals(initialX + Bullet.SPEED, bullet.getX(), "Bullet should move right by SPEED amount");
    assertEquals(initialY, bullet.getY(), "Bullet should not move vertically");
  }

  /**
   * Tests the basic core rule of collision detection between tanks.
   * Verifies that collision detection works for tanks at the same position.
   */
  @Test
  public void testTankCollisionDetection() {
    // Create two tanks at the same position
    Tank tank1 = new Tank(100, 100);
    Tank tank2 = new Tank(100, 100);
    
    // Create collision detector
    CollisionDetector collisionDetector = new CollisionDetector();
    
    // Verify they are colliding
    assertTrue(collisionDetector.isColliding(tank1, tank2), "Tanks at same position should collide");
  }

  /**
   * Tests the basic core rule of score updating.
   * Verifies that the score board can update score correctly.
   */
  @Test
  public void testScoreBoardUpdate() {
    // Create a score board
    ScoreBoard scoreBoard = new ScoreBoard();
    
    // Store initial score
    int initialScore = scoreBoard.getScore();
    
    // Update score
    scoreBoard.updateScore();
    
    // Verify score increased
    assertEquals(initialScore + 1, scoreBoard.getScore(), "Score should increase by 1 after update");
  }
}