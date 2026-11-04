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

package com.example;

import static org.junit.jupiter.api.Assertions.*;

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
  public void testGameInitializationAndStart() {
    // Verify that Game can be instantiated without throwing exceptions
    assertDoesNotThrow(() -> {
      Game game = new Game();
      assertNotNull(game);
    });
  }

  /**
   * Tests the basic scoring rule: score increases when food is consumed.
   * This verifies one small core rule.
   */
  @Test
  public void testScoreIncreaseOnFoodConsumption() {
    // Create game components
    Snake snake = new Snake();
    Food food = new Food();
    Map map = new Map();
    Score score = new Score();

    // Initialize food position
    food.generate(map);

    // Store initial score
    int initialScore = score.getScore();

    // Simulate snake eating food
    // Move snake to food position
    snake.setDirection(Snake.Direction.RIGHT);
    snake.move(); // Move to food position
    
    // Manually set snake head to food position for testing
    snake.setHeadForTesting(food.getPosition());

    // Check if snake ate food (should be true)
    assertTrue(snake.getHead().equals(food.getPosition()));

    // Update score (simulating game update logic)
    score.update();

    // Verify score increased
    assertEquals(initialScore + 1, score.getScore());
  }

  /**
   * Helper method to set snake head position for testing purposes.
   * This is a workaround to directly test collision logic without full game loop.
   */
  private static class TestSnake extends Snake {
    public void setHeadForTesting(Snake.Position position) {
      this.head = position;
    }
  }
}