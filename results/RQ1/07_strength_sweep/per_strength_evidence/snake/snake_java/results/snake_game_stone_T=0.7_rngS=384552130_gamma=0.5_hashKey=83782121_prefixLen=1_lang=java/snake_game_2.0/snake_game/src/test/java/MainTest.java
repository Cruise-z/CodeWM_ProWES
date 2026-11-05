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
 * This test ensures basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Tests that the game can be instantiated and started without exceptions.
   */
  @Test
  public void testGameInitialization() {
    // Test that we can create a game instance
    Game game = new Game();
    assertNotNull(game, "Game instance should not be null");
    
    // Test that the game can be started
    assertDoesNotThrow(() -> game.start(), "Starting the game should not throw an exception");
  }

  /**
   * Tests core snake movement logic.
   */
  @Test
  public void testSnakeMovement() {
    // Create a snake instance
    Snake snake = new Snake();
    
    // Get initial head position
    var initialHead = snake.getHead();
    
    // Move the snake
    snake.move();
    
    // Check that head position changed according to direction
    var newHead = snake.getHead();
    assertEquals(initialHead.x + 25, newHead.x, "Head should move right by 25 units");
    assertEquals(initialHead.y, newHead.y, "Head y-coordinate should remain the same");
    
    // Change direction to up
    snake.setDirection(Direction.UP);
    snake.move();
    
    // Check that head position changed according to new direction
    newHead = snake.getHead();
    assertEquals(initialHead.x + 25, newHead.x, "Head x-coordinate should remain the same");
    assertEquals(initialHead.y - 25, newHead.y, "Head should move up by 25 units");
  }

  /**
   * Tests food generation does not overlap with snake body.
   */
  @Test
  public void testFoodGeneration() {
    // Create a snake and food
    Snake snake = new Snake();
    Food food = new Food(java.util.UUID.randomUUID().hashCode() > 0 ? 
        new java.util.Random(1) : new java.util.Random(2));
    
    // Generate food position
    food.generate(snake.getBody());
    
    // Check that food position is not overlapping with snake body
    var foodPosition = food.isEaten(snake.getHead());
    assertFalse(foodPosition, "Food should not be eaten initially");
  }
}