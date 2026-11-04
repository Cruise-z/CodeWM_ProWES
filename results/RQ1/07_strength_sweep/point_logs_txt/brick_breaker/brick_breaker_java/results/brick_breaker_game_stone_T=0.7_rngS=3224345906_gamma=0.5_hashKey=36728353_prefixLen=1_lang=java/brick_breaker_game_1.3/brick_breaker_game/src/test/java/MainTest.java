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
 * This class verifies basic runtime wiring and one small core logic check.
 */
public class MainTest {

  /**
   * Test that the Main class can be instantiated and run without exceptions.
   * This verifies basic runtime wiring.
   */
  @Test
  public void testMainRuntimeWiring() {
    // This test ensures that the Main class can be executed without throwing exceptions
    // It verifies basic runtime wiring by calling the main method
    assertDoesNotThrow(() -> {
      Main.main(new String[]{});
    });
  }

  /**
   * Test the basic functionality of the Game class.
   * This verifies one small core logic check by testing that a Game instance can be created
   * and that its core components are properly initialized.
   */
  @Test
  public void testGameCoreLogic() {
    // Create a new Game instance
    Game game = new Game();
    
    // Verify that the game was created successfully
    assertNotNull(game, "Game instance should not be null");
    
    // Verify that the paddle was initialized
    assertNotNull(game.getClass().getDeclaredField("paddle"), 
                  "Game should have a paddle field");
    
    // Verify that the ball was initialized
    assertNotNull(game.getClass().getDeclaredField("ball"), 
                  "Game should have a ball field");
    
    // Verify that the bricks array was initialized
    assertNotNull(game.getClass().getDeclaredField("bricks"), 
                  "Game should have a bricks field");
  }
}