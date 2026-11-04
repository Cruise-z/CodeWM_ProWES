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

package com.example.flappybird;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Protocol-level test for the Flappy Bird game.
 * Tests basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Test that the game can be instantiated and started without exceptions.
   * This verifies basic runtime wiring.
   */
  @Test
  public void testGameInstantiationAndStart() {
    // Create a game instance - this should not throw any exceptions
    Game game = new Game();
    
    // Verify that all components are properly initialized
    assertNotNull(game);
    
    // Since we cannot easily test the full game loop in a unit test,
    // we verify that the core objects are correctly created
    Bird bird = new Bird();
    Pipe pipe = new Pipe(400.0);
    CollisionDetector collisionDetector = new CollisionDetector();
    ScoreBoard scoreBoard = new ScoreBoard();
    
    assertNotNull(bird);
    assertNotNull(pipe);
    assertNotNull(collisionDetector);
    assertNotNull(scoreBoard);
  }

  /**
   * Test the collision detection logic with a simple scenario.
   * This verifies one small core rule.
   */
  @Test
  public void testCollisionDetectionBasic() {
    // Create a bird at a position where it should not collide
    Bird bird = new Bird();
    // Move bird to a safe position
    bird.move(); // Apply gravity once
    
    // Create a pipe that the bird should not collide with
    Pipe pipe = new Pipe(100.0);
    pipe.generate(); // Generate random pipe heights
    
    // Create a list of pipes
    java.util.List<Pipe> pipes = new java.util.ArrayList<>();
    pipes.add(pipe);
    
    // Create collision detector
    CollisionDetector collisionDetector = new CollisionDetector();
    
    // Verify no collision occurs in this scenario
    assertFalse(collisionDetector.detectCollision(bird, pipes));
  }

  /**
   * Test the score update logic with a simple scenario.
   * This verifies one small core rule.
   */
  @Test
  public void testScoreUpdateBasic() {
    // Create a bird
    Bird bird = new Bird();
    
    // Create a pipe that has not been passed
    Pipe pipe = new Pipe(100.0);
    pipe.generate();
    
    // Create a list of pipes
    java.util.List<Pipe> pipes = new java.util.ArrayList<>();
    pipes.add(pipe);
    
    // Create score board
    ScoreBoard scoreBoard = new ScoreBoard();
    
    // Initially, score should be zero
    assertEquals(0, scoreBoard.getScore());
    
    // Update score - bird should have passed the pipe
    bird.move(); // Move bird forward
    scoreBoard.updateScore(pipes, bird);
    
    // Score should be incremented
    assertEquals(1, scoreBoard.getScore());
  }
}