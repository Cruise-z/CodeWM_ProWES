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

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Protocol-level test for the tank game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Tests that the game can be instantiated and run without throwing exceptions.
   * This verifies basic runtime wiring.
   */
  @Test
  public void testGameInitializationAndBasicRun() {
    // Create game instance - this should not throw any exceptions
    Game game = new Game();
    
    // Run the game once - this should not throw any exceptions
    assertDoesNotThrow(() -> game.run(), "Game.run() should not throw exceptions during basic execution");
  }

  /**
   * Tests a small core rule: collision detection between tank and map boundary.
   * This verifies the collision detection logic works for a simple case.
   */
  @Test
  public void testTankBoundaryCollisionDetection() {
    // Create a tank positioned at the map boundary
    Tank tank = new Tank(0, 0);
    Map map = new Map();
    CollisionDetector detector = new CollisionDetector();
    
    // Store initial health
    int initialHealth = tank.getHealth();
    
    // Simulate collision with boundary
    detector.detectCollisions(tank, new Tank[0], new Bullet[0], map);
    
    // Health should decrease due to boundary collision
    assertEquals(initialHealth - 10, tank.getHealth(), 
        "Tank health should decrease by 10 when hitting map boundary");
  }

  /**
   * Tests that the main entry point can be executed successfully.
   * This ensures the runtime entry point works correctly.
   */
  @Test
  public void testMainEntryPoint() {
    // This test mainly verifies that Main.main() doesn't throw exceptions
    // when called with no arguments
    assertDoesNotThrow(() -> {
      Main.main(new String[0]);
    }, "Main.main() should not throw exceptions with empty arguments");
  }
}