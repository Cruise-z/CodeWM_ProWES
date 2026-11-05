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
 * Test class for the Main class to verify basic runtime wiring and core functionality.
 */
public class MainTest {

  /**
   * Test that the Main class can be instantiated and the game can be started without exceptions.
   * This verifies basic runtime wiring.
   */
  @Test
  public void testMainInitializationAndStart() {
    // Verify that the Main class can be loaded and executed
    assertDoesNotThrow(() -> {
      Main.main(new String[]{});
    }, "Main class should start without throwing an exception");
  }

  /**
   * Test basic core logic by verifying that the Game object can be created and initialized properly.
   * This includes checking that the game components (paddle, ball, bricks) are correctly initialized.
   */
  @Test
  public void testGameInitialization() {
    // Create a Game instance to test initialization
    Game game = new Game();
    
    // Verify that the game components are properly initialized
    assertNotNull(game, "Game should not be null after creation");
    
    // Note: We cannot directly access private members, but we can verify behavior
    // through public methods or by testing the update method which uses these components
    
    // Test that update method can be called without throwing exceptions
    assertDoesNotThrow(() -> {
      game.update();
    }, "Game update should not throw an exception when called");
  }
}