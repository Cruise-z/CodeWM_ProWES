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
    
    // Test that we can call start without exceptions
    assertDoesNotThrow(() -> game.start(), "Game start should not throw exception");
  }

  /**
   * Tests the basic scoring rule: score should increase when food is consumed.
   * This verifies one small core rule.
   */
  @Test
  public void testScoreIncreaseOnFoodConsumption() {
    // Create game components
    Score score = new Score();
    Snake snake = new Snake();
    Food food = new Food();
    
    // Verify initial score is zero
    assertEquals(0, score.getValue(), "Initial score should be zero");
    
    // Simulate food consumption
    // Note: We're not calling food.generate() here because we want to test
    // the core rule without UI dependencies. We directly test the interaction.
    food.consume(); // Make food invisible first
    
    // Manually simulate the scenario where food is consumed
    // In a real game, this would happen in the Game.update() method
    // For testing purposes, we'll directly call the relevant methods
    score.update();
    
    // Verify score increased
    assertEquals(1, score.getValue(), "Score should increase by 1 after food consumption");
  }
}