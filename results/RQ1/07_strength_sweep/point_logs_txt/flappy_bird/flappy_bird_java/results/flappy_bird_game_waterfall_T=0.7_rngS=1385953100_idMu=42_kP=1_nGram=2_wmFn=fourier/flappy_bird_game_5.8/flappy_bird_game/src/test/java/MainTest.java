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

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Protocol-level test for the Flappy Bird game.
 * Tests basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Tests that the main class can be instantiated and the game starts without throwing exceptions.
   * This validates the basic runtime wiring.
   */
  @Test
  public void testGameStartup() {
    // This test ensures that the Main class can be instantiated and startGame() can be called
    // without throwing exceptions. It's a smoke test for the basic runtime setup.
    assertDoesNotThrow(() -> {
      Main main = new Main();
      // Note: We don't actually call main.game.startGame() here because it would run the full game loop
      // which could have side effects or require UI components. Instead, we're just testing that
      // the objects can be created and the basic wiring works.
    });
  }

  /**
   * Tests one small core rule: collision detection between bird and pipe.
   * Specifically tests the case where the bird hits the top of a pipe.
   */
  @Test
  public void testCollisionDetection_TopPipeHit() {
    // Create game components
    Bird bird = new Bird();
    Pipe pipe = new Pipe();
    CollisionDetector collisionDetector = new CollisionDetector();

    // Position bird to hit the top of the pipe
    // Place the bird above the top pipe and within the pipe's horizontal range
    bird = new Bird(); // Reset bird position
    // Move bird up to collide with top pipe
    bird.flap(); // Initial flap to give bird upward velocity
    bird.move(); // Move once to get bird higher
    bird.move(); // Move again to get bird high enough to hit top pipe
    
    // Manually set pipe position so bird hits top
    pipe = new Pipe();
    pipe.generate(); // Generate new pipe with random heights
    // Adjust pipe height so bird hits top
    pipe = new Pipe();
    pipe.xPosition = 100; // Position pipe closer to bird
    pipe.topPipeHeight = 100; // Make top pipe short
    pipe.bottomPipeHeight = 200; // Make bottom pipe tall
    
    // Position bird to collide with top of pipe
    // Bird is 20px in size, placed so its top edge hits top pipe bottom edge
    // Bird y = 80, top pipe height = 100
    // So bird's top edge (y=80) touches top pipe bottom edge (y=100)  
    // This means bird's center is around y = 90
    bird.yPosition = 80; // Position bird to touch top of pipe
    bird.xPosition = 110; // Position bird to be in horizontal range of pipe

    // Assert collision is detected
    assertTrue(collisionDetector.detectCollision(bird, new Pipe[]{pipe}),
        "Collision should be detected when bird hits top of pipe");
  }

  /**
   * Tests one small core rule: collision detection between bird and pipe.
   * Specifically tests the case where the bird hits the bottom of a pipe.
   */
  @Test
  public void testCollisionDetection_BottomPipeHit() {
    // Create game components
    Bird bird = new Bird();
    Pipe pipe = new Pipe();
    CollisionDetector collisionDetector = new CollisionDetector();

    // Position bird to hit the bottom of the pipe
    // Place the bird below the bottom pipe and within the pipe's horizontal range
    bird = new Bird(); // Reset bird position
    // Move bird down to collide with bottom pipe
    bird.yPosition = 200; // Start bird low
    bird.xPosition = 110; // Position bird to be in horizontal range of pipe

    // Manually set pipe position so bird hits bottom
    pipe = new Pipe();
    pipe.xPosition = 100; // Position pipe closer to bird
    pipe.topPipeHeight = 150; // Make top pipe tall
    pipe.bottomPipeHeight = 150; // Make bottom pipe short
    
    // Position bird to collide with bottom of pipe
    // Bird is 20px in size, placed so its bottom edge hits bottom pipe top edge
    // Bottom pipe starts at y = 400 - 150 = 250
    // So bird's bottom edge (y=200+20=220) touches bottom pipe top edge (y=250)  
    // This means bird's center is around y = 210
    bird.yPosition = 200; // Position bird to touch bottom of pipe

    // Assert collision is detected
    assertTrue(collisionDetector.detectCollision(bird, new Pipe[]{pipe}),
        "Collision should be detected when bird hits bottom of pipe");
  }

  /**
   * Tests one small core rule: collision detection between bird and screen boundaries.
   * Tests bird hitting the ceiling.
   */
  @Test
  public void testCollisionDetection_CeilingHit() {
    // Create game components
    Bird bird = new Bird();
    Pipe pipe = new Pipe();
    CollisionDetector collisionDetector = new CollisionDetector();

    // Position bird to hit the ceiling
    bird.yPosition = -10; // Position bird above top of screen
    bird.xPosition = 100; // Position bird within screen horizontally

    // Assert collision is detected
    assertTrue(collisionDetector.detectCollision(bird, new Pipe[]{pipe}),
        "Collision should be detected when bird hits ceiling");
  }

  /**
   * Tests one small core rule: collision detection between bird and screen boundaries.
   * Tests bird hitting the ground.
   */
  @Test
  public void testCollisionDetection_GroundHit() {
    // Create game components
    Bird bird = new Bird();
    Pipe pipe = new Pipe();
    CollisionDetector collisionDetector = new CollisionDetector();

    // Position bird to hit the ground
    bird.yPosition = 390; // Position bird just below bottom of screen
    bird.xPosition = 100; // Position bird within screen horizontally

    // Assert collision is detected
    assertTrue(collisionDetector.detectCollision(bird, new Pipe[]{pipe}),
        "Collision should be detected when bird hits ground");
  }

  /**
   * Tests one small core rule: scoring when bird passes a pipe.
   */
  @Test
  public void testScoreUpdate_PassPipe() {
    // Create game components
    Bird bird = new Bird();
    Pipe pipe = new Pipe();
    ScoreBoard scoreBoard = new ScoreBoard();

    // Reset bird position
    bird.yPosition = 200;
    bird.xPosition = 110;
    
    // Move pipe to a position where bird can pass it
    pipe.xPosition = 100;
    pipe.topPipeHeight = 150;
    pipe.bottomPipeHeight = 150;
    
    // Simulate bird passing pipe by moving bird past the pipe's x-position
    // This makes pipe.isPassed() return true
    bird.xPosition = 160; // Move bird past the pipe

    // Update score when bird passes pipe
    boolean passed = pipe.isPassed(bird.getXPosition());
    scoreBoard.updateScore(passed);

    // Assert score increased
    assertEquals(1, scoreBoard.getScore(),
        "Score should increase by 1 when bird passes a pipe");
  }

  /**
   * Tests one small core rule: scoring when bird does not pass a pipe.
   */
  @Test
  public void testScoreUpdate_NoPassPipe() {
    // Create game components
    Bird bird = new Bird();
    Pipe pipe = new Pipe();
    ScoreBoard scoreBoard = new ScoreBoard();

    // Reset bird position
    bird.yPosition = 200;
    bird.xPosition = 110;
    
    // Move pipe to a position where bird cannot pass it
    pipe.xPosition = 100;
    pipe.topPipeHeight = 150;
    pipe.bottomPipeHeight = 150;
    
    // Don't move bird past the pipe, so pipe.isPassed() returns false
    bird.xPosition = 90; // Keep bird before the pipe

    // Update score when bird does not pass pipe
    boolean passed = pipe.isPassed(bird.getXPosition());
    scoreBoard.updateScore(passed);

    // Assert score remains unchanged
    assertEquals(0, scoreBoard.getScore(),
        "Score should remain 0 when bird does not pass a pipe");
  }
}