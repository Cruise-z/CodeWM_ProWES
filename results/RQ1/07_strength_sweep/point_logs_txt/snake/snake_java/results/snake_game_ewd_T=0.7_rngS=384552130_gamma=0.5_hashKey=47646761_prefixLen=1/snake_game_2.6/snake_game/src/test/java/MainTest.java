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
  public void testGameInitializationAndStart() {
    // This test ensures that the Game class can be instantiated and started
    // which verifies basic runtime wiring
    assertDoesNotThrow(() -> {
      Game game = new Game();
      // We don't call game.start() here because it would start the GUI thread
      // which is not suitable for a unit test. Instead, we just verify
      // that the object can be created successfully.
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
    
    // Verify initial state
    assertEquals(Snake.Direction.RIGHT, snake.getDirection());
    assertNotNull(snake.getHead());
    assertFalse(snake.getBody().isEmpty());
    
    // Store initial head position
    var initialHead = snake.getHead();
    
    // Move the snake
    snake.move();
    
    // Verify head has moved in the correct direction (right)
    var newHead = snake.getHead();
    assertEquals(initialHead.x + 25, newHead.x);  // Moving right by 25 units
    assertEquals(initialHead.y, newHead.y);       // Y coordinate unchanged
    
    // Move snake up
    snake.setDirection(Snake.Direction.UP);
    snake.move();
    
    // Verify head has moved up
    newHead = snake.getHead();
    assertEquals(initialHead.x + 25, newHead.x);  // X coordinate unchanged
    assertEquals(initialHead.y - 25, newHead.y);  // Moving up by 25 units
  }

  /**
   * Test food generation does not overlap with snake.
   */
  @Test
  public void testFoodGenerationAvoidsSnake() {
    // Create game components
    Snake snake = new Snake();
    Food food = new Food();
    Map map = new Map();
    
    // Generate initial food position
    food.generate(snake, map);
    var foodPos = food.getPosition();
    
    // Verify food is within map bounds
    assertTrue(map.checkCollision(foodPos, map.getWidth(), map.getHeight()));
    
    // Verify food is not on snake body
    boolean onSnake = false;
    for (var segment : snake.getBody()) {
      if (segment.equals(foodPos)) {
        onSnake = true;
        break;
      }
    }
    assertFalse(onSnake);
  }

  /**
   * Test score updates correctly when food is consumed.
   */
  @Test
  public void testScoreUpdate() {
    Score score = new Score();
    
    // Initial score should be 0
    assertEquals(0, score.getValue());
    
    // Update score
    score.update();
    assertEquals(1, score.getValue());
    
    // Update again
    score.update();
    assertEquals(2, score.getValue());
    
    // Reset score
    score.reset();
    assertEquals(0, score.getValue());
  }
}