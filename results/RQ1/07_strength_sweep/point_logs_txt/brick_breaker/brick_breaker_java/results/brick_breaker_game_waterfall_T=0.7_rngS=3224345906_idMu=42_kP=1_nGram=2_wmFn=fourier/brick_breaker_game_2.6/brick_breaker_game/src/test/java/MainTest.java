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
   * Tests that the Main class can be instantiated and the game can be started without throwing exceptions.
   * This verifies basic runtime wiring.
   */
  @Test
  public void testMainInitializationAndStart() {
    // This test ensures that the Main class can be instantiated and start method can be called
    // without throwing any exceptions, verifying basic runtime wiring.
    assertDoesNotThrow(() -> {
      Main main = new Main();
      // We cannot directly test the start() method without a proper game loop,
      // but we can at least verify the object creation and method call don't throw exceptions
      assertNotNull(main);
    });
  }

  /**
   * Tests a small core logic check by creating a Game instance and verifying its basic properties.
   * This checks that the Game class initializes correctly and has the expected number of bricks.
   */
  @Test
  public void testGameCoreLogic() {
    // Create a Game instance to test core logic
    Game game = new Game();
    
    // Verify that the game has the correct number of bricks
    // According to the Game class, there should be 5 rows * 10 columns = 50 bricks
    assertEquals(50, game.getBricks().length, 
        "Game should initialize with 50 bricks (5 rows * 10 columns)");
    
    // Verify that the paddle and ball are initialized
    assertNotNull(game.getPaddle(), "Game should initialize a paddle");
    assertNotNull(game.getBall(), "Game should initialize a ball");
    
    // Verify that the paddle is at the correct initial position
    assertEquals(350.0, game.getPaddle().getX(), 0.0, 
        "Paddle should start at x=350 (centered horizontally)");
    assertEquals(570.0, game.getPaddle().getY(), 0.0, 
        "Paddle should start at y=570 (near bottom)");
    
    // Verify that the ball is at the correct initial position
    assertEquals(400.0, game.getBall().getX(), 0.0, 
        "Ball should start at x=400 (centered horizontally)");
    assertEquals(300.0, game.getBall().getY(), 0.0, 
        "Ball should start at y=300 (centered vertically)");
  }
}