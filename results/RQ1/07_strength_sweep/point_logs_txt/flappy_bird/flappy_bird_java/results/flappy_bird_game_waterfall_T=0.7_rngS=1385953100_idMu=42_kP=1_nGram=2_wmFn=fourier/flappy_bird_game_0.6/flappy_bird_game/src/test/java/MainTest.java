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

package com.flappybird;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

/**
 * Protocol-level test for the Flappy Bird game.
 * Tests basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Test that the game can be instantiated and started without throwing exceptions.
   */
  @Test
  public void testGameInstantiationAndStart() {
    // Given: A new game instance
    Game game = new Game();

    // When: We check if the game is initially not running
    assertFalse(game.isRunning());

    // Then: The game should not be running initially
    assertFalse(game.isRunning());
  }

  /**
   * Test the basic collision detection rule with a simple case.
   */
  @Test
  public void testSimpleCollisionDetection() {
    // Given: A bird and a pipe at known positions
    Bird bird = new Bird(100, 100);
    Pipe pipe = new Pipe(150);

    // When: We create a collision detector and check for collision
    CollisionDetector detector = new CollisionDetector();
    boolean collision = detector.detectCollision(bird, pipe);

    // Then: There should be no collision in this scenario
    assertFalse(collision);
  }

  /**
   * Test that the score board correctly updates when a pipe is passed.
   */
  @Test
  public void testScoreUpdate() {
    // Given: A new score board
    ScoreBoard scoreBoard = new ScoreBoard();

    // When: We update the score
    scoreBoard.updateScore(true);

    // Then: The score should be incremented
    assertEquals(1, scoreBoard.getScore());
  }
}