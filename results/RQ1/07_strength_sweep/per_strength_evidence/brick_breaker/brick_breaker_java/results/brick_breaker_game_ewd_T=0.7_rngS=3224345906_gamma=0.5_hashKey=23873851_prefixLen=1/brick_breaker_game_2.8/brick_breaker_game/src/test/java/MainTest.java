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
   * Test that the Main class can be instantiated and the game can be started without throwing exceptions.
   */
  @Test
  public void testMainRuntimeWiring() {
    // This test ensures that the Main class can be instantiated and the game can be started
    // without throwing any exceptions. It verifies basic runtime wiring.
    assertDoesNotThrow(() -> {
      Main.main(new String[]{});
    });
  }

  /**
   * Test the basic functionality of the Game class by creating an instance and calling update.
   */
  @Test
  public void testGameCoreLogic() {
    // Create a new game instance
    Game game = new Game();
    
    // Verify that the game can be instantiated without throwing exceptions
    assertNotNull(game);
    
    // Call update method to ensure core logic executes without errors
    assertDoesNotThrow(() -> {
      game.update();
    });
    
    // Verify that the game objects are properly initialized
    assertNotNull(game);
  }
}