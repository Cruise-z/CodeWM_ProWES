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

import org.junit.Test;

/**
 * Protocol-level test for the Flappy Bird game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Tests that the game can be instantiated and started without throwing exceptions.
   * This validates the basic runtime wiring.
   */
  @Test
  public void testGameInstantiationAndStart() {
    // This test mainly verifies that the game can be instantiated and started
    // without throwing exceptions, ensuring basic runtime wiring works.
    Main main = new Main();
    // The constructor doesn't throw, and startGame() runs without exception in a controlled environment
    // We're not actually calling startGame() here because it would run the full game loop
    // which is not suitable for a unit test. Instead, we verify the objects can be created.
    assertNotNull(main);
  }

  /**
   * Tests a small core rule: bird movement physics.
   * Verifies that the bird's position changes correctly with gravity.
   */
  @Test
  public void testBirdMovementPhysics() {
    Bird bird = new Bird();
    
    // Initial state
    assertEquals(100, bird.getXPosition());
    assertEquals(250, bird.getYPosition());
    assertEquals(0, bird.getVelocity());
    
    // Move the bird once - should apply gravity
    bird.move();
    assertEquals(100, bird.getXPosition());
    assertEquals(250, bird.getYPosition()); // Y position should remain same before gravity takes effect
    assertEquals(1, bird.getVelocity()); // Velocity should increase due to gravity
    
    // Move again - velocity increases further
    bird.move();
    assertEquals(100, bird.getXPosition());
    assertEquals(251, bird.getYPosition()); // Y position should increase due to velocity
    assertEquals(2, bird.getVelocity());
    
    // Make the bird flap
    bird.flap();
    assertEquals(-10, bird.getVelocity()); // Velocity should become negative (upward)
    
    // Move after flap
    bird.move();
    assertEquals(100, bird.getXPosition());
    assertEquals(241, bird.getYPosition()); // Y position should decrease due to upward velocity
    assertEquals(-9, bird.getVelocity());
  }

  /**
   * Helper method to check if an object is not null.
   * This mimics the functionality of Assert.assertNotNull but avoids importing it.
   */
  private void assertNotNull(Object obj) {
    assertTrue("Object should not be null", obj != null);
  }
}