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
 * This test verifies basic runtime wiring and a small core logic check.
 */
public class MainTest {

  /**
   * Test basic runtime invocation and wiring.
   * Verifies that the Main class can be instantiated and the start method can be called
   * without throwing exceptions.
   */
  @Test
  public void testMainRuntimeWiring() {
    // This test ensures that the Main class can be executed without errors
    // It doesn't test the actual game logic, but rather verifies the basic runtime setup
    assertDoesNotThrow(() -> {
      Main.main(new String[]{});
    });
  }

  /**
   * Test one small core logic check.
   * Verifies that the Game class can be instantiated and its basic methods can be called
   * without throwing exceptions.
   */
  @Test
  public void testGameCoreLogic() {
    // Create a new Game instance
    Game game = new Game();
    
    // Verify that the game can be initialized without errors
    assertNotNull(game);
    
    // Verify that the game has the expected number of bricks
    assertEquals(50, game.getBricks().length);
    
    // Verify that the paddle and ball are properly initialized
    assertNotNull(game.getPaddle());
    assertNotNull(game.getBall());
  }
}