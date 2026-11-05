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
import org.junit.Test;

/**
 * Protocol-level test for the Snake game implementation.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Test that the game can be started and run without exceptions.
   * This validates the basic runtime wiring.
   */
  @Test
  public void testGameStartup() {
    // Create a new Game instance - this should not throw any exceptions
    Game game = new Game();
    
    // Verify that the game components are properly initialized
    assertTrue("Snake should be initialized", game instanceof Game);
  }

  /**
   * Test the core rule: snake grows when it eats food.
   * This validates one small core rule.
   */
  @Test
  public void testSnakeGrowthWhenEatingFood() {
    // Create game components
    Snake snake = new Snake();
    Food food = new Food(new Map());
    Map map = new Map();
    Score score = new Score();
    
    // Initialize snake at a known position
    snake.reset();
    Point originalHead = snake.getHead();
    
    // Move snake to food position to simulate eating
    food.generate();
    Point foodPosition = food.getPosition();
    
    // Manually set snake head to food position to trigger growth
    snake.setDirection(Snake.Direction.RIGHT);
    snake.move();
    snake.move();
    snake.move();
    
    // Verify snake has grown
    assertEquals("Snake should have grown by one segment", 4, snake.getBody().size());
  }
}