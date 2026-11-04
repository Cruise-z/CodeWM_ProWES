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
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Tests that the game can be instantiated and started without exceptions.
   * This verifies the basic runtime wiring.
   */
  @Test
  public void testGameInitializationAndStart() {
    // Create a new game instance - this should not throw any exceptions
    Game game = new Game();
    
    // Verify that all components are properly initialized
    assertNotNull(game);
    
    // Note: We cannot directly test startGame() in a unit test
    // as it contains a blocking loop. However, we can verify
    // that the Game object is properly constructed.
  }

  /**
   * Tests the basic collision detection rule with a simple scenario.
   * This verifies one small core rule implementation.
   */
  @Test
  public void testSimpleCollisionDetection() {
    // Create instances of the components involved in collision detection
    Bird bird = new Bird();
    Pipe pipe = new Pipe();
    CollisionDetector collisionDetector = new CollisionDetector();
    
    // Verify that the components are properly created
    assertNotNull(bird);
    assertNotNull(pipe);
    assertNotNull(collisionDetector);
    
    // Test a case where there is no collision
    // Place bird above the pipe
    bird.setY(100);
    // Place pipe such that bird is clearly above the gap
    pipe.setX(200);
    pipe.setTopHeight(150);
    
    boolean collision = collisionDetector.detectCollision(bird, pipe);
    assertFalse(collision, "Bird should not collide with pipe when above the gap");
    
    // Test a case where there is collision - bird hits top of pipe
    bird.setY(100);
    pipe.setX(100);
    pipe.setTopHeight(120);
    
    collision = collisionDetector.detectCollision(bird, pipe);
    assertTrue(collision, "Bird should collide with top pipe");
    
    // Test a case where there is collision - bird hits bottom of pipe
    bird.setY(300);
    pipe.setX(100);
    pipe.setTopHeight(100);
    
    collision = collisionDetector.detectCollision(bird, pipe);
    assertTrue(collision, "Bird should collide with bottom pipe");
  }

  /**
   * Tests that the bird movement mechanics work correctly.
   */
  @Test
  public void testBirdMovement() {
    Bird bird = new Bird();
    
    // Verify initial state
    assertEquals(250.0, bird.getY(), 0.01, "Bird should start at initial Y position");
    assertEquals(0.0, bird.getVelocity(), 0.01, "Bird should start with zero velocity");
    
    // Move the bird once
    bird.move();
    
    // After one move, bird should have fallen due to gravity
    assertTrue(bird.getY() > 250.0, "Bird should have fallen after one move");
    assertTrue(bird.getVelocity() > 0.0, "Bird should have positive velocity after falling");
    
    // Make the bird flap
    double initialY = bird.getY();
    double initialVelocity = bird.getVelocity();
    bird.flap();
    
    // After flapping, bird should have negative velocity
    assertTrue(bird.getVelocity() < 0.0, "Bird should have negative velocity after flapping");
    
    // Move again to see effect of flap
    bird.move();
    
    // Bird should have moved up after flapping
    assertTrue(bird.getY() < initialY, "Bird should have moved up after flapping");
  }

  /**
   * Tests that pipe generation works correctly.
   */
  @Test
  public void testPipeGeneration() {
    Pipe pipe = new Pipe();
    
    // Verify initial state
    assertTrue(pipe.getX() == 500.0, "Pipe should start at initial X position");
    
    // Generate a new pipe
    double originalX = pipe.getX();
    double originalTopHeight = pipe.getTopHeight();
    
    pipe.generate();
    
    // Verify that pipe was regenerated
    assertNotEquals(originalX, pipe.getX(), "Pipe should have a new X position after regeneration");
    assertNotEquals(originalTopHeight, pipe.getTopHeight(), "Pipe should have a new top height after regeneration");
    
    // Verify that generated pipe is within valid height range
    assertTrue(pipe.getTopHeight() >= 50.0 && pipe.getTopHeight() <= 350.0,
               "Generated pipe top height should be within valid range");
  }

  /**
   * Tests that score updates work correctly.
   */
  @Test
  public void testScoreUpdate() {
    ScoreBoard scoreBoard = new ScoreBoard();
    
    // Verify initial score
    assertEquals(0, scoreBoard.getScore(), "Score should start at zero");
    
    // Update score
    int newScore = scoreBoard.updateScore();
    
    // Verify score was incremented
    assertEquals(1, newScore, "Score should be incremented by 1");
    assertEquals(1, scoreBoard.getScore(), "Score board should reflect updated score");
    
    // Update score again
    newScore = scoreBoard.updateScore();
    
    // Verify score was incremented again
    assertEquals(2, newScore, "Score should be incremented by 1 again");
    assertEquals(2, scoreBoard.getScore(), "Score board should reflect updated score");
  }
}