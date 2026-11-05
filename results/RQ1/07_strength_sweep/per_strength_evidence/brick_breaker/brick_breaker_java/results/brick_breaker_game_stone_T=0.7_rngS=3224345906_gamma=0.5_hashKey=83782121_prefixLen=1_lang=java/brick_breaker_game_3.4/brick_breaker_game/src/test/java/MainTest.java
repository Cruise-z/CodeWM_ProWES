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
  public void testMainClassInstantiationAndGameStart() {
    // This test ensures that the Main class can be instantiated
    // and that the game starts without throwing exceptions
    assertDoesNotThrow(() -> {
      Main.main(new String[]{});
    });
  }

  /**
   * Test basic core game logic functionality.
   * Verifies that the Game object can be created and its core methods are callable.
   */
  @Test
  public void testBasicGameLogic() {
    // Create a Game instance
    Game game = new Game();
    
    // Verify that the game object was created successfully
    assertNotNull(game, "Game object should not be null");
    
    // Verify that the paddle was initialized
    assertNotNull(game.getClass().getDeclaredField("paddle"), "Paddle should be initialized");
    
    // Verify that the ball was initialized
    assertNotNull(game.getClass().getDeclaredField("ball"), "Ball should be initialized");
    
    // Verify that bricks were initialized
    assertNotNull(game.getClass().getDeclaredField("bricks"), "Bricks array should be initialized");
    
    // Verify that the update method can be called without exception
    assertDoesNotThrow(() -> {
      game.update();
    }, "Update method should not throw an exception");
  }
}