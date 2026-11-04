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
   * Test that the main entry point can be invoked without exceptions.
   * This verifies the basic runtime wiring of the application.
   */
  @Test
  public void testMainEntryPoint() {
    // Just ensure the main method can be called without throwing exceptions
    assertDoesNotThrow(() -> {
      Main.main(new String[]{});
    });
  }

  /**
   * Test that the Bird class can be instantiated and moved correctly.
   * This verifies the basic functionality of the Bird domain entity.
   */
  @Test
  public void testBirdMovement() {
    Bird bird = new Bird();
    double initialY = bird.getY();
    double initialVelocity = bird.getVelocity();
    
    // Move the bird
    bird.move();
    
    // Verify the bird moved downward due to gravity
    assertTrue(bird.getY() > initialY, "Bird should move downward due to gravity");
    assertEquals(initialVelocity + Bird.GRAVITY, bird.getVelocity(), 
        "Bird velocity should increase due to gravity");
  }

  /**
   * Test that the Pipe class can be generated and moved correctly.
   * This verifies the basic functionality of the Pipe domain entity.
   */
  @Test
  public void testPipeGenerationAndMovement() {
    Pipe pipe = Pipe.generate(400);
    double initialX = pipe.getX();
    
    // Move the pipe
    pipe.move();
    
    // Verify the pipe moved leftward
    assertTrue(pipe.getX() < initialX, "Pipe should move leftward");
    assertEquals(initialX - Pipe.SPEED, pipe.getX(), 
        "Pipe should move by the defined speed amount");
  }

  /**
   * Test that the CollisionDetector correctly identifies pipe collisions.
   * This verifies one small core rule of the game.
   */
  @Test
  public void testPipeCollisionDetection() {
    Bird bird = new Bird();
    Pipe pipe = new Pipe(100);
    
    // Place bird so it collides with pipe
    bird.setY(pipe.getTopHeight() - bird.getHeight() + 1);
    
    CollisionDetector detector = new CollisionDetector();
    boolean collision = detector.checkPipeCollision(bird, pipe);
    
    assertTrue(collision, "Bird should collide with pipe when overlapping vertically");
  }

  /**
   * Test that the ScoreBoard correctly updates the score.
   * This verifies one small core rule of the game.
   */
  @Test
  public void testScoreUpdate() {
    ScoreBoard scoreBoard = new ScoreBoard();
    int initialScore = scoreBoard.getScore();
    
    // Update score
    scoreBoard.updateScore(1);
    
    assertEquals(initialScore + 1, scoreBoard.getScore(), 
        "Score should increase by 1");
  }
}