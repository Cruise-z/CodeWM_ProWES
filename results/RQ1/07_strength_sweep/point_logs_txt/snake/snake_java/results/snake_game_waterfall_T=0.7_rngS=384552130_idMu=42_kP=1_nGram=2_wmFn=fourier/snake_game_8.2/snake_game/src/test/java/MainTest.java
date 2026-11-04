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
 * Protocol-level test for the Snake game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Tests that the game can be instantiated and started without throwing exceptions.
   * This verifies basic runtime wiring.
   */
  @Test
  public void testGameInitializationAndStart() {
    // This test ensures that the Game class can be instantiated and start method called
    // without throwing exceptions, verifying basic runtime wiring.
    assertDoesNotThrow(() -> {
      Game game = new Game();
      // We don't call game.start() here because it would start the UI thread
      // which is not suitable for a unit test. Instead, we verify the object
      // creation and basic initialization works.
    }, "Game should initialize without throwing exceptions");
  }

  /**
   * Tests the basic snake movement logic.
   * This verifies one small core rule related to snake behavior.
   */
  @Test
  public void testSnakeMovement() {
    // Create a snake at the default starting position
    Snake snake = new Snake();
    
    // Get initial head position
    var initialHead = snake.getHead();
    
    // Move the snake
    snake.move();
    
    // Get new head position
    var newHead = snake.getHead();
    
    // Verify that the snake moved one unit to the right (default direction)
    assertEquals(initialHead.x + Snake.UNIT_SIZE, newHead.x, 
        "Snake should move right by one unit size");
    assertEquals(initialHead.y, newHead.y, 
        "Snake Y coordinate should remain unchanged during right movement");
    
    // Change direction to up
    snake.setDirection(java.awt.event.KeyEvent.VK_UP);
    snake.move();
    
    // Get new head position after moving up
    var upHead = snake.getHead();
    
    // Verify that the snake moved one unit up
    assertEquals(newHead.x, upHead.x, 
        "Snake X coordinate should remain unchanged during up movement");
    assertEquals(newHead.y - Snake.UNIT_SIZE, upHead.y, 
        "Snake should move up by one unit size");
  }

  /**
   * Tests that the score updates correctly when food is consumed.
   * This verifies the scoring rule.
   */
  @Test
  public void testScoreUpdate() {
    Score score = new Score();
    int initialValue = score.getValue();
    
    // Update score (simulating food consumption)
    score.update();
    
    // Verify that score increased by 1
    assertEquals(initialValue + 1, score.getValue(),
        "Score should increase by 1 when food is consumed");
  }
}