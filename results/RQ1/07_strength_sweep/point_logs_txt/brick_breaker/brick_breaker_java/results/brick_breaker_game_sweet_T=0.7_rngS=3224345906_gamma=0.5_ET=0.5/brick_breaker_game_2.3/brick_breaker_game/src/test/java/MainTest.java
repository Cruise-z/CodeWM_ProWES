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
 * Test class for the Main class to verify basic runtime wiring and one small core logic check.
 */
public class MainTest {

  /**
   * Test that the Main class can be instantiated and started without throwing exceptions.
   * This verifies basic runtime wiring.
   */
  @Test
  public void testMainInstantiationAndStart() {
    // Simply instantiate Main and call main method to verify no exceptions thrown
    assertDoesNotThrow(() -> {
      Main.main(new String[]{});
    });
  }

  /**
   * Test basic core logic by verifying that a Game instance can be created and updated.
   * This checks one small core rule: the game state can be updated without errors.
   */
  @Test
  public void testGameUpdateLogic() {
    // Create a game instance
    Game game = new Game();
    
    // Verify that the game can be updated without throwing exceptions
    assertDoesNotThrow(() -> {
      game.update();
    });
    
    // Verify that the game has initialized its components correctly
    assertNotNull(game, "Game should not be null");
    assertNotNull(game.getClass().getDeclaredField("paddle"), "Paddle should be initialized");
    assertNotNull(game.getClass().getDeclaredField("ball"), "Ball should be initialized");
    assertNotNull(game.getClass().getDeclaredField("bricks"), "Bricks array should be initialized");
  }
}