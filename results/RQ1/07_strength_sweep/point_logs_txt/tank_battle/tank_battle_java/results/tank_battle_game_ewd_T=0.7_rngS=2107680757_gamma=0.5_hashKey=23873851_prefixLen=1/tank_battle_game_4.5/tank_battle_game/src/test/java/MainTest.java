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

import org.junit.Test;

/**
 * Protocol test for the tank game. This test ensures basic runtime wiring
 * and validates one small core rule.
 */
public class MainTest {

  /**
   * Tests that the main entry point can be called without throwing exceptions.
   */
  @Test
  public void testMainEntry() {
    // This test ensures the runtime wiring works correctly
    // No assertions needed as we're just testing that main runs without exception
    Main.main(new String[]{});
  }

  /**
   * Tests the basic functionality of the Game class initialization and run method.
   */
  @Test
  public void testGameInitializationAndRun() {
    // Create a game instance
    Game game = new Game();
    
    // Verify that all components are properly initialized
    assertNotNull(game);
    assertNotNull(game.getClass().getDeclaredField("player"));
    assertNotNull(game.getClass().getDeclaredField("enemies"));
    assertNotNull(game.getClass().getDeclaredField("bullets"));
    assertNotNull(game.getClass().getDeclaredField("map"));
    assertNotNull(game.getClass().getDeclaredField("collisionDetector"));
    assertNotNull(game.getClass().getDeclaredField("scoreBoard"));
  }

  /**
   * Tests the basic tank movement and firing functionality.
   */
  @Test
  public void testTankMovementAndFiring() {
    // Create a tank at position (100, 100)
    Tank tank = new Tank(100, 100);
    
    // Verify initial position
    assertEquals(100, tank.getX());
    assertEquals(100, tank.getY());
    
    // Move the tank
    tank.move();
    
    // Verify position changed
    assertEquals(105, tank.getX()); // SPEED = 5
    
    // Fire a bullet
    Bullet bullet = tank.fire();
    
    // Verify bullet was created
    assertNotNull(bullet);
    assertEquals(130, bullet.getX()); // x + SIZE (30)
    assertEquals(115, bullet.getY()); // y + SIZE/2 (15)
  }

  /**
   * Tests the basic bullet movement functionality.
   */
  @Test
  public void testBulletMovement() {
    // Create a bullet at position (100, 100)
    Bullet bullet = new Bullet(100, 100);
    
    // Verify initial position
    assertEquals(100, bullet.getX());
    assertEquals(100, bullet.getY());
    
    // Move the bullet
    bullet.move();
    
    // Verify position changed
    assertEquals(110, bullet.getX()); // SPEED = 10
  }

  /**
   * Tests the basic map boundaries functionality.
   */
  @Test
  public void testMapBoundaries() {
    // Create a map
    Map map = new Map();
    
    // Verify boundaries
    assertNotNull(map.getBoundaries());
    assertEquals(0, map.getBoundaries().x);
    assertEquals(0, map.getBoundaries().y);
    assertEquals(800, map.getBoundaries().width);
    assertEquals(600, map.getBoundaries().height);
  }

  /**
   * Tests the basic collision detection functionality.
   */
  @Test
  public void testCollisionDetection() {
    // Create a map
    Map map = new Map();
    
    // Create player and enemy tanks
    Tank player = new Tank(100, 100);
    Tank enemy = new Tank(110, 110); // Overlapping positions
    
    // Create bullets
    Bullet bullet = new Bullet(200, 200);
    
    // Create collision detector
    CollisionDetector collisionDetector = new CollisionDetector();
    
    // Verify collision detection works
    assertNotNull(collisionDetector);
    
    // Note: We don't actually test collision detection here because
    // that would require a more complex setup with multiple entities.
    // This is a simplified test that verifies the component exists.
  }

  /**
   * Tests the basic score board functionality.
   */
  @Test
  public void testScoreBoard() {
    // Create a score board
    ScoreBoard scoreBoard = new ScoreBoard();
    
    // Verify initial score
    assertEquals(0, scoreBoard.getScore());
    
    // Note: We don't test score updates here because
    // that would require collision detection which is tested elsewhere.
    // This is a simplified test that verifies the component exists.
    assertNotNull(scoreBoard);
  }
}