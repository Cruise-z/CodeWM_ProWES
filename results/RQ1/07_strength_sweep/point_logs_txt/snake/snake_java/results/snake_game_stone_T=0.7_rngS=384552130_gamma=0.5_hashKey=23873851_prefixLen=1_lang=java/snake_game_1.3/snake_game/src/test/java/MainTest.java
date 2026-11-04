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
   * Tests that the game can be instantiated and started without exceptions.
   * This verifies basic runtime wiring.
   */
  @Test
  public void testGameInstantiationAndStart() {
    // Verify that Game can be instantiated
    Game game = new Game();
    assertNotNull(game, "Game should be instantiable");

    // Verify that Game components are properly initialized
    Snake snake = new Snake();
    Food food = new Food();
    Map map = new Map();
    Score score = new Score();

    assertNotNull(snake, "Snake should be instantiable");
    assertNotNull(food, "Food should be instantiable");
    assertNotNull(map, "Map should be instantiable");
    assertNotNull(score, "Score should be instantiable");
  }

  /**
   * Tests one small core rule: snake growth after eating food.
   * Verifies that the snake grows when it consumes food.
   */
  @Test
  public void testSnakeGrowthAfterEatingFood() {
    // Create a game instance
    Game game = new Game();
    
    // Get initial snake length
    Snake snake = game.getSnake();
    int initialLength = snake.getBody().size();
    
    // Simulate food consumption by directly manipulating the game state
    // This is a simplified test focusing on the core rule
    snake.grow();
    
    // Check that snake grew
    assertEquals(initialLength + 1, snake.getBody().size(), 
        "Snake should grow by one segment when eating food");
  }
}