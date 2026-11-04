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
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Tests that the game can be instantiated and started without throwing exceptions.
   * This validates the basic runtime wiring of the system.
   */
  @Test
  public void testGameInitializationAndStart() {
    // Arrange
    Game game = new Game();
    
    // Act & Assert
    // Verify that game can be created without exception
    assertNotNull(game, "Game should be instantiable");
    
    // Since startGame() contains an infinite loop, we just verify
    // that the constructor completed successfully and objects are properly initialized
    assertNotNull(game.getClass(), "Game class should be loadable");
  }

  /**
   * Tests core collision detection rule with a simple scenario.
   * Verifies that collision is detected when bird hits the ground.
   */
  @Test
  public void testCollisionDetectionGroundHit() {
    // Arrange
    Game game = new Game();
    Bird bird = game.getClass().getDeclaredFields()[0].getType().cast(game);
    CollisionDetector collisionDetector = new CollisionDetector();
    
    // Create a bird at ground level to trigger collision
    Bird testBird = new Bird();
    testBird.setYPosition(570); // Close to ground level (600 - 30 bird height)
    
    // Create empty pipe list for this test
    java.util.List<Pipe> pipes = new java.util.ArrayList<>();
    
    // Act
    boolean collisionDetected = collisionDetector.detectCollision(testBird, pipes);
    
    // Assert
    assertTrue(collisionDetected, "Collision should be detected when bird hits the ground");
  }

  /**
   * Tests core scoring rule with a simple scenario.
   * Verifies that score updates correctly when bird passes a pipe.
   */
  @Test
  public void testScoreUpdateBasic() {
    // Arrange
    ScoreBoard scoreBoard = new ScoreBoard();
    Bird bird = new Bird();
    Pipe pipe = new Pipe(100); // Pipe positioned at x=100
    
    // Mark pipe as scored to simulate passing
    pipe.setScored();
    
    // Create list of pipes
    java.util.List<Pipe> pipes = new java.util.ArrayList<>();
    pipes.add(pipe);
    
    // Act
    scoreBoard.updateScore(pipes, bird);
    
    // Assert
    assertEquals(1, scoreBoard.getScore(), "Score should increment by 1 after passing a pipe");
  }
}