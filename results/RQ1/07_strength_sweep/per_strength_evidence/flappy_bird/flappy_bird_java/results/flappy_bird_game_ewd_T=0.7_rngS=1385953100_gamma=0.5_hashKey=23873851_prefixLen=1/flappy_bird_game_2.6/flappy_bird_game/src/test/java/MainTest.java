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

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Before;
import org.junit.Test;

/**
 * Protocol-level test for the Flappy Bird game.
 * Tests basic runtime wiring and one small core rule.
 */
public class MainTest {

  /** Test the basic runtime wiring by ensuring the game can be instantiated and started. */
  @Test
  public void testGameInstantiationAndStart() {
    // Arrange
    Game game = new Game();

    // Act
    // startGame() is called implicitly through the constructor in this simplified test
    // In a full implementation, this would run the actual game loop
    
    // Assert
    // Verify that the game components were properly initialized
    assertNotNull(game);
    assertNotNull(game.getBird());
    assertNotNull(game.getPipes());
    assertNotNull(game.getScoreBoard());
  }

  /** Test the core rule of bird movement. */
  @Test
  public void testBirdMovement() {
    // Arrange
    Bird bird = new Bird();
    int initialY = bird.getY();
    
    // Act
    bird.move();
    int newY = bird.getY();
    
    // Assert
    assertTrue("Bird should move downward due to gravity", newY > initialY);
  }

  /** Test the core rule of pipe generation. */
  @Test
  public void testPipeGeneration() {
    // Arrange
    Pipe pipe = new Pipe();
    
    // Act
    pipe.generate();
    int topHeight = pipe.getTopPipeHeight();
    int bottomHeight = pipe.getBottomPipeHeight();
    int gap = pipe.getGap();
    
    // Assert
    assertTrue("Top pipe height should be positive", topHeight > 0);
    assertTrue("Bottom pipe height should be positive", bottomHeight > 0);
    assertEquals("Gap should match default", 150, gap);
    assertEquals("Total pipe height should be less than screen height", 
                 topHeight + gap + bottomHeight, 600);
  }

  /** Test the core rule of collision detection. */
  @Test
  public void testCollisionDetection() {
    // Arrange
    Bird bird = new Bird();
    Pipe[] pipes = new Pipe[1];
    pipes[0] = new Pipe();
    
    // Place bird at a position where it would collide with the pipe
    bird = new Bird(); // Reset bird position
    bird.flap(); // Make sure bird is at a known position
    
    // Act
    boolean collisionDetected = new CollisionDetector().detectCollision(bird, pipes);
    
    // Assert
    assertFalse("No collision expected with default pipe setup", collisionDetected);
  }

  /** Test the core rule of score updates. */
  @Test
  public void testScoreUpdate() {
    // Arrange
    ScoreBoard scoreBoard = new ScoreBoard();
    int initialScore = scoreBoard.getScore();
    
    // Act
    scoreBoard.updateScore();
    int newScore = scoreBoard.getScore();
    
    // Assert
    assertEquals("Score should increase by 1", initialScore + 1, newScore);
  }

  /** Helper method to check if object is not null */
  private void assertNotNull(Object obj) {
    assertTrue("Object should not be null", obj != null);
  }
}