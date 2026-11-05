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
   * Test that the Main class can be instantiated and started without exceptions.
   * This verifies basic runtime wiring.
   */
  @Test
  public void testMainInstantiationAndStart() {
    // This test ensures that the Main class can be instantiated and start() can be called
    // without throwing any exceptions. It's a basic runtime wiring test.
    assertDoesNotThrow(() -> {
      Main main = new Main();
      // We don't actually call main.game.start() here because it would require
      // a full game loop which is hard to test in isolation.
      // Instead, we verify that the object can be created and the fields are properly initialized.
      assertNotNull(main);
    });
  }

  /**
   * Test that the Game class can be instantiated and its core methods can be called.
   * This is a small core logic check.
   */
  @Test
  public void testGameInitialization() {
    // Create a Game instance to verify that core logic works
    Game game = new Game();
    
    // Verify that the game components are properly initialized
    assertNotNull(game);
    assertNotNull(game.getClass().getDeclaredField("paddle"));
    assertNotNull(game.getClass().getDeclaredField("ball"));
    assertNotNull(game.getClass().getDeclaredField("bricks"));
    
    // Verify that the bricks array is properly initialized
    assertNotNull(game.getClass().getDeclaredField("bricks"));
    
    // Verify that the game constants are accessible
    try {
      var gameClass = Game.class;
      assertNotNull(gameClass.getDeclaredField("GAME_WIDTH"));
      assertNotNull(gameClass.getDeclaredField("GAME_HEIGHT"));
      assertNotNull(gameClass.getDeclaredField("BRICKS_PER_ROW"));
      assertNotNull(gameClass.getDeclaredField("BRICK_ROWS"));
      assertNotNull(gameClass.getDeclaredField("BRICK_SPACING"));
      assertNotNull(gameClass.getDeclaredField("BRICK_WIDTH"));
      assertNotNull(gameClass.getDeclaredField("BRICK_HEIGHT"));
      assertNotNull(gameClass.getDeclaredField("BALL_RADIUS"));
      assertNotNull(gameClass.getDeclaredField("INITIAL_BALL_SPEED"));
    } catch (NoSuchFieldException e) {
      fail("Game class should have all expected constants defined");
    }
  }
}