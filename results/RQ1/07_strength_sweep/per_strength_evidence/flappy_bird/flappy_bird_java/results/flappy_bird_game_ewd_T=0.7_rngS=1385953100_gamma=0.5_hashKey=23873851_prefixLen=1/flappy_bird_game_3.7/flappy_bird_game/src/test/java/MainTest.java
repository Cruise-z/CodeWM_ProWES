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

  /** Test the basic runtime wiring by ensuring the game can be instantiated. */
  @Test
  public void testGameInstantiation() {
    Game game = new Game();
    assertTrue("Game should be instantiable", game != null);
  }

  /** Test the basic bird movement functionality. */
  @Test
  public void testBirdMovement() {
    Bird bird = new Bird();
    int initialY = bird.getYPosition();
    bird.move();
    int newY = bird.getYPosition();
    assertTrue("Bird should move downward due to gravity", newY > initialY);
  }

  /** Test the basic pipe generation and movement. */
  @Test
  public void testPipeGenerationAndMovement() {
    Pipe pipe = new Pipe();
    int initialX = pipe.getXPosition();
    pipe.move();
    int newX = pipe.getXPosition();
    assertTrue("Pipe should move to the left", newX < initialX);
  }

  /** Test collision detection with ground. */
  @Test
  public void testGroundCollisionDetection() {
    Bird bird = new Bird();
    Pipe pipe = new Pipe();
    CollisionDetector detector = new CollisionDetector();
    
    // Position bird at ground level to trigger collision
    bird.setYPosition(400);
    
    boolean collision = detector.detectCollision(bird, pipe);
    assertTrue("Should detect collision with ground", collision);
  }

  /** Test collision detection with ceiling. */
  @Test
  public void testCeilingCollisionDetection() {
    Bird bird = new Bird();
    Pipe pipe = new Pipe();
    CollisionDetector detector = new CollisionDetector();
    
    // Position bird at ceiling level to trigger collision
    bird.setYPosition(0);
    
    boolean collision = detector.detectCollision(bird, pipe);
    assertTrue("Should detect collision with ceiling", collision);
  }

  /** Test score update functionality. */
  @Test
  public void testScoreUpdate() {
    ScoreBoard scoreBoard = new ScoreBoard();
    int initialScore = scoreBoard.getScore();
    scoreBoard.updateScore();
    int newScore = scoreBoard.getScore();
    assertEquals("Score should increase by 1", initialScore + 1, newScore);
  }
}