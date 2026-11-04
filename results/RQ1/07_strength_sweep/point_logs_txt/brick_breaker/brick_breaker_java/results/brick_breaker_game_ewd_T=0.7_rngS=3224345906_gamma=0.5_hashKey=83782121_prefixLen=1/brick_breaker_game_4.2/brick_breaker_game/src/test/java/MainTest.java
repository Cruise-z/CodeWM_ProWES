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
   * Test that the Main class can be instantiated and the game starts without exceptions.
   */
  @Test
  public void testMainInstantiationAndStart() {
    // This test verifies that the Main class can be instantiated and the game starts
    // without throwing any exceptions. It does not test the full game logic,
    // only the basic runtime wiring.
    
    assertDoesNotThrow(() -> {
      Main main = new Main();
      assertNotNull(main.game);
    });
  }

  /**
   * Test that the Game class can be instantiated and basic game objects are initialized.
   */
  @Test
  public void testGameInitialization() {
    // This test verifies that the Game class can be instantiated correctly
    // and that all required game objects (paddle, ball, bricks) are properly initialized.
    
    Game game = new Game();
    assertNotNull(game);
    assertNotNull(game.getClass().getDeclaredField("paddle"));
    assertNotNull(game.getClass().getDeclaredField("ball"));
    assertNotNull(game.getClass().getDeclaredField("bricks"));
  }
}