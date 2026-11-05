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
   * Test that the Main class can be instantiated and started without throwing exceptions.
   * This verifies basic runtime wiring.
   */
  @Test
  public void testMainInitialization() {
    assertDoesNotThrow(() -> {
      Main.main(new String[]{});
    }, "Main should initialize and run without throwing exceptions");
  }

  /**
   * Test the basic functionality of the Game class to ensure core logic works.
   * This checks that the Game can be instantiated and its update method doesn't throw exceptions.
   */
  @Test
  public void testGameCoreLogic() {
    Game game = new Game();
    assertDoesNotThrow(() -> {
      game.update();
    }, "Game update should not throw exceptions");
  }
}