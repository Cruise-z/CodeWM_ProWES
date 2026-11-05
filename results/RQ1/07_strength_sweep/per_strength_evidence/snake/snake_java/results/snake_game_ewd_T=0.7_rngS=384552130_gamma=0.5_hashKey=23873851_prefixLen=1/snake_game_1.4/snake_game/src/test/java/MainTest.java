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
 * Protocol test for the Snake game.
 * This test ensures basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Tests that the game can be instantiated and started without throwing exceptions.
   */
  @Test
  public void testGameInitializationAndStart() {
    assertDoesNotThrow(() -> {
      Game game = new Game();
      game.start();
    }, "Game should initialize and start without exceptions");
  }

  /**
   * Tests the basic scoring rule: eating food should increase score by 10.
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
    int initialScore = score.getPoints();

    // Simulate snake eating food
    if (snake.getHead().equals(food.getPosition())) {
      snake.grow();
      food.consume();
      food.generate(map);
      score.update();
    }

    // Verify score increased by 10
    assertEquals(initialScore + 10, score.getPoints(),
        "Score should increase by 10 when food is consumed");
  }
}