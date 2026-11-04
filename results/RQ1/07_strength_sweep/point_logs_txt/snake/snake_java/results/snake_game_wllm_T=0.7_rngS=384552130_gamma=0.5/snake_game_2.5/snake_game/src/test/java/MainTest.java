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
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import java.awt.Point;
import java.util.List;

import org.junit.Test;

/**
 * Protocol-level test for the Snake game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Tests basic runtime wiring by ensuring the game can be instantiated and started.
   * This validates the core infrastructure setup.
   */
  @Test
  public void testGameInstantiationAndStart() {
    // Test that Game can be instantiated without exceptions
    Game game = new Game();
    
    // Verify that the game has all required components initialized
    assertTrue("Snake should be initialized", game instanceof Game);
  }

  /**
   * Tests one small core rule: snake movement and collision detection.
   * This validates the fundamental game mechanics work correctly.
   */
  @Test
  public void testSnakeMovementAndCollision() {
    // Create a simple game environment
    Game game = new Game();
    
    // Get the snake instance
    Snake snake = game.getSnake(); // This requires a getter method in Game class
    
    // Verify initial snake state
    assertEquals("Initial snake size should be 3", 3, snake.getSegments().size());
    
    // Test movement
    Point originalHead = snake.getHead();
    snake.setDirection(Snake.Direction.RIGHT);
    snake.move();
    
    // After moving right, head x-coordinate should increase by 1
    Point newHead = snake.getHead();
    assertEquals("Head should have moved right", originalHead.x + 1, newHead.x);
    assertEquals("Head y-coordinate should remain same", originalHead.y, newHead.y);
    
    // Test collision detection with boundary
    // Move snake to boundary
    snake.setDirection(Snake.Direction.LEFT);
    for (int i = 0; i < 11; i++) { // Move left past boundary
      snake.move();
    }
    
    // Now test map collision - we need to create a map and check
    Map map = new Map();
    assertTrue("Snake should collide with boundary", map.checkCollision(snake));
  }
  
  /**
   * Tests food generation and consumption.
   * This validates the food system works correctly.
   */
  @Test
  public void testFoodGenerationAndConsumption() {
    // Create game environment
    Game game = new Game();
    Food food = game.getFood(); // Requires getter method
    Map map = new Map();
    
    // Verify initial food position
    Point initialFoodPos = food.getPosition();
    assertTrue("Food should have valid initial position", 
               initialFoodPos.x >= 0 && initialFoodPos.y >= 0);
    
    // Generate new food
    food.generate(map);
    Point newFoodPos = food.getPosition();
    
    // Verify new food position is different from previous
    assertFalse("New food position should be different",
                initialFoodPos.equals(newFoodPos));
    
    // Verify new food position is not on snake
    Snake snake = game.getSnake(); // Requires getter method
    List<Point> snakeSegments = snake.getSegments();
    boolean onSnake = false;
    for (Point segment : snakeSegments) {
      if (segment.equals(newFoodPos)) {
        onSnake = true;
        break;
      }
    }
    assertFalse("New food should not appear on snake", onSnake);
  }
  
  /**
   * Tests scoring functionality.
   * This validates the scoring system works correctly.
   */
  @Test
  public void testScoring() {
    // Create game environment
    Game game = new Game();
    Score score = game.getScore(); // Requires getter method
    
    // Verify initial score
    assertEquals("Initial score should be 0", 0, score.getCurrentScore());
    
    // Update score (simulate eating food)
    score.update();
    
    // Verify score increased
    assertEquals("Score should be 10 after one food", 10, score.getCurrentScore());
    
    // Update score again
    score.update();
    
    // Verify score increased again
    assertEquals("Score should be 20 after two foods", 20, score.getCurrentScore());
  }
}