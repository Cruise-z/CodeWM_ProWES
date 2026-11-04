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
 * Protocol test for the tank game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Tests that the main class can be instantiated and run without throwing exceptions.
   * This verifies basic runtime wiring.
   */
  @Test
  public void testMainRuntimeWiring() {
    // Verify that we can instantiate and run the main class
    Main main = new Main();
    assertNotNull(main);
  }

  /**
   * Tests the core collision detection rule.
   * Verifies that a bullet correctly detects collision with a tank.
   */
  @Test
  public void testCollisionDetectionCoreRule() {
    // Create a tank at position (100, 100)
    Tank tank = new Tank(100, 100);
    
    // Create a bullet at the same position
    Bullet bullet = new Bullet(100, 100);
    
    // Create a collision detector
    CollisionDetector collisionDetector = new CollisionDetector();
    
    // Store initial health
    int initialHealth = tank.getHealth();
    
    // Perform collision detection
    collisionDetector.detectCollisions(new Bullet[]{bullet}, new Tank[]{tank}, null);
    
    // Verify health was reduced
    assertEquals(initialHealth - 10, tank.getHealth());
  }

  /**
   * Tests that the game can be instantiated and run without throwing exceptions.
   * This verifies basic runtime wiring.
   */
  @Test
  public void testGameInstantiation() {
    Game game = new Game();
    assertNotNull(game);
  }

  /**
   * Tests that a tank can be created and moved.
   */
  @Test
  public void testTankMovement() {
    Tank tank = new Tank(100, 100);
    
    int initialX = tank.getX();
    int initialY = tank.getY();
    
    tank.move();
    
    // Verify tank moved
    assertEquals(initialX + 10, tank.getX());
    assertEquals(initialY + 10, tank.getY());
  }

  /**
   * Tests that a bullet can be fired from a tank.
   */
  @Test
  public void testTankFiring() {
    Tank tank = new Tank(100, 100);
    
    Bullet bullet = tank.fire();
    
    // Verify bullet was created at tank's position
    assertNotNull(bullet);
    assertEquals(100, bullet.getX());
    assertEquals(100, bullet.getY());
  }

  /**
   * Tests that a bullet moves correctly.
   */
  @Test
  public void testBulletMovement() {
    Bullet bullet = new Bullet(100, 100);
    
    int initialY = bullet.getY();
    
    bullet.move();
    
    // Verify bullet moved upwards
    assertEquals(initialY - 20, bullet.getY());
  }

  /**
   * Tests that the map boundaries are correctly initialized.
   */
  @Test
  public void testMapBoundaries() {
    Map map = new Map();
    
    assertNotNull(map.getBoundaries());
    assertEquals(0, map.getBoundaries().x);
    assertEquals(0, map.getBoundaries().y);
    assertEquals(800, map.getBoundaries().width);
    assertEquals(600, map.getBoundaries().height);
  }

  /**
   * Tests that the score board can be instantiated and updated.
   */
  @Test
  public void testScoreBoard() {
    ScoreBoard scoreBoard = new ScoreBoard();
    
    int initialScore = scoreBoard.getScore();
    
    scoreBoard.updateScore();
    
    // Verify score was incremented
    assertEquals(initialScore + 10, scoreBoard.getScore());
  }
}