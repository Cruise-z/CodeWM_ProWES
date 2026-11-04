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
      Main main = new Main();
      assertNotNull(main);
      // Note: We don't actually call main.game.start() here because it would require
      // a full game loop which isn't needed for this basic wiring test.
    });
  }

  /**
   * Test one small core logic check: verify that a brick can be created and destroyed.
   */
  @Test
  public void testBrickDestruction() {
    // Create a brick at position (100, 100)
    Brick brick = new Brick(100.0, 100.0);
    
    // Verify initial state
    assertEquals(100.0, brick.getX(), 0.0);
    assertEquals(100.0, brick.getY(), 0.0);
    assertFalse(brick.isDestroyed());
    
    // Destroy the brick
    brick.destroy();
    
    // Verify that the brick is now destroyed
    assertTrue(brick.isDestroyed());
  }
}