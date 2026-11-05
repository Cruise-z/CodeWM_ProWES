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
   * Test that the Main class can be instantiated and the game can be started without exceptions.
   * This verifies basic runtime wiring.
   */
  @Test
  public void testMainInitializationAndStart() {
    // Create an instance of Main
    Main main = new Main();
    
    // Verify that the game field is properly initialized
    assertNotNull(main.game, "Game instance should not be null after initialization");
    
    // Test that we can call start() without throwing an exception
    assertDoesNotThrow(() -> main.game.start(), "Starting the game should not throw an exception");
  }

  /**
   * Test basic core logic by verifying that the Game object can be created and updated.
   * This includes checking that the game state is correctly managed during an update cycle.
   */
  @Test
  public void testGameUpdateLogic() {
    // Create a new Game instance
    Game game = new Game();
    
    // Verify initial state
    assertNotNull(game, "Game instance should not be null");
    
    // Call update method to test core logic
    assertDoesNotThrow(() -> game.update(), "Updating the game state should not throw an exception");
    
    // Test that the paddle, ball, and bricks are properly initialized
    assertNotNull(game.getClass().getDeclaredField("paddle").get(game), 
                  "Paddle should be initialized");
    assertNotNull(game.getClass().getDeclaredField("ball").get(game), 
                  "Ball should be initialized");
    assertNotNull(game.getClass().getDeclaredField("bricks").get(game), 
                  "Bricks array should be initialized");
  }
}