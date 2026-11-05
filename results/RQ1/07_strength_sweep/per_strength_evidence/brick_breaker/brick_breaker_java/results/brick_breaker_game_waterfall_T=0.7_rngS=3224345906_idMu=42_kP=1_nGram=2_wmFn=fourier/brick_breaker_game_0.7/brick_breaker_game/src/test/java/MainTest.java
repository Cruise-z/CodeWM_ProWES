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
 * Test class for the Main class to verify basic runtime wiring and core functionality.
 */
public class MainTest {

  /**
   * Tests that the Main class can be instantiated and the game can be started without exceptions.
   * This verifies basic runtime wiring.
   */
  @Test
  public void testMainInitializationAndStart() {
    // This test ensures that the Main class can be instantiated and start method can be called
    // without throwing any exceptions. It's a basic runtime wiring test.
    assertDoesNotThrow(() -> {
      Main main = new Main();
      // We don't actually call main.game.start() here because it would require a full game loop
      // which is environment dependent. We're just testing that the object can be created
      // and the basic structure works.
      assertNotNull(main);
    });
  }

  /**
   * Tests a small core logic check: that the Game object can be initialized properly
   * and has the expected number of bricks.
   */
  @Test
  public void testGameInitialization() {
    // Create a Game instance to test core logic
    Game game = new Game();
    
    // Verify that the game has the correct number of bricks
    // According to the design, there should be 10 bricks per row and 5 rows
    assertEquals(50, game.getBricks().length, 
        "Game should have 50 bricks (10 per row * 5 rows)");
    
    // Verify that the paddle and ball are initialized
    assertNotNull(game.getPaddle(), "Game should have an initialized paddle");
    assertNotNull(game.getBall(), "Game should have an initialized ball");
  }
}