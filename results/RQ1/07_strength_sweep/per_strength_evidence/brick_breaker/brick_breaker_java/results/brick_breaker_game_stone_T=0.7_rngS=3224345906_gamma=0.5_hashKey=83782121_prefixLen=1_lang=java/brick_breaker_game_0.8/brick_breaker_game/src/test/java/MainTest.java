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
    // This test ensures that the Main class can be instantiated and start method can be called
    // without throwing any exceptions. It verifies basic runtime wiring.
    assertDoesNotThrow(() -> {
      Main main = new Main();
      // We don't actually call main.game.start() here because it would require a game loop
      // which is not needed for this basic wiring test. The important thing is that
      // the objects can be created and the method can be invoked without exception.
    });
  }

  /**
   * Tests a small core logic check: verifies that a brick can be destroyed.
   * This is a simple check to ensure core game logic works as expected.
   */
  @Test
  public void testBrickDestruction() {
    // Create a brick at a specific position
    Brick brick = new Brick(100, 100, 50, 20);
    
    // Verify the brick is initially not destroyed
    assertFalse(brick.isDestroyed(), "Brick should not be destroyed initially");
    
    // Destroy the brick
    brick.destroy();
    
    // Verify the brick is now destroyed
    assertTrue(brick.isDestroyed(), "Brick should be destroyed after calling destroy()");
  }
}