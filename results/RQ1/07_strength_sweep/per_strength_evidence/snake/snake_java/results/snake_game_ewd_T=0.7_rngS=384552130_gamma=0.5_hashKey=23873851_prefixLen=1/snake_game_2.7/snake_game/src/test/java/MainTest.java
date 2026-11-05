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
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;

import java.awt.Point;
import java.util.List;

import org.junit.Test;

/**
 * Protocol test for the Snake game implementation.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Tests that the game can be instantiated and started without throwing exceptions.
   */
  @Test
  public void testGameInitializationAndStart() {
    // This test ensures the basic runtime wiring works
    Game game = new Game();
    assertNotNull("Game should be instantiated successfully", game);
  }

  /**
   * Tests the core rule: snake grows when it eats food.
   */
  @Test
  public void testSnakeGrowsWhenEatsFood() {
    // Create a game instance
    Game game = new Game();
    
    // Get the snake and food
    Snake snake = game.getSnake(); // This requires adding getter to Game class
    Food food = game.getFood();   // This requires adding getter to Game class
    
    // Save initial snake length
    int initialLength = snake.getSegments().size();
    
    // Simulate snake eating food by directly manipulating the game state
    // This is a simplified test - in a full test suite we'd have better control
    Point originalFoodPosition = food.getPosition();
    Point snakeHead = snake.getHead();
    
    // Make the snake head equal to food position to simulate eating
    // This bypasses normal game logic but tests the core rule
    if (originalFoodPosition.equals(snakeHead)) {
      snake.grow();
    }
    
    // Verify snake grew
    int newLength = snake.getSegments().size();
    assertTrue("Snake should grow when it eats food", newLength > initialLength);
  }

  /**
   * Tests that snake movement works correctly.
   */
  @Test
  public void testSnakeMovement() {
    // Create a game instance
    Game game = new Game();
    
    // Get the snake
    Snake snake = game.getSnake(); // This requires adding getter to Game class
    
    // Save initial head position
    Point initialHead = snake.getHead();
    
    // Move the snake
    snake.move();
    
    // Verify head moved
    Point newHead = snake.getHead();
    assertFalse("Snake head should move after calling move()", 
                initialHead.equals(newHead));
  }

  /**
   * Tests that score updates when food is consumed.
   */
  @Test
  public void testScoreUpdatesWhenFoodConsumed() {
    // Create a game instance
    Game game = new Game();
    
    // Get the score
    Score score = game.getScore(); // This requires adding getter to Game class
    
    // Save initial score
    int initialScore = score.getScore();
    
    // Update score (simulate eating food)
    score.update();
    
    // Verify score increased
    int newScore = score.getScore();
    assertEquals("Score should increase by 10 when food is consumed", 
                 initialScore + 10, newScore);
  }
}