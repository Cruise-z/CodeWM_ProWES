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
   * Tests that the Main class can be instantiated and the game starts without exceptions.
   */
  @Test
  public void testMainInstantiationAndGameStart() {
    // This test verifies that the Main class can be instantiated and the game starts correctly
    assertDoesNotThrow(() -> {
      Main main = new Main();
      assertNotNull(main);
    });
  }

  /**
   * Tests that the Game class can be instantiated and basic game objects are created.
   */
  @Test
  public void testGameInitialization() {
    // Create a Game instance to test basic initialization
    Game game = new Game();
    assertNotNull(game);
    
    // Verify that game objects are properly initialized
    assertNotNull(game.getPaddle());
    assertNotNull(game.getBall());
    assertNotNull(game.getBricks());
    
    // Verify that bricks are initialized correctly
    assertEquals(50, game.getBricks().length); // 5 rows * 10 columns
    
    // Verify that the first brick is properly initialized
    assertNotNull(game.getBricks()[0]);
  }
}