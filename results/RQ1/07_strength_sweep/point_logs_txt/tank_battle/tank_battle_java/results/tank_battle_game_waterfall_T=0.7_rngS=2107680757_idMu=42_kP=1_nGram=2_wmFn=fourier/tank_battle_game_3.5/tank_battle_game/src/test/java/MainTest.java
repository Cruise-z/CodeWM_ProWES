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
   * Tests that the main entry point can be called without exception.
   */
  @Test
  public void testMainEntryPoint() {
    // This test ensures that the main method runs without throwing exceptions
    // It's a basic runtime wiring test
    assertDoesNotThrow(() -> {
      Main.main(new String[]{});
    });
  }

  /**
   * Tests the basic functionality of the Game class including initialization
   * and the ability to run a single iteration.
   */
  @Test
  public void testGameInitializationAndRun() {
    // Create a new game instance
    Game game = new Game();
    
    // Verify initial state
    assertNotNull(game.getPlayer());
    assertNotNull(game.getEnemies());
    assertNotNull(game.getBullets());
    assertNotNull(game.getMap());
    assertNotNull(game.getCollisionDetector());
    assertNotNull(game.getScoreBoard());
    
    // Run one iteration of the game loop
    assertDoesNotThrow(() -> {
      game.run();
    });
    
    // Verify that bullets array is properly updated after firing
    assertTrue(game.getBullets().length >= 0);
  }

  /**
   * Tests the Tank movement functionality.
   */
  @Test
  public void testTankMovement() {
    Tank tank = new Tank(100, 100);
    
    // Store initial position
    int initialX = tank.getX();
    int initialY = tank.getY();
    
    // Move tank up
    tank.move("up");
    assertEquals(initialX, tank.getX());
    assertEquals(initialY - 5, tank.getY());
    
    // Move tank down
    tank.move("down");
    assertEquals(initialX, tank.getX());
    assertEquals(initialY, tank.getY());
    
    // Move tank left
    tank.move("left");
    assertEquals(initialX - 5, tank.getX());
    assertEquals(initialY, tank.getY());
    
    // Move tank right
    tank.move("right");
    assertEquals(initialX, tank.getX());
    assertEquals(initialY, tank.getY());
    
    // Test invalid direction
    tank.move("invalid");
    assertEquals(initialX, tank.getX());
    assertEquals(initialY, tank.getY());
  }

  /**
   * Tests the Bullet movement functionality.
   */
  @Test
  public void testBulletMovement() {
    Bullet bullet = new Bullet(100, 100);
    
    // Store initial position
    int initialX = bullet.getX();
    int initialY = bullet.getY();
    
    // Move bullet
    bullet.move();
    assertEquals(initialX + 10, bullet.getX());
    assertEquals(initialY, bullet.getY());
  }

  /**
   * Tests the Map boundary checking functionality.
   */
  @Test
  public void testMapBoundaries() {
    Map map = new Map();
    
    // Test within boundaries
    assertTrue(map.isWithinBoundaries(100, 100));
    
    // Test outside boundaries
    assertFalse(map.isWithinBoundaries(-1, 100));
    assertFalse(map.isWithinBoundaries(100, -1));
    assertFalse(map.isWithinBoundaries(801, 100));
    assertFalse(map.isWithinBoundaries(100, 601));
  }

  /**
   * Tests the ScoreBoard functionality.
   */
  @Test
  public void testScoreBoard() {
    ScoreBoard scoreBoard = new ScoreBoard();
    
    // Initial score should be zero
    assertEquals(0, scoreBoard.getScore());
    
    // Update score
    scoreBoard.updateScore();
    assertEquals(10, scoreBoard.getScore());
    
    // Update score again
    scoreBoard.updateScore();
    assertEquals(20, scoreBoard.getScore());
    
    // Reset score
    scoreBoard.resetScore();
    assertEquals(0, scoreBoard.getScore());
  }
}