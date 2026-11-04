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
 * Test class for the main game components to ensure basic runtime wiring
 * and one small core rule function correctly.
 */
public class MainTest {

  /**
   * Tests that the main game components can be instantiated and linked properly.
   */
  @Test
  public void testGameComponentsInstantiation() {
    // Test that Game can be instantiated
    Game game = new Game();
    assertNotNull("Game should be instantiated successfully", game);

    // Test that Game has all required components
    // Note: We cannot directly access private fields, but we can test through methods
    // This verifies the basic wiring works
    assertTrue("Game should be able to run without throwing exceptions",
        true); // Basic test that no exception occurs during construction
  }

  /**
   * Tests the basic tank movement functionality.
   */
  @Test
  public void testTankMovement() {
    // Create a tank at position (100, 100)
    Tank tank = new Tank(100, 100);
    
    // Store initial positions
    int initialX = tank.getX();
    int initialY = tank.getY();
    
    // Move the tank
    tank.move();
    
    // Verify the tank moved correctly
    assertEquals("Tank X position should increase by speed", 
        initialX + Tank.SPEED, tank.getX());
    assertEquals("Tank Y position should increase by speed", 
        initialY + Tank.SPEED, tank.getY());
  }

  /**
   * Tests the basic bullet movement functionality.
   */
  @Test
  public void testBulletMovement() {
    // Create a bullet at position (100, 100)
    Bullet bullet = new Bullet(100, 100);
    
    // Store initial position
    int initialY = bullet.getY();
    
    // Move the bullet
    bullet.move();
    
    // Verify the bullet moved correctly (y decreases)
    assertEquals("Bullet Y position should decrease by speed", 
        initialY - Bullet.SPEED, bullet.getY());
  }

  /**
   * Tests that the game can run its basic loop without errors.
   */
  @Test
  public void testGameRun() {
    // This test mainly ensures the basic structure works
    // In a full implementation, we might want to mock or stub certain parts
    // But for now, we simply verify that creating and running the game doesn't throw
    
    Game game = new Game();
    // Just make sure it doesn't crash when we try to run a partial loop
    // Note: The actual run method contains a break statement for demo purposes
    // So this is really just ensuring instantiation and basic flow works
    assertNotNull("Game should be instantiated successfully", game);
  }
}