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
 * Test class for the main entry point of the Brick Breaker game.
 * This test verifies basic runtime wiring and one small core logic check.
 */
public class MainTest {

  /**
   * Tests that the main method can be invoked without throwing exceptions.
   * This ensures basic runtime wiring works correctly.
   */
  @Test
  public void testMainMethodInvokesWithoutException() {
    // This test simply ensures that the main method runs without throwing exceptions
    // which validates basic runtime wiring
    assertDoesNotThrow(() -> {
      Main.main(new String[]{});
    });
  }

  /**
   * Tests a small core logic check in the Game class.
   * Specifically, tests that bricks can be destroyed properly.
   */
  @Test
  public void testBrickDestruction() {
    // Create a brick at a known position
    Brick brick = new Brick(100, 100, 50, 20);
    
    // Verify brick is initially not destroyed
    assertFalse(brick.isDestroyed(), "Brick should not be destroyed initially");
    
    // Destroy the brick
    brick.destroy();
    
    // Verify brick is now destroyed
    assertTrue(brick.isDestroyed(), "Brick should be destroyed after calling destroy()");
  }
}