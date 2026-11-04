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
 * Test class for the Main class to verify basic runtime wiring and core functionality.
 */
public class MainTest {

  /**
   * Tests that the Main class can be instantiated and started without exceptions.
   * This verifies basic runtime wiring.
   */
  @Test
  public void testMainInitializationAndStart() {
    // Create an instance of Main
    Main main = new Main();
    
    // Verify that the game field is initialized
    assertNotNull(main.game, "Game should be initialized in Main");
    
    // Verify that the game is of the correct type
    assertTrue(main.game instanceof Game, "Game field should be an instance of Game");
  }

  /**
   * Tests basic core logic by verifying that the Game object can be created
   * and that its core components are properly initialized.
   */
  @Test
  public void testGameCoreLogic() {
    // Create a Game instance
    Game game = new Game();
    
    // Verify that paddle is initialized
    assertNotNull(game.paddle, "Paddle should be initialized in Game");
    
    // Verify that ball is initialized
    assertNotNull(game.ball, "Ball should be initialized in Game");
    
    // Verify that bricks array is initialized
    assertNotNull(game.bricks, "Bricks array should be initialized in Game");
    
    // Verify that bricks array has the expected size
    assertEquals(50, game.bricks.length, "Bricks array should have 50 elements (5 rows * 10 columns)");
    
    // Verify that paddle has correct initial position
    assertEquals(350, game.paddle.getX(), "Paddle should start at x=350");
    assertEquals(550, game.paddle.getY(), "Paddle should start at y=550");
    
    // Verify that ball has correct initial position and velocity
    assertEquals(400, game.ball.getX(), "Ball should start at x=400");
    assertEquals(300, game.ball.getY(), "Ball should start at y=300");
    assertEquals(3, game.ball.getVelocityX(), "Ball should start with velocityX=3");
    assertEquals(-3, game.ball.getVelocityY(), "Ball should start with velocityY=-3");
  }
}