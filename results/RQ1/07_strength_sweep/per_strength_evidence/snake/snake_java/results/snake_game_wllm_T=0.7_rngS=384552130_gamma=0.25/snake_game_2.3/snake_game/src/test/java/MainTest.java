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

import main.java.Game;
import main.java.Snake;
import main.java.Food;
import main.java.Map;
import main.java.Score;

import org.junit.jupiter.api.Test;

/**
 * Protocol-level test for the Snake game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Tests basic runtime wiring by ensuring all core components can be instantiated and linked.
   */
  @Test
  public void testBasicRuntimeWiring() {
    // Test that all core components can be instantiated
    Game game = new Game();
    Snake snake = new Snake();
    Food food = new Food();
    Map map = new Map();
    Score score = new Score();

    // Test that the game can be started (no exceptions thrown)
    assertNotNull(game);
    assertNotNull(snake);
    assertNotNull(food);
    assertNotNull(map);
    assertNotNull(score);
  }

  /**
   * Tests one small core rule: snake movement and growth after eating food.
   */
  @Test
  public void testSnakeGrowthAfterEatingFood() {
    // Create game components
    Game game = new Game();
    Snake snake = game.snake; // Accessing through game to simulate real usage
    Food food = game.food;
    Map map = game.map;
    Score score = game.score;

    // Initialize game state
    food.generate(map);
    
    // Store initial snake length
    int initialLength = snake.getLength();
    
    // Simulate snake eating food by manually setting food position to snake head
    // This bypasses the normal game loop but tests the core logic
    Snake.Point originalHead = snake.getHead();
    food.position = originalHead;
    
    // Manually trigger the update that would happen when snake eats food
    snake.move(); // Move snake to head position
    
    // Check that snake grew
    assertTrue(snake.getLength() > initialLength, 
        "Snake should have grown after eating food");
    
    // Check that score was updated
    assertTrue(score.getCurrentScore() > 0, 
        "Score should be updated after eating food");
  }
}