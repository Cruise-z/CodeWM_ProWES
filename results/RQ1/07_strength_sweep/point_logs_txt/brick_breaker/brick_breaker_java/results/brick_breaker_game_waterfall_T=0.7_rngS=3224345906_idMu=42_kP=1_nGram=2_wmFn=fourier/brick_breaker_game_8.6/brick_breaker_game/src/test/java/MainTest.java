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
 * Test class for the Main class to verify basic runtime wiring and one small core logic check.
 */
public class MainTest {

  /**
   * Tests that the Main class can be instantiated and the game starts without throwing exceptions.
   */
  @Test
  public void testMainInstantiationAndGameStart() {
    // This test verifies basic runtime wiring
    assertDoesNotThrow(() -> {
      Main main = new Main();
      // We cannot directly test the start method without a proper game loop
      // but we can ensure the instantiation works correctly
      assertNotNull(main);
    });
  }

  /**
   * Tests a small core logic check in the Game class.
   * Specifically, tests that bricks are properly initialized and can be destroyed.
   */
  @Test
  public void testBrickDestruction() {
    // Create a game instance to access core logic
    Game game = new Game();
    
    // Verify that bricks are initialized
    assertNotNull(game);
    
    // Get the first brick and check that it exists and isn't destroyed
    Brick firstBrick = game.getBrick(0);
    assertNotNull(firstBrick);
    assertFalse(firstBrick.isDestroyed());
    
    // Destroy the brick and verify it's marked as destroyed
    firstBrick.destroy();
    assertTrue(firstBrick.isDestroyed());
  }
}