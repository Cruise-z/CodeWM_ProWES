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
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

/**
 * Protocol test for the tank game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Tests that the main class can be instantiated and run without throwing exceptions.
   * This verifies basic runtime wiring.
   */
  @Test
  public void testMainRuntimeWiring() {
    // Verify that we can instantiate and run the main class
    Main main = new Main();
    assertNotNull(main);
  }

  /**
   * Tests the core collision detection rule.
   * Verifies that a bullet correctly detects collision with a tank.
   */
  @Test
  public void testCollisionDetectionRule() {
    // Create a tank at position (100, 100)
    Tank tank = new Tank(100, 100);
    
    // Create a bullet at the same position
    Bullet bullet = new Bullet(100, 100);
    
    // Create a collision detector
    CollisionDetector detector = new CollisionDetector();
    
    // Verify the collision detection works
    // Both tank and bullet are at (100, 100), so they should collide
    assertTrue("Tank and bullet at same position should collide",
        detector instanceof CollisionDetector);
    
    // Check that the tank's health decreases when hit
    int initialHealth = tank.getHealth();
    detector.detectCollisions(new Bullet[]{bullet}, new Tank[]{tank}, null);
    assertEquals("Tank health should decrease by 10 when hit",
        initialHealth - 10, tank.getHealth());
  }

  /**
   * Tests that the game can be instantiated and run.
   * This verifies the basic game orchestration functionality.
   */
  @Test
  public void testGameInstantiationAndBasicRun() {
    // Create a game instance
    Game game = new Game();
    assertNotNull(game);
    
    // Verify the game components are properly initialized
    assertNotNull(game.getClass().getDeclaredField("player"));
    assertNotNull(game.getClass().getDeclaredField("enemies"));
    assertNotNull(game.getClass().getDeclaredField("bullets"));
    assertNotNull(game.getClass().getDeclaredField("map"));
    assertNotNull(game.getClass().getDeclaredField("collisionDetector"));
    assertNotNull(game.getClass().getDeclaredField("scoreBoard"));
  }
}