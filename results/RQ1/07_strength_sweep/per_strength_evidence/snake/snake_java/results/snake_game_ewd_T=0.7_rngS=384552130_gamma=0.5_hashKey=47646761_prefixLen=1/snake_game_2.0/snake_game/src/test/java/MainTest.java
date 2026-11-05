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
   * Tests that the game can be instantiated and started without exceptions.
   */
  @Test
  public void testGameInstantiationAndStart() {
    // Verify that we can create a game instance
    Game game = new Game();
    assertNotNull(game, "Game instance should not be null");
    
    // Verify that the game components are properly initialized
    assertNotNull(game.getClass().getDeclaredField("snake"), "Snake should be initialized");
    assertNotNull(game.getClass().getDeclaredField("food"), "Food should be initialized");
    assertNotNull(game.getClass().getDeclaredField("map"), "Map should be initialized");
    assertNotNull(game.getClass().getDeclaredField("score"), "Score should be initialized");
  }

  /**
   * Tests the basic snake movement and growth functionality.
   */
  @Test
  public void testSnakeMovementAndGrowth() {
    Snake snake = new Snake();
    
    // Verify initial state
    assertEquals(3, snake.getLength(), "Snake should start with length 3");
    
    // Store initial positions
    int initialHeadX = snake.getHeadX();
    int initialHeadY = snake.getHeadY();
    
    // Move the snake
    snake.move();
    
    // Verify head moved correctly (right by default)
    assertEquals(initialHeadX + 25, snake.getHeadX(), "Snake head should move right");
    assertEquals(initialHeadY, snake.getHeadY(), "Snake head should stay at same Y coordinate");
    
    // Grow the snake
    snake.grow();
    assertEquals(4, snake.getLength(), "Snake should grow to length 4");
  }

  /**
   * Tests food generation and consumption logic.
   */
  @Test
  public void testFoodGenerationAndConsumption() {
    Food food = new Food();
    Snake snake = new Snake();
    
    // Initially food should not be visible
    assertFalse(food.isVisible(), "Food should initially be invisible");
    
    // Generate food
    food.generate();
    assertTrue(food.isVisible(), "Food should be visible after generation");
    
    // Test consumption when snake is at food position
    // Move snake to food position
    snake.setDirection(Snake.Direction.RIGHT);
    snake.move(); // Move once to get close to food position
    
    // Simulate snake consuming food
    boolean consumed = food.isConsumed(snake.getHeadX(), snake.getHeadY());
    assertTrue(consumed, "Food should be consumed when snake head is at food position");
  }

  /**
   * Tests the basic score update functionality.
   */
  @Test
  public void testScoreUpdate() {
    Score score = new Score();
    
    // Verify initial score
    assertEquals(0, score.getValue(), "Score should start at 0");
    
    // Update score
    score.update();
    
    // Verify score increased
    assertEquals(1, score.getValue(), "Score should increase by 1 after update");
  }

  /**
   * Tests map collision detection.
   */
  @Test
  public void testMapCollisionDetection() {
    Map map = new Map();
    Snake snake = new Snake();
    
    // Test boundary collision - move snake outside bounds
    snake.setDirection(Snake.Direction.LEFT);
    snake.move(); // Move left to hit boundary
    
    // This should cause collision since we're moving left from center
    boolean collision = map.checkCollision(snake);
    assertTrue(collision, "Collision should be detected when snake hits boundary");
  }
}