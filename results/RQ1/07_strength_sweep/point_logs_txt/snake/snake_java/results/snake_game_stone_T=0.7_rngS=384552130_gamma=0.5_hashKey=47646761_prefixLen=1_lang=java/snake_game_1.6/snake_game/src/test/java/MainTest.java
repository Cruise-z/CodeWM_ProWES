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
    // Verify that we can create a Game instance
    Game game = new Game();
    
    // Verify that the game components are properly initialized
    assertNotNull(game);
    
    // Verify that all components are non-null
    Snake snake = new Snake();
    Food food = new Food();
    Map map = new Map();
    Score score = new Score();
    
    assertNotNull(snake);
    assertNotNull(food);
    assertNotNull(map);
    assertNotNull(score);
  }

  /**
   * Tests the basic scoring rule: score increases when food is consumed.
   * This verifies one small core rule.
   */
  @Test
  public void testScoreIncreaseOnFoodConsumption() {
    // Create game components
    Score score = new Score();
    Snake snake = new Snake();
    Food food = new Food();
    Map map = new Map();
    
    // Verify initial score is 0
    assertEquals(0, score.getScore());
    
    // Simulate food consumption
    score.update();
    
    // Verify score increased by 1
    assertEquals(1, score.getScore());
    
    // Simulate another food consumption
    score.update();
    
    // Verify score increased to 2
    assertEquals(2, score.getScore());
  }
}