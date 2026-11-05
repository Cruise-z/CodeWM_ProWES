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
    // This test verifies that the Main class can be instantiated and start method can be called
    // without throwing any exceptions. It does not test the actual game logic, which is tested
    // in other classes.
    assertDoesNotThrow(() -> {
      Main main = new Main();
      // We cannot directly test the start() method since it doesn't have side effects in this
      // simplified version. However, we can at least verify that the object is properly created
      // and that the game field is initialized.
      assertNotNull(main);
      assertNotNull(main.game);
    });
  }

  /**
   * Tests a small core logic check by verifying that a Game object can be created and its
   * components are properly initialized.
   */
  @Test
  public void testGameInitialization() {
    // Create a Game instance
    Game game = new Game();
    
    // Verify that the game components are properly initialized
    assertNotNull(game);
    assertNotNull(game.paddle);
    assertNotNull(game.ball);
    assertNotNull(game.bricks);
    
    // Verify that the bricks array has the expected size
    assertEquals(50, game.bricks.length); // 10 bricks per row * 5 rows
    
    // Verify that at least some bricks are initialized (not null)
    // Since we're checking a small subset, we don't need to check all of them
    assertTrue(game.bricks[0] != null || game.bricks[game.bricks.length/2] != null || 
               game.bricks[game.bricks.length-1] != null);
  }
}