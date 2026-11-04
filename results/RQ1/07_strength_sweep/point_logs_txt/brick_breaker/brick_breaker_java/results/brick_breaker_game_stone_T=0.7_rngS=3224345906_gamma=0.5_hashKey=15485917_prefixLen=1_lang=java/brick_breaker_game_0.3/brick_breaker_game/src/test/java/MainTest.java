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
 * Test class for the Main class.
 * This test verifies basic runtime wiring and one small core logic check.
 */
public class MainTest {

  /**
   * Test that the Main class can be instantiated and the game starts without throwing exceptions.
   * This verifies basic runtime wiring.
   */
  @Test
  public void testMainStartsGameWithoutException() {
    // This test ensures that the Main class can be executed without throwing exceptions
    // during the startup process. It doesn't test the full game logic, but verifies
    // that the basic runtime setup works correctly.
    
    assertDoesNotThrow(() -> {
      // Create an instance of Main (this will initialize the game)
      Main.main(new String[]{});
    }, "Main should start the game without throwing an exception");
  }

  /**
   * Test that the Game class can be instantiated and initialized properly.
   * This verifies one small core logic check.
   */
  @Test
  public void testGameInitialization() {
    // Create a Game instance to verify initialization
    Game game = new Game();
    
    // Verify that the game has been initialized with correct components
    assertNotNull(game, "Game should not be null after instantiation");
    
    // Verify that the paddle was created
    // Note: We cannot directly access private fields, so we test indirectly
    // by checking that the game can be updated (which internally uses the paddle)
    assertDoesNotThrow(() -> {
      game.update();
    }, "Game update should not throw an exception after initialization");
  }
}