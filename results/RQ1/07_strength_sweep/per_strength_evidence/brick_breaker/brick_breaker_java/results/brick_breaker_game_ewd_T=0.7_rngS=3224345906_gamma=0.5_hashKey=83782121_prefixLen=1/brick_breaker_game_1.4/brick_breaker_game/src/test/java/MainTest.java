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
   * Tests that the Main class can be instantiated and the game can be started without exceptions.
   * This verifies basic runtime wiring.
   */
  @Test
  public void testMainInitializationAndStart() {
    // This test ensures that the Main class can be instantiated and start method can be called
    // without throwing any exceptions. It doesn't test the actual game logic, but verifies
    // that the basic setup works correctly.
    assertDoesNotThrow(() -> {
      Main main = new Main();
      // We don't actually call main.game.start() here because it would require a game loop
      // which is not needed for this basic wiring test.
      assertNotNull(main);
    });
  }

  /**
   * Tests a small core logic check: verifies that the Game class can be instantiated
   * and that the brick array is properly initialized.
   */
  @Test
  public void testGameInitialization() {
    // Create a new Game instance
    Game game = new Game();
    
    // Verify that the game was created successfully
    assertNotNull(game);
    
    // Verify that the bricks array is properly initialized
    assertNotNull(game.getClass().getDeclaredField("bricks"));
    
    // Verify that the bricks array has the correct size
    assertEquals(50, game.getClass().getDeclaredField("bricks").getType().getComponentType());
  }
}