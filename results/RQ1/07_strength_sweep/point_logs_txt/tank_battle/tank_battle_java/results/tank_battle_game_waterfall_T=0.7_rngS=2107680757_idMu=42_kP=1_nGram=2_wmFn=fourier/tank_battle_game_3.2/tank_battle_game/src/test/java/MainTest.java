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
   * Tests that the main entry point can be called without exception.
   * This ensures basic runtime wiring works.
   */
  @Test
  public void testMainEntry() {
    // This test simply ensures Main can be instantiated and run without throwing exceptions
    // In a real scenario, we might want to capture system output or use a more sophisticated test
    assertDoesNotThrow(() -> {
      Main.main(new String[]{});
    });
  }

  /**
   * Tests basic functionality of the Game class including initialization and simple operations.
   * This covers the core rule of tank movement and bullet firing.
   */
  @Test
  public void testGameBasics() {
    // Create a new game instance
    Game game = new Game();
    
    // Verify initial state
    assertNotNull(game.getPlayer());
    assertNotNull(game.getEnemies());
    assertNotNull(game.getBullets());
    assertNotNull(game.getMap());
    assertNotNull(game.getCollisionDetector());
    assertNotNull(game.getScoreBoard());
    
    // Test that player can move and fire
    Tank player = game.getPlayer();
    int initialX = player.getX();
    int initialY = player.getY();
    
    // Move player
    player.move('R');
    assertEquals(initialX + 5, player.getX());
    assertEquals(initialY, player.getY());
    
    // Fire a bullet
    Bullet bullet = player.fire();
    assertNotNull(bullet);
    assertEquals(initialX, bullet.getX());
    assertEquals(initialY, bullet.getY());
    
    // Verify bullet moves correctly
    bullet.move();
    assertEquals(initialY - 10, bullet.getY());
  }
}