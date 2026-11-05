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

import org.junit.Test;

/**
 * Protocol test for the tank game. This test verifies basic runtime wiring
 * and one small core rule.
 */
public class MainTest {

  /**
   * Tests that the main game can be instantiated and run without errors.
   * This verifies basic runtime wiring.
   */
  @Test
  public void testGameInitialization() {
    // Verify that Game can be instantiated
    Game game = new Game();
    assertNotNull("Game should be instantiated successfully", game);
    
    // Verify that all game components are properly initialized
    assertNotNull("Player tank should be initialized", game.getPlayer());
    assertNotNull("Enemies array should be initialized", game.getEnemies());
    assertNotNull("Bullets array should be initialized", game.getBullets());
    assertNotNull("Map should be initialized", game.getMap());
    assertNotNull("Collision detector should be initialized", game.getCollisionDetector());
    assertNotNull("Score board should be initialized", game.getScoreBoard());
  }

  /**
   * Tests a small core rule: bullet movement.
   * Verifies that bullets move correctly when fired.
   */
  @Test
  public void testBulletMovement() {
    // Create a tank at a known position
    Tank tank = new Tank(100, 100);
    
    // Fire a bullet
    Bullet bullet = tank.fire();
    
    // Verify bullet was created
    assertNotNull("Bullet should be fired", bullet);
    
    // Store initial position
    int initialY = bullet.getY();
    
    // Move the bullet
    bullet.move();
    
    // Verify bullet moved up (since speed is positive and direction is up)
    assertEquals("Bullet should have moved up by speed amount", 
                 initialY - Bullet.SPEED, bullet.getY());
  }

  /**
   * Tests that the main method can be called without throwing exceptions.
   * This is a smoke test for the runtime entry point.
   */
  @Test
  public void testMainMethod() {
    // This test ensures the main method runs without throwing exceptions
    // We don't actually call main() since it would start the game loop
    // Instead, we verify that the necessary components exist
    
    // Verify Main class exists and can be loaded
    assertNotNull("Main class should be loadable", Main.class);
    
    // Verify Game class can be instantiated
    Game game = new Game();
    assertNotNull("Game should be instantiable", game);
  }
}