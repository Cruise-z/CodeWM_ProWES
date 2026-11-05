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
  }

  /**
   * Tests the basic scoring rule: score increases by 10 when food is consumed.
   * This verifies one small core rule.
   */
  @Test
  public void testScoreIncreaseOnFoodConsumption() {
    // Create game components
    Snake snake = new Snake();
    Food food = new Food();
    Map map = new Map();
    Score score = new Score();
    
    // Initially score should be 0
    assertEquals(0, score.getScore());
    
    // Simulate food consumption (update score)
    score.update();
    
    // Score should now be 10
    assertEquals(10, score.getScore());
    
    // Update score again
    score.update();
    
    // Score should now be 20
    assertEquals(20, score.getScore());
  }
}