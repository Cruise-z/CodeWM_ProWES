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

package com.example.brickbreaker;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Test class for the main entry point of the Brick Breaker game.
 * This test verifies basic runtime wiring and one small core logic check.
 */
public class MainTest {

  /**
   * Tests that the main method can be invoked without throwing exceptions.
   * This ensures basic runtime wiring works correctly.
   */
  @Test
  public void testMainMethodInvokesWithoutException() {
    // This test simply ensures that the main method runs without throwing exceptions
    // which validates basic runtime wiring
    assertDoesNotThrow(() -> {
      Main.main(new String[]{});
    });
  }

  /**
   * Tests a small core logic check in the Game class.
   * Specifically, tests that the initial ball position is set correctly.
   */
  @Test
  public void testBallInitialPosition() {
    // Create a new game instance to access its components
    Game game = new Game();
    
    // Access the ball from the game
    Ball ball = game.getBallForTesting(); // Using a getter that should be added to Game.java
    
    // Verify initial ball position
    assertEquals(400.0, ball.getX(), 0.1, "Ball X position should be initialized to 400");
    assertEquals(300.0, ball.getY(), 0.1, "Ball Y position should be initialized to 300");
  }
}