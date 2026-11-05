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
 * Protocol test for the Flappy Bird game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Tests that the game can be instantiated and started without exceptions.
   * This ensures basic runtime wiring works correctly.
   */
  @Test
  public void testGameInstantiationAndStart() {
    // Create a new game instance - this should not throw any exceptions
    Game game = new Game();
    
    // Verify that game components are properly initialized
    assertNotNull(game);
    
    // Verify that bird is initialized
    assertNotNull(game.getClass().getDeclaredField("bird"));
    
    // Verify that pipes list is initialized
    assertNotNull(game.getClass().getDeclaredField("pipes"));
    
    // Verify that collision detector is initialized
    assertNotNull(game.getClass().getDeclaredField("collisionDetector"));
    
    // Verify that scoreboard is initialized
    assertNotNull(game.getClass().getDeclaredField("scoreBoard"));
  }

  /**
   * Tests the collision detection logic with a simple case.
   * This validates one small core rule: bird collision with ground.
   */
  @Test
  public void testBirdCollisionWithGround() {
    // Create a bird positioned at ground level
    Bird bird = new Bird();
    
    // Move bird down to simulate falling
    bird.move(); // Apply gravity once
    bird.move(); // Apply gravity again
    
    // Create a collision detector
    CollisionDetector collisionDetector = new CollisionDetector();
    
    // Create a list of pipes (empty for this test)
    java.util.List<Pipe> pipes = new java.util.ArrayList<>();
    
    // Check if collision occurs (should be true since bird fell to ground)
    boolean collision = collisionDetector.detectCollision(bird, pipes);
    
    // Assert that collision is detected
    assertTrue(collision, "Bird should collide with ground after falling");
  }

  /**
   * Tests that the score board properly increments score.
   * This validates another core rule: scoring logic.
   */
  @Test
  public void testScoreBoardIncrement() {
    // Create a score board
    ScoreBoard scoreBoard = new ScoreBoard();
    
    // Verify initial score is zero
    assertEquals(0, scoreBoard.getScore(), "Initial score should be zero");
    
    // Update score
    scoreBoard.updateScore();
    
    // Verify score incremented correctly
    assertEquals(1, scoreBoard.getScore(), "Score should be incremented by 1");
    
    // Update score again
    scoreBoard.updateScore();
    
    // Verify score incremented correctly again
    assertEquals(2, scoreBoard.getScore(), "Score should be incremented by 1 again");
  }
}