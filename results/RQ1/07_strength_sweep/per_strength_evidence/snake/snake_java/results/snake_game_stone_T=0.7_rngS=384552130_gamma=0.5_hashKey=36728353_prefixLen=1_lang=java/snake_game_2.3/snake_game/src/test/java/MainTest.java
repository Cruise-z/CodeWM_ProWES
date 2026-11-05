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

package test.java;

import static org.junit.jupiter.api.Assertions.*;

import java.awt.Point;
import main.java.Game;
import main.java.Snake;
import main.java.Food;
import main.java.Map;
import main.java.Score;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Protocol test for the Snake game.
 * Tests basic runtime wiring and one small core rule.
 */
public class MainTest {

  private Game game;
  private Snake snake;
  private Food food;
  private Map map;
  private Score score;

  /**
   * Set up test fixtures before each test method.
   */
  @BeforeEach
  public void setUp() {
    game = new Game();
    snake = new Snake();
    food = new Food();
    map = new Map();
    score = new Score();
  }

  /**
   * Test basic runtime wiring by verifying that all components can be instantiated
   * and linked together without throwing exceptions.
   */
  @Test
  public void testRuntimeWiring() {
    // Verify that all objects can be created successfully
    assertNotNull(game);
    assertNotNull(snake);
    assertNotNull(food);
    assertNotNull(map);
    assertNotNull(score);

    // Verify that the Game object contains references to all required components
    // Note: These are private fields, so we're checking through indirect means
    // The key test is that no exceptions were thrown during construction
  }

  /**
   * Test one small core rule: snake movement direction change prevention.
   * Ensures that the snake cannot reverse direction by 180 degrees.
   */
  @Test
  public void testSnakeDirectionPrevention() {
    // Initial direction should be right
    assertEquals(Snake.Direction.RIGHT, snake.getDirection());

    // Try to set direction to left (opposite of current)
    snake.setDirection(Snake.Direction.LEFT);
    // Direction should remain right since left is 180-degree opposite
    assertEquals(Snake.Direction.RIGHT, snake.getDirection());

    // Try to set direction to up (valid change)
    snake.setDirection(Snake.Direction.UP);
    assertEquals(Snake.Direction.UP, snake.getDirection());

    // Try to set direction to down (opposite of up)
    snake.setDirection(Snake.Direction.DOWN);
    // Direction should remain up since down is 180-degree opposite
    assertEquals(Snake.Direction.UP, snake.getDirection());
  }

  /**
   * Test that the snake can move in all four directions correctly.
   */
  @Test
  public void testSnakeMovementDirections() {
    Point initialHead = snake.getHead();
    assertNotNull(initialHead);

    // Move up
    snake.setDirection(Snake.Direction.UP);
    snake.move();
    Point headAfterUp = snake.getHead();
    assertEquals(initialHead.x, headAfterUp.x);
    assertEquals(initialHead.y - 1, headAfterUp.y);

    // Move left
    snake.setDirection(Snake.Direction.LEFT);
    snake.move();
    Point headAfterLeft = snake.getHead();
    assertEquals(headAfterUp.x - 1, headAfterLeft.x);
    assertEquals(headAfterUp.y, headAfterLeft.y);

    // Move down
    snake.setDirection(Snake.Direction.DOWN);
    snake.move();
    Point headAfterDown = snake.getHead();
    assertEquals(headAfterLeft.x, headAfterDown.x);
    assertEquals(headAfterLeft.y + 1, headAfterDown.y);

    // Move right
    snake.setDirection(Snake.Direction.RIGHT);
    snake.move();
    Point headAfterRight = snake.getHead();
    assertEquals(headAfterDown.x + 1, headAfterRight.x);
    assertEquals(headAfterDown.y, headAfterRight.y);
  }

  /**
   * Test that food generation produces valid positions.
   */
  @Test
  public void testFoodGeneration() {
    // Generate food on a default map
    food.generate(map);
    Point foodPosition = food.getPosition();
    
    // Check that food position is within map bounds
    assertTrue(foodPosition.x >= 0 && foodPosition.x < map.getWidth());
    assertTrue(foodPosition.y >= 0 && foodPosition.y < map.getHeight());
  }

  /**
   * Test that the score updates correctly when food is consumed.
   */
  @Test
  public void testScoreUpdate() {
    // Initial score should be 0
    assertEquals(0, score.getCurrentScore());

    // Update score (simulate eating food)
    score.update();
    assertEquals(10, score.getCurrentScore());

    // Update score again
    score.update();
    assertEquals(20, score.getCurrentScore());

    // Reset score
    score.reset();
    assertEquals(0, score.getCurrentScore());
  }
}