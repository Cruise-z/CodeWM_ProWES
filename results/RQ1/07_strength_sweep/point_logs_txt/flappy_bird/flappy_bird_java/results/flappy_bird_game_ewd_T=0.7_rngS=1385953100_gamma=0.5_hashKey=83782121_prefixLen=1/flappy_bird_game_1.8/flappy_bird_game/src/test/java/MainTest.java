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
  public void testGameInitializationAndStart() {
    // Create game instance - this should not throw any exceptions
    Game game = new Game();
    
    // Verify game components are properly initialized
    assertNotNull(game.getBird());
    assertNotNull(game.getPipes());
    assertNotNull(game.getCollisionDetector());
    assertNotNull(game.getScoreBoard());
    
    // Verify initial score is zero
    assertEquals(0, game.getScore());
    
    // Verify bird properties are set correctly
    Bird bird = game.getBird();
    assertEquals(250.0, bird.getY(), 0.01);
    assertEquals(0.0, bird.getVelocity(), 0.01);
    assertEquals(30, bird.getWidth());
    assertEquals(30, bird.getHeight());
    
    // Verify pipe properties are set correctly
    Pipe pipe = new Pipe(100.0);
    assertEquals(100.0, pipe.getX(), 0.01);
    assertEquals(50, pipe.getGap());
    assertEquals(50, pipe.getWidth());
    
    // Verify collision detector works
    CollisionDetector detector = game.getCollisionDetector();
    assertTrue(detector != null);
    
    // Verify scoreboard works
    ScoreBoard scoreboard = game.getScoreBoard();
    assertEquals(0, scoreboard.getScore());
  }

  /**
   * Test a small core rule: bird movement physics.
   * Verifies that the bird responds to gravity and flapping.
   */
  @Test
  public void testBirdMovementPhysics() {
    // Create a new bird
    Bird bird = new Bird();
    
    // Verify initial state
    assertEquals(250.0, bird.getY(), 0.01);
    assertEquals(0.0, bird.getVelocity(), 0.01);
    
    // Apply gravity (move once)
    bird.move();
    assertEquals(250.0 + 0.5, bird.getY(), 0.01); // y = y0 + velocity
    assertEquals(0.5, bird.getVelocity(), 0.01); // velocity += gravity
    
    // Apply gravity again
    bird.move();
    assertEquals(250.5 + 0.5, bird.getY(), 0.01); // y = y0 + velocity
    assertEquals(1.0, bird.getVelocity(), 0.01); // velocity += gravity
    
    // Make the bird flap
    bird.flap();
    assertEquals(-8.0, bird.getVelocity(), 0.01); // velocity reset to flap force
    assertEquals(251.0, bird.getY(), 0.01); // y unchanged by flap
  }

  /**
   * Test pipe generation and movement.
   */
  @Test
  public void testPipeGenerationAndMovement() {
    // Create a pipe at x=100
    Pipe pipe = new Pipe(100.0);
    
    // Verify initial state
    assertEquals(100.0, pipe.getX(), 0.01);
    assertTrue(pipe.getTopHeight() >= 50 && pipe.getTopHeight() <= 350);
    
    // Move the pipe
    pipe.move();
    assertEquals(97.0, pipe.getX(), 0.01); // x -= SPEED (3.0)
    
    // Verify pipe is not off screen yet
    assertFalse(pipe.isOffScreen());
    
    // Move pipe far enough to be off screen
    for (int i = 0; i < 50; i++) {
      pipe.move();
    }
    assertTrue(pipe.isOffScreen());
  }
}