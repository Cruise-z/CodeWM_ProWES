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
    
    // Verify that game components are properly initialized
    assertNotNull(game.getBird(), "Bird should be initialized");
    assertNotNull(game.getPipe(), "Pipe should be initialized");
    assertNotNull(game.getScoreBoard(), "ScoreBoard should be initialized");
    
    // Verify initial game state
    assertFalse(game.isGameOver(), "Game should not be over initially");
    assertEquals(0, game.getScore(), "Score should start at zero");
  }

  /**
   * Tests the core collision detection rule with a simple scenario.
   * This verifies one small core rule implementation.
   */
  @Test
  public void testSimpleCollisionDetection() {
    // Create game components
    Bird bird = new Bird();
    Pipe pipe = new Pipe(100.0);
    CollisionDetector collisionDetector = new CollisionDetector();
    
    // Test case 1: Bird not colliding with pipe
    // Position bird above the top pipe
    bird.setY(100.0);
    assertFalse(collisionDetector.detectCollision(bird, pipe), 
        "Bird should not collide when above top pipe");
    
    // Test case 2: Bird colliding with top pipe
    // Position bird such that it overlaps with top pipe
    bird.setY(50.0);
    assertTrue(collisionDetector.detectCollision(bird, pipe), 
        "Bird should collide when overlapping with top pipe");
    
    // Test case 3: Bird colliding with bottom pipe
    // Position bird such that it overlaps with bottom pipe
    bird.setY(250.0);
    assertTrue(collisionDetector.detectCollision(bird, pipe), 
        "Bird should collide when overlapping with bottom pipe");
  }

  /**
   * Tests that the score board correctly increments the score.
   * This verifies another core rule implementation.
   */
  @Test
  public void testScoreUpdate() {
    ScoreBoard scoreBoard = new ScoreBoard();
    
    // Initial score should be zero
    assertEquals(0, scoreBoard.getScore(), "Initial score should be zero");
    
    // Update score multiple times
    int firstScore = scoreBoard.updateScore();
    assertEquals(1, firstScore, "First score increment should be 1");
    assertEquals(1, scoreBoard.getScore(), "Score should be 1 after first increment");
    
    int secondScore = scoreBoard.updateScore();
    assertEquals(2, secondScore, "Second score increment should be 1");
    assertEquals(2, scoreBoard.getScore(), "Score should be 2 after second increment");
  }

  /**
   * Tests that the bird flapping functionality works correctly.
   */
  @Test
  public void testBirdFlap() {
    Bird bird = new Bird();
    
    // Record initial velocity
    double initialVelocity = bird.getVelocity();
    
    // Perform flap action
    bird.flap();
    
    // After flapping, velocity should be negative (upward)
    assertTrue(bird.getVelocity() < 0, "Bird velocity should be negative after flapping");
    
    // The velocity should be the FLAP_FORCE value
    assertEquals(-8.0, bird.getVelocity(), 0.001, "Bird velocity should equal FLAP_FORCE after flapping");
  }
}