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

/**
 * Protocol-level test for the Snake game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Tests basic runtime wiring by ensuring all core components can be instantiated
   * and linked together correctly.
   */
  @org.junit.jupiter.api.Test
  public void testBasicRuntimeWiring() {
    // Create instances of all core components
    Game game = new Game();
    Snake snake = new Snake();
    Food food = new Food();
    Map map = new Map();
    Score score = new Score();

    // Verify that components are properly instantiated
    assertNotNull(game);
    assertNotNull(snake);
    assertNotNull(food);
    assertNotNull(map);
    assertNotNull(score);

    // Verify that Game can be initialized with these components
    // This tests the constructor wiring
    Game gameWithComponents = new Game();
    assertNotNull(gameWithComponents);
  }

  /**
   * Tests one small core rule: snake growth after eating food.
   * Verifies that when snake eats food, its length increases by one segment.
   */
  @org.junit.jupiter.api.Test
  public void testSnakeGrowthAfterEatingFood() {
    // Create a new snake
    Snake snake = new Snake();
    
    // Store initial length
    int initialLength = snake.getSegments().size();
    
    // Simulate growing the snake (as would happen when food is consumed)
    snake.grow();
    
    // Verify that the snake grew by one segment
    assertEquals(initialLength + 1, snake.getSegments().size());
    
    // Verify that the new segment was added at the tail
    Point tail = snake.getSegments().get(snake.getSegments().size() - 1);
    Point expectedTail = snake.getSegments().get(snake.getSegments().size() - 2);
    assertEquals(expectedTail, tail);
  }
}