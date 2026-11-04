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
   * Test that the Main class can be instantiated and the game starts without throwing exceptions.
   */
  @Test
  public void testMainInitializationAndStart() {
    // This test verifies that the Main class can be instantiated and the game starts
    // without throwing any exceptions, ensuring basic runtime wiring works correctly.
    assertDoesNotThrow(() -> {
      Main.main(new String[]{});
    });
  }

  /**
   * Test the basic core logic of the Game class by verifying the initialization
   * of game objects and their properties.
   */
  @Test
  public void testGameCoreLogic() {
    // Create a game instance to test core logic
    Game game = new Game();

    // Verify that the game initializes with correct number of bricks
    assertNotNull(game);
    assertEquals(50, game.getBricks().length);

    // Verify paddle initialization
    assertNotNull(game.getPaddle());
    assertEquals(100, game.getPaddle().getWidth());
    assertEquals(20, game.getPaddle().getHeight());

    // Verify ball initialization
    assertNotNull(game.getBall());
    assertEquals(10, game.getBall().getSize());
  }
}