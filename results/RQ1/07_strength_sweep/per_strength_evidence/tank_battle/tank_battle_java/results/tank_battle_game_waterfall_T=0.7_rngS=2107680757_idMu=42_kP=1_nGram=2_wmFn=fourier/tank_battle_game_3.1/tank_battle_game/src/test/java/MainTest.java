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
   * Tests the basic game functionality including tank movement and firing.
   */
  @Test
  public void testBasicGameFunctionality() {
    // Create a game instance
    Game game = new Game();
    
    // Verify initial state
    assertNotNull(game.getPlayer());
    assertNotNull(game.getEnemies());
    assertNotNull(game.getBullets());
    assertNotNull(game.getMap());
    assertNotNull(game.getCollisionDetector());
    assertNotNull(game.getScoreBoard());
    
    // Test tank movement
    Tank player = game.getPlayer();
    int initialX = player.getX();
    int initialY = player.getY();
    
    player.move('R'); // Move right
    assertEquals(initialX + 5, player.getX());
    assertEquals(initialY, player.getY());
    
    player.move('D'); // Move down
    assertEquals(initialX + 5, player.getX());
    assertEquals(initialY + 5, player.getY());
    
    // Test firing a bullet
    Bullet bullet = player.fire();
    assertNotNull(bullet);
    assertEquals(player.getX(), bullet.getX());
    assertEquals(player.getY(), bullet.getY());
    
    // Test that bullet moves
    int initialBulletY = bullet.getY();
    bullet.move();
    assertEquals(initialBulletY - 10, bullet.getY());
    
    // Test score board functionality
    ScoreBoard scoreBoard = game.getScoreBoard();
    assertEquals(0, scoreBoard.getScore());
    
    scoreBoard.updateScore(10);
    assertEquals(10, scoreBoard.getScore());
    
    scoreBoard.updateScore();
    assertEquals(11, scoreBoard.getScore());
    
    scoreBoard.reset();
    assertEquals(0, scoreBoard.getScore());
  }
}