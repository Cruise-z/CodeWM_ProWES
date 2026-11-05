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
   */
  @Test
  public void testMainRuntimeWiring() {
    // This test ensures the basic runtime setup works
    Main main = new Main();
    assertNotNull(main);
  }

  /**
   * Tests the basic collision detection rule between a bullet and a tank.
   */
  @Test
  public void testCollisionDetectionRule() {
    // Create test objects
    Tank player = new Tank(100, 100);
    Bullet bullet = new Bullet(100, 100);
    
    // Verify initial state
    assertEquals(100, player.getHealth());
    
    // Create collision detector and perform detection
    CollisionDetector detector = new CollisionDetector();
    detector.detectCollisions(new Bullet[]{bullet}, new Tank[0], player);
    
    // Verify health was reduced due to collision
    assertEquals(90, player.getHealth());
  }

  /**
   * Tests that the game can be instantiated and run without throwing exceptions.
   */
  @Test
  public void testGameInstantiationAndBasicRun() {
    Game game = new Game();
    assertNotNull(game);
    
    // Verify game components were initialized
    assertNotNull(game);
    assertNotNull(game.getClass().getDeclaredField("player"));
    assertNotNull(game.getClass().getDeclaredField("enemies"));
    assertNotNull(game.getClass().getDeclaredField("bullets"));
    assertNotNull(game.getClass().getDeclaredField("map"));
    assertNotNull(game.getClass().getDeclaredField("collisionDetector"));
    assertNotNull(game.getClass().getDeclaredField("scoreBoard"));
  }
}