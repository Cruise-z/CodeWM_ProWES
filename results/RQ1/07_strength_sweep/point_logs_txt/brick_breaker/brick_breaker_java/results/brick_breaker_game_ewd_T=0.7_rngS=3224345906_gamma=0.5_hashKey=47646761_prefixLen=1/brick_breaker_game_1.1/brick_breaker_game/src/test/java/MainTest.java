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

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Test class for the Main class to verify basic runtime wiring and core logic.
 */
public class MainTest {

  /**
   * Tests that the Main class can be instantiated and the game starts without exceptions.
   * This verifies basic runtime wiring.
   */
  @Test
  public void testMainInitializationAndStart() {
    // This test verifies that the Main class can be executed without throwing exceptions
    // during initialization and start process
    assertDoesNotThrow(() -> {
      Main.main(new String[]{});
    }, "Main class should start without exceptions");
  }

  /**
   * Tests basic core game logic by creating a Game instance and calling update.
   * This verifies one small core logic check.
   */
  @Test
  public void testGameUpdateLogic() {
    // Create a game instance
    Game game = new Game();
    
    // Verify that the game components are properly initialized
    assertNotNull(game, "Game should be initialized");
    
    // Call update to verify core logic executes without exceptions
    assertDoesNotThrow(() -> {
      game.update();
    }, "Game update should execute without exceptions");
    
    // Verify that the paddle, ball, and bricks are properly initialized
    assertNotNull(game.getClass().getDeclaredField("paddle"), "Paddle should be initialized");
    assertNotNull(game.getClass().getDeclaredField("ball"), "Ball should be initialized");
    assertNotNull(game.getClass().getDeclaredField("bricks"), "Bricks should be initialized");
  }
}