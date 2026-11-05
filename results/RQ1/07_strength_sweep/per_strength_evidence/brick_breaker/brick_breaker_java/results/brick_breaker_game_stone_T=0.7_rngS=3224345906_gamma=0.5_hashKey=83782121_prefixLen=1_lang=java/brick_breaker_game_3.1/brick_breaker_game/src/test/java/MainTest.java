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
 * Test class for the Main class.
 * This test verifies basic runtime wiring and one small core logic check.
 */
public class MainTest {

  /**
   * Test that the Main class can be instantiated and the game starts without exceptions.
   * This verifies basic runtime wiring.
   */
  @Test
  public void testMainClassInstantiationAndGameStart() {
    // This test ensures that the Main class can be instantiated
    // and that the game starts without throwing exceptions
    assertDoesNotThrow(() -> {
      Main.main(new String[]{});
    });
  }

  /**
   * Test basic core game logic functionality.
   * Verifies that the Game class can be instantiated and its core methods can be called.
   */
  @Test
  public void testBasicGameLogic() {
    // Create a Game instance
    Game game = new Game();
    
    // Verify that the game can be created without exceptions
    assertNotNull(game);
    
    // Verify that the game has a paddle
    assertNotNull(game.getClass().getDeclaredField("paddle"));
    
    // Verify that the game has a ball
    assertNotNull(game.getClass().getDeclaredField("ball"));
    
    // Verify that the game has bricks
    assertNotNull(game.getClass().getDeclaredField("bricks"));
    
    // Verify that the game's update method doesn't throw an exception
    assertDoesNotThrow(() -> {
      game.update();
    });
  }
}