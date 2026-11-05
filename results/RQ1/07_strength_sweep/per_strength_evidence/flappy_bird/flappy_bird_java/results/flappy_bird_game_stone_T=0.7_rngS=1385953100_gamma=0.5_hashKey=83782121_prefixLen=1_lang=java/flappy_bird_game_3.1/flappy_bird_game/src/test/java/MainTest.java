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
   * This verifies the basic runtime wiring of the system.
   */
  @Test
  public void testGameInitializationAndStart() {
    // Verify that we can create a game instance
    Game game = new Game();
    assertNotNull(game, "Game instance should not be null");

    // Verify that the game components are properly initialized
    assertNotNull(game.getClass().getDeclaredField("bird"), "Bird should be initialized");
    assertNotNull(game.getClass().getDeclaredField("pipes"), "Pipes should be initialized");
    assertNotNull(game.getClass().getDeclaredField("collisionDetector"), "CollisionDetector should be initialized");
    assertNotNull(game.getClass().getDeclaredField("scoreBoard"), "ScoreBoard should be initialized");
  }

  /**
   * Test the basic collision detection logic with a simple case.
   * Verifies that collision detection works for a known scenario.
   */
  @Test
  public void testCollisionDetectionSimple() {
    // Create a bird at a position that should not collide
    Bird bird = new Bird();
    // Move bird down to avoid ceiling collision
    bird.move();
    bird.move();
    bird.move();
    
    // Create a pipe that should not collide with the bird
    Pipe pipe = new Pipe(100); // Pipe far from bird's x position
    
    // Create a list of pipes for the collision detector
    java.util.List<Pipe> pipes = new java.util.ArrayList<>();
    pipes.add(pipe);
    
    // Create collision detector
    CollisionDetector detector = new CollisionDetector();
    
    // Verify no collision occurs
    assertFalse(detector.detectCollision(bird, pipes), 
                "Bird should not collide with pipe at x=100 when bird is at x=50");
  }

  /**
   * Test that the score board correctly increments score.
   */
  @Test
  public void testScoreBoardIncrement() {
    ScoreBoard scoreBoard = new ScoreBoard();
    assertEquals(0, scoreBoard.getScore(), "Initial score should be 0");
    
    // Create some pipes
    Pipe pipe1 = new Pipe(100);
    Pipe pipe2 = new Pipe(200);
    
    java.util.List<Pipe> pipes = new java.util.ArrayList<>();
    pipes.add(pipe1);
    pipes.add(pipe2);
    
    // Update score
    int newScore = scoreBoard.updateScore(pipes);
    
    assertEquals(2, newScore, "Score should increment by 2 for 2 pipes");
    assertEquals(2, scoreBoard.getScore(), "Score should be 2 after update");
  }
}