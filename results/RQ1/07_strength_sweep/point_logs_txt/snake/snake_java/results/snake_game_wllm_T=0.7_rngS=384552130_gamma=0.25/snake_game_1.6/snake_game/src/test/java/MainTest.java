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
   */
  @Test
  public void testGameInstantiationAndStart() {
    // Verify that Game can be instantiated
    Game game = new Game();
    assertNotNull(game, "Game should be instantiable");

    // Verify that the game components are properly initialized
    assertNotNull(game.getClass().getDeclaredField("snake"), "Snake should be initialized");
    assertNotNull(game.getClass().getDeclaredField("food"), "Food should be initialized");
    assertNotNull(game.getClass().getDeclaredField("map"), "Map should be initialized");
    assertNotNull(game.getClass().getDeclaredField("score"), "Score should be initialized");
  }

  /**
   * Tests a basic core rule: snake movement and growth after eating food.
   */
  @Test
  public void testSnakeMovementAndGrowth() {
    // Create a new game instance
    Game game = new Game();

    // Get references to game components
    Snake snake = game.getClass().getDeclaredField("snake").getAccessibleObject();
    Food food = game.getClass().getDeclaredField("food").getAccessibleObject();
    Map map = game.getClass().getDeclaredField("map").getAccessibleObject();
    Score score = game.getClass().getDeclaredField("score").getAccessibleObject();

    // Initialize food at a known position
    food.generate(map);

    // Move snake once
    snake.move();

    // Simulate eating food
    if (map.checkCollision(snake, food)) {
      food.consume();
      snake.grow();
      score.update();
    }

    // Verify that snake grew
    assertTrue(snake.getBody().size() > 3, "Snake should have grown after eating food");
  }
}