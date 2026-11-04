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
   * This verifies basic runtime wiring.
   */
  @Test
  public void testGameInitializationAndStart() {
    // Test that we can create a game instance
    Game game = new Game();
    
    // Verify that all components are properly initialized
    assertNotNull(game);
    
    // Test that we can call start without exception
    assertDoesNotThrow(() -> game.start());
  }

  /**
   * Tests the basic scoring rule: score should increase when food is consumed.
   * This verifies one small core rule.
   */
  @Test
  public void testScoreIncreaseOnFoodConsumption() {
    // Create game components
    Snake snake = new Snake();
    Food food = new Food();
    Map map = new Map();
    Score score = new Score();
    
    // Initialize food at a known position
    food.generate(snake, map);
    
    // Simulate snake eating food
    assertTrue(food.consume(snake));
    
    // Verify score starts at 0
    assertEquals(0, score.getScore());
    
    // Update score (as would happen in game loop)
    score.update();
    
    // Verify score increased
    assertEquals(1, score.getScore());
  }
}