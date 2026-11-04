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
   * Tests that the Main class can be instantiated and started without exceptions.
   * This verifies basic runtime wiring.
   */
  @Test
  public void testMainInitialization() {
    assertDoesNotThrow(() -> {
      Main.main(new String[]{});
    }, "Main class should initialize and run without exceptions");
  }

  /**
   * Tests basic game logic by creating a Game instance and calling update().
   * This verifies one small core logic check.
   */
  @Test
  public void testGameUpdate() {
    Game game = new Game();
    assertDoesNotThrow(() -> {
      game.update();
    }, "Game update should execute without exceptions");
  }
}