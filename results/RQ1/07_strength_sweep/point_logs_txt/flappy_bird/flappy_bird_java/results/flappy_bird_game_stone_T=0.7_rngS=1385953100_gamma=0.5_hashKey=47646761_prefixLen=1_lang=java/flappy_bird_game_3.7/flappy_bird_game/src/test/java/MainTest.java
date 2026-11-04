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
    // Create test objects
    Bird bird = new Bird();
    Pipe pipe = new Pipe();
    CollisionDetector collisionDetector = new CollisionDetector();
    
    // Verify that collision detector can be created
    assertNotNull(collisionDetector);
    
    // Test case 1: Bird should not collide with pipe when not touching
    // Set bird at a safe position
    bird.setY(200.0);
    // Set pipe at a position where bird won't hit it
    pipe.setX(300.0);
    pipe.setTopHeight(150.0);
    
    boolean collision = collisionDetector.detectCollision(bird, pipe);
    assertFalse(collision, "Bird should not collide with pipe when not touching");
    
    // Test case 2: Bird collides with top pipe
    bird.setY(100.0); // Bird positioned to hit top pipe
    collision = collisionDetector.detectCollision(bird, pipe);
    assertTrue(collision, "Bird should collide with top pipe");
    
    // Test case 3: Bird collides with bottom pipe
    bird.setY(300.0); // Bird positioned to hit bottom pipe
    collision = collisionDetector.detectCollision(bird, pipe);
    assertTrue(collision, "Bird should collide with bottom pipe");
  }

  /**
   * Tests the basic score update rule.
   */
  @Test
  public void testScoreUpdate() {
    ScoreBoard scoreBoard = new ScoreBoard();
    
    // Verify initial score is zero
    assertEquals(0, scoreBoard.getScore(), "Initial score should be zero");
    
    // Update score
    int newScore = scoreBoard.updateScore();
    
    // Verify score is incremented
    assertEquals(1, newScore, "Score should be incremented by 1");
    assertEquals(1, scoreBoard.getScore(), "Score board should reflect updated score");
    
    // Update score again
    int anotherScore = scoreBoard.updateScore();
    
    // Verify score is incremented again
    assertEquals(2, anotherScore, "Score should be incremented by 1 again");
    assertEquals(2, scoreBoard.getScore(), "Score board should reflect updated score");
  }
}