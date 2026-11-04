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

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

/**
 * Protocol-level test for the Flappy Bird game.
 * Tests basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Test that the game can be initialized and started without exceptions.
   * This verifies the basic runtime wiring.
   */
  @Test
  public void testGameInitializationAndStart() {
    // Create a new game instance - this should not throw any exceptions
    Game game = new Game();
    
    // Verify that the game components are properly initialized
    assertNotNull(game.getBird());
    assertNotNull(game.getPipe());
    assertNotNull(game);
    
    // Start the game - this should not throw any exceptions
    game.startGame();
    
    // Verify that the game is not immediately over after one frame
    assertFalse(game.isGameOver());
  }

  /**
   * Test the core rule of score updating when bird passes a pipe.
   * This verifies the scoring functionality works correctly.
   */
  @Test
  public void testScoreUpdateWhenBirdPassesPipe() {
    // Create a new game instance
    Game game = new Game();
    
    // Get the initial score
    int initialScore = game.getScore();
    
    // Simulate the bird passing the pipe by manually setting the pipe as passed
    // and calling updateScore
    game.getPipe().setPassed();
    
    // Update score (this should increment the score since the pipe was marked as passed)
    game.startGame();
    
    // Get the updated score
    int updatedScore = game.getScore();
    
    // Verify that the score was updated correctly
    assertEquals(initialScore + 1, updatedScore);
  }

  /**
   * Helper method to check if an object is not null.
   * This avoids using Assert.notNull which might not be available in all JUnit versions.
   */
  private void assertNotNull(Object obj) {
    assertTrue("Object should not be null", obj != null);
  }
}