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
 * Tests basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Test that the game can be instantiated and started without exceptions.
   * This verifies basic runtime wiring.
   */
  @Test
  public void testGameInitializationAndStart() {
    // Create a new game instance - this should not throw any exceptions
    Game game = new Game();
    
    // Verify that all components are properly initialized
    assertNotNull(game);
    
    // Verify that the bird component is properly initialized
    Bird bird = getPrivateField(game, "bird");
    assertNotNull(bird);
    
    // Verify that the pipe component is properly initialized
    Pipe pipe = getPrivateField(game, "pipe");
    assertNotNull(pipe);
    
    // Verify that the collision detector component is properly initialized
    CollisionDetector collisionDetector = getPrivateField(game, "collisionDetector");
    assertNotNull(collisionDetector);
    
    // Verify that the score board component is properly initialized
    ScoreBoard scoreBoard = getPrivateField(game, "scoreBoard");
    assertNotNull(scoreBoard);
  }

  /**
   * Test the core collision detection rule.
   * This tests one small core rule to ensure correctness.
   */
  @Test
  public void testCollisionDetection() {
    // Create instances of game components
    Bird bird = new Bird();
    Pipe pipe = new Pipe();
    CollisionDetector collisionDetector = new CollisionDetector();
    
    // Test case 1: No collision - bird is above the top pipe
    bird = new Bird();
    bird.move(); // Move bird to a position above the pipe
    pipe = new Pipe();
    pipe.generate(); // Generate a new pipe
    
    // Set bird position to be above the top pipe
    setPrivateField(bird, "yPosition", 100);
    
    // Set pipe position to be below the bird
    setPrivateField(pipe, "xPosition", 100);
    setPrivateField(pipe, "topPipeHeight", 150);
    setPrivateField(pipe, "bottomPipeHeight", 300);
    
    assertFalse("No collision expected when bird is above top pipe",
        collisionDetector.detectCollision(bird, pipe));
    
    // Test case 2: Collision - bird hits the top pipe
    bird = new Bird();
    bird.move();
    pipe = new Pipe();
    pipe.generate();
    
    // Position bird to collide with top pipe
    setPrivateField(bird, "yPosition", 100);
    setPrivateField(bird, "xPosition", 100);
    setPrivateField(pipe, "xPosition", 100);
    setPrivateField(pipe, "topPipeHeight", 150);
    
    assertTrue("Collision expected when bird hits top pipe",
        collisionDetector.detectCollision(bird, pipe));
    
    // Test case 3: Collision - bird hits the bottom pipe
    bird = new Bird();
    bird.move();
    pipe = new Pipe();
    pipe.generate();
    
    // Position bird to collide with bottom pipe
    setPrivateField(bird, "yPosition", 400);
    setPrivateField(bird, "xPosition", 100);
    setPrivateField(pipe, "xPosition", 100);
    setPrivateField(pipe, "bottomPipeHeight", 150);
    
    assertTrue("Collision expected when bird hits bottom pipe",
        collisionDetector.detectCollision(bird, pipe));
  }

  /**
   * Helper method to access private fields for testing.
   * Note: This is a simplified version for testing purposes.
   */
  private Object getPrivateField(Object obj, String fieldName) {
    try {
      java.lang.reflect.Field field = obj.getClass().getDeclaredField(fieldName);
      field.setAccessible(true);
      return field.get(obj);
    } catch (Exception e) {
      throw new RuntimeException("Failed to access private field: " + fieldName, e);
    }
  }

  /**
   * Helper method to set private fields for testing.
   * Note: This is a simplified version for testing purposes.
   */
  private void setPrivateField(Object obj, String fieldName, Object value) {
    try {
      java.lang.reflect.Field field = obj.getClass().getDeclaredField(fieldName);
      field.setAccessible(true);
      field.set(obj, value);
    } catch (Exception e) {
      throw new RuntimeException("Failed to set private field: " + fieldName, e);
    }
  }
  
  /**
   * Helper method to assert non-null objects.
   */
  private void assertNotNull(Object obj) {
    assertTrue("Object should not be null", obj != null);
  }
}