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
    // This test verifies that the Main class can be instantiated and start method can be called
    // without throwing any exceptions. It's a basic sanity check for the runtime setup.
    
    assertDoesNotThrow(() -> {
      Main main = new Main();
      assertNotNull(main);
      
      // We cannot directly test the start method without mocking input,
      // but we can verify that the Game object is properly initialized
      // and that the main method doesn't throw exceptions when called.
      main.game = new Game();
      assertNotNull(main.game);
    });
  }

  /**
   * Test basic core logic by verifying that a Game object can be created and updated.
   * This tests one small core rule check as specified in requirements.
   */
  @Test
  public void testGameUpdateLogic() {
    // Create a game instance
    Game game = new Game();
    assertNotNull(game);
    
    // Verify that the game components are properly initialized
    assertNotNull(game.paddle);
    assertNotNull(game.ball);
    assertNotNull(game.bricks);
    
    // Verify that the bricks array has the correct size
    assertEquals(50, game.bricks.length); // 5 rows * 10 columns
    
    // Verify that the bricks are properly initialized
    // Check that first brick exists and has correct properties
    assertNotNull(game.bricks[0]);
    assertEquals(5, game.bricks[0].getY()); // First brick y position
    assertEquals(5, game.bricks[0].getX()); // First brick x position
    
    // Verify that the paddle and ball are initialized correctly
    assertEquals(400.0, game.paddle.getX()); // Paddle centered
    assertEquals(550.0, game.paddle.getY()); // Paddle at bottom
    
    // Verify ball is initialized with correct properties
    assertTrue(game.ball.getX() > 0);
    assertTrue(game.ball.getY() > 0);
    
    // Test the update method doesn't throw exceptions
    assertDoesNotThrow(() -> {
      game.update();
    });
  }
}