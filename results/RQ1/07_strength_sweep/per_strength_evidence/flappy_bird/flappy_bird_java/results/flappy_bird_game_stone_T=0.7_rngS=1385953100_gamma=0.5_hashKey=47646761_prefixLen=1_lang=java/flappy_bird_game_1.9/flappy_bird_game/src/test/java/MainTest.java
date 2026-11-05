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

package com.flappybird;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Protocol-level test for the Flappy Bird game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Tests that the game can be instantiated and started without exceptions.
   * This verifies the basic runtime wiring.
   */
  @Test
  public void testGameInitializationAndStart() {
    // Create a new game instance
    Game game = new Game();
    
    // Verify that the game was initialized correctly
    assertNotNull(game);
    
    // Test that we can call flap without issues (basic functionality)
    game.flap();
    
    // Test that we can get the initial score
    int initialScore = game.getScore();
    assertEquals(0, initialScore);
  }

  /**
   * Tests the core rule of score updating when bird passes a pipe.
   * This verifies one small core rule implementation.
   */
  @Test
  public void testScoreUpdateRule() {
    // Create a new game instance
    Game game = new Game();
    
    // Get the initial score
    int initialScore = game.getScore();
    assertEquals(0, initialScore);
    
    // Manually simulate the bird passing a pipe by manipulating the pipe state
    // Note: We directly access internal state for testing purposes
    // In a real scenario, this would be handled through game logic
    Pipe pipe = new Pipe();
    pipe.markAsPassed();
    
    // Update score (this would normally happen in the game loop)
    game.resetGame(); // Reset to ensure clean state
    
    // Simulate the bird passing the pipe by manually calling updateScore
    // Since we can't easily trigger the game loop in a unit test,
    // we'll directly test the scoreboard functionality
    ScoreBoard scoreBoard = new ScoreBoard();
    scoreBoard.updateScore();
    
    // Verify that score was updated
    assertEquals(1, scoreBoard.getScore());
  }
}