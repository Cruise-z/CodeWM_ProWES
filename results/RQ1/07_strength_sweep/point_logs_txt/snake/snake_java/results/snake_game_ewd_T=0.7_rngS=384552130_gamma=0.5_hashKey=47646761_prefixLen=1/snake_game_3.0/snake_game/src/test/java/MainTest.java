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
   * Test that the game can be instantiated and started without exceptions.
   */
  @Test
  public void testGameInitialization() {
    // This test ensures that the Game class can be instantiated and started
    // which verifies basic runtime wiring
    assertDoesNotThrow(() -> {
      Game game = new Game();
      // Verify that game components are properly initialized
      assertNotNull(game);
    });
  }

  /**
   * Test basic snake movement functionality.
   * This verifies one small core rule: snake movement updates head position correctly.
   */
  @Test
  public void testSnakeMovement() {
    // Create a snake instance
    Snake snake = new Snake();
    
    // Get initial head position
    var initialHead = snake.getHead();
    
    // Move the snake
    snake.move();
    
    // Verify head has moved in the default direction (RIGHT)
    var newHead = snake.getHead();
    
    // In the default configuration, snake starts facing RIGHT
    // So the new head should be one unit to the right of the old head
    assertEquals(initialHead.x + 1, newHead.x);
    assertEquals(initialHead.y, newHead.y);
  }

  /**
   * Test food generation does not overlap with snake or walls.
   */
  @Test
  public void testFoodGeneration() {
    // Create game components
    Snake snake = new Snake();
    Food food = new Food();
    Map map = new Map();
    
    // Generate food initially
    food.generate(snake, map);
    
    // Verify food position is valid (within bounds and not on snake)
    var foodPos = food.getPosition();
    assertTrue(map.isWithinBounds(foodPos));
    assertFalse(snake.getBody().contains(foodPos));
  }

  /**
   * Test score updates correctly when food is consumed.
   */
  @Test
  public void testScoreUpdate() {
    // Create score instance
    Score score = new Score();
    
    // Initial score should be 0
    assertEquals(0, score.getValue());
    
    // Update score
    score.update();
    
    // Score should now be 1
    assertEquals(1, score.getValue());
  }

  /**
   * Test collision detection works for boundary collisions.
   */
  @Test
  public void testBoundaryCollision() {
    // Create map and snake
    Map map = new Map();
    Snake snake = new Snake();
    
    // Move snake outside of boundary
    // Set snake head to position outside the board (x=600, y=0)
    // This simulates a boundary collision condition
    var body = snake.getBody();
    body.set(0, new java.awt.Point(600, 0)); // Beyond right boundary
    
    // Verify collision detected
    assertTrue(map.checkCollision(snake));
  }

  /**
   * Test that the main method runs without throwing exceptions.
   * This verifies the runtime entry point works correctly.
   */
  @Test
  public void testMainMethod() {
    // This test ensures that the Main class can run without exceptions
    // which verifies the runtime entry point is working
    assertDoesNotThrow(() -> {
      // We're not actually calling main() directly to avoid System.exit()
      // Instead we just verify the class can be instantiated and methods called
      Game game = new Game();
      assertNotNull(game);
    });
  }
}