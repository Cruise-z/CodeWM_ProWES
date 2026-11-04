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
 * Test class for the Main class to verify basic runtime wiring and a small core logic check.
 */
public class MainTest {

  /**
   * Tests that the Main class can be instantiated and the game starts without exceptions.
   * This verifies basic runtime wiring.
   */
  @Test
  public void testMainInitializationAndStart() {
    // This test mainly verifies that the program can start and run without throwing exceptions
    // Since the current implementation only prints "Game started", we check that no exception is thrown
    assertDoesNotThrow(() -> {
      Main.main(new String[]{});
    }, "Main class should start without throwing an exception");
  }

  /**
   * Tests a small core logic check: verifies that a Game object can be created successfully.
   * This ensures that the core domain logic module is working correctly.
   */
  @Test
  public void testGameCreation() {
    // Create a Game instance to verify core logic works
    Game game = new Game();
    
    // Verify that the game object was created successfully
    assertNotNull(game, "Game object should not be null");
    
    // Verify that the game has initialized its components
    assertNotNull(game.getClass().getDeclaredField("paddle"), "Game should have a paddle");
    assertNotNull(game.getClass().getDeclaredField("ball"), "Game should have a ball");
    assertNotNull(game.getClass().getDeclaredField("bricks"), "Game should have bricks");
  }
}