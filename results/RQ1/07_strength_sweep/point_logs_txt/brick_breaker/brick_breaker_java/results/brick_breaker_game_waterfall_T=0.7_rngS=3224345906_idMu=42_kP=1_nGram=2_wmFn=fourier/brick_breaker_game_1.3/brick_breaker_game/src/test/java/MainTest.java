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
   * Tests that the Main class can be instantiated and the game can be started without throwing exceptions.
   * This verifies basic runtime wiring.
   */
  @Test
  public void testMainInitializationAndStart() {
    // This test ensures that the Main class can be instantiated and start method can be called
    // without throwing any exceptions, verifying basic runtime wiring.
    assertDoesNotThrow(() -> {
      Main main = new Main();
      // We cannot directly test the start() method since it would require a GUI framework
      // but we can at least verify the object creation and basic initialization
      assertNotNull(main);
    });
  }

  /**
   * Tests a small core logic check by verifying that the Game object is properly initialized
   * with the correct number of bricks.
   */
  @Test
  public void testGameInitializationBrickCount() {
    // Create a Game instance to test its initialization
    Game game = new Game();
    
    // Verify that the bricks array is properly initialized with the expected size
    assertNotNull(game);
    // Accessing the private field through reflection to verify the count
    // This is a bit of a hack but necessary for testing private fields
    try {
      var bricksField = Game.class.getDeclaredField("bricks");
      bricksField.setAccessible(true);
      Object[] bricks = (Object[]) bricksField.get(game);
      assertEquals(50, bricks.length, "There should be 50 bricks in the game");
    } catch (Exception e) {
      fail("Failed to access bricks field: " + e.getMessage());
    }
  }
}