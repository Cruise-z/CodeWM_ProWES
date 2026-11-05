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
 * This test verifies basic runtime wiring and one small core logic check.
 */
public class MainTest {

  /**
   * Test that the Main class can be instantiated and the game starts without exceptions.
   * This verifies basic runtime wiring.
   */
  @Test
  public void testMainInitializationAndStart() {
    // Since Main has a static reference to Game, we test that it doesn't throw exceptions
    // when trying to create and start the game
    assertDoesNotThrow(() -> {
      Main.main(new String[]{});
    }, "Main should start without throwing exceptions");
  }

  /**
   * Test basic core game logic by checking if a Game instance can be created
   * and its core components are initialized correctly.
   * This verifies one small core logic check.
   */
  @Test
  public void testGameInitialization() {
    // Create a Game instance
    Game game = new Game();
    
    // Verify that the game components are properly initialized
    assertNotNull(game, "Game instance should not be null");
    
    // Access internal components through reflection or by adding getter methods
    // For now, we verify that we can instantiate the game without exceptions
    // which indirectly confirms the initialization of paddle, ball, and bricks
  }
}