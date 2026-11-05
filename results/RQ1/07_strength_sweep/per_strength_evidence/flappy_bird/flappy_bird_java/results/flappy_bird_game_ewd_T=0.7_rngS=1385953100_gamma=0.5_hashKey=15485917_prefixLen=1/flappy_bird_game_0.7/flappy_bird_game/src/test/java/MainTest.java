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
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Tests the basic runtime wiring by ensuring the game can be instantiated and started.
   */
  @Test
  public void testGameInstantiationAndStart() {
    // Arrange
    Game game = new Game();

    // Act
    // Call startGame to ensure it doesn't throw exceptions
    game.startGame();

    // Assert
    // Verify that the game is running after starting
    assertTrue(game.isRunning());

    // Verify initial state
    assertEquals(0, game.getScore());
    assertEquals(250.0, game.getBirdYPosition(), 0.01);
    assertEquals(400.0, game.getPipeXPosition(), 0.01);
  }

  /**
   * Tests one small core rule: collision detection when bird hits a pipe.
   */
  @Test
  public void testCollisionDetection() {
    // Arrange
    Bird bird = new Bird();
    Pipe pipe = new Pipe(0); // Place pipe at x=0 to potentially collide
    
    // Move bird down to create potential collision
    bird.move();
    bird.move();
    bird.move();
    
    // Move pipe to be in collision position
    pipe.move();
    pipe.move();
    
    CollisionDetector collisionDetector = new CollisionDetector(bird, pipe);

    // Act
    boolean collisionDetected = collisionDetector.detectCollision();

    // Assert
    assertTrue("Collision should be detected when bird hits pipe", collisionDetected);
  }

  /**
   * Tests one small core rule: scoring when bird passes a pipe.
   */
  @Test
  public void testScoreUpdate() {
    // Arrange
    Bird bird = new Bird();
    Pipe pipe = new Pipe(400); // Start pipe far away
    ScoreBoard scoreBoard = new ScoreBoard();

    // Move bird past the pipe
    bird.move();
    bird.move();
    bird.move();
    pipe.move();
    pipe.move();
    pipe.move();

    // Act
    scoreBoard.updateScore(pipe);

    // Assert
    assertEquals("Score should increase by 1 when bird passes pipe", 1, scoreBoard.getScore());
  }
}