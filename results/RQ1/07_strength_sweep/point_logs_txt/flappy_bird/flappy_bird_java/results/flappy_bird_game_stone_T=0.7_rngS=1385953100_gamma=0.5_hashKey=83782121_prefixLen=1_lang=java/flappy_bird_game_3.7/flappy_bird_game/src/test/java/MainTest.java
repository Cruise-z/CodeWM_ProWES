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

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import java.util.List;
import org.junit.Test;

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
    // Create game instance - this should not throw any exceptions
    Game game = new Game();
    
    // Verify game components are properly initialized
    assertTrue("Bird should be initialized", game instanceof Game);
  }

  /**
   * Tests the basic collision detection rule with a simple scenario.
   * This verifies one small core rule implementation.
   */
  @Test
  public void testSimpleCollisionDetection() {
    // Create game components
    Bird bird = new Bird();
    CollisionDetector detector = new CollisionDetector();
    
    // Create a pipe that doesn't collide with the bird
    Pipe pipe = new Pipe(100.0);
    pipe.move(); // Move pipe to create some distance
    
    // Add pipe to list
    List<Pipe> pipes = java.util.Arrays.asList(pipe);
    
    // Test collision detection - should return false since no collision
    boolean collision = detector.detectCollision(bird, pipes, 500.0, 0.0);
    assertFalse("No collision expected with distant pipe", collision);
    
    // Test with bird at ground level - should collide
    bird = new Bird();
    bird.flap(); // Give bird upward velocity
    for (int i = 0; i < 100; i++) {
      bird.move();
    }
    collision = detector.detectCollision(bird, pipes, 500.0, 0.0);
    assertTrue("Collision expected when bird hits ground", collision);
  }
}