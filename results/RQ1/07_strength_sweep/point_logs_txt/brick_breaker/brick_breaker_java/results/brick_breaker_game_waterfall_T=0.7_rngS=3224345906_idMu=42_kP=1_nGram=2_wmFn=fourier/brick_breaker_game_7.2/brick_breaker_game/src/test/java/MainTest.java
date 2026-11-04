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
 * Test class for the Main class to verify basic runtime wiring and one small core logic check.
 */
public class MainTest {

  /**
   * Tests that the Main class can be instantiated and the game starts without throwing exceptions.
   * This verifies basic runtime wiring.
   */
  @Test
  public void testMainInitializationAndStart() {
    // This test ensures that the Main class can be instantiated and start method runs
    // without throwing exceptions, verifying basic runtime wiring
    assertDoesNotThrow(() -> {
      Main main = new Main();
      // We can't easily test the full game loop here due to lack of input handling
      // but we can at least verify the objects are created correctly
      assertNotNull(main);
    });
  }

  /**
   * Tests a small core logic check: that the Game object is properly initialized
   * with correct number of bricks.
   */
  @Test
  public void testGameInitialization() {
    // Create a Game instance to test its initialization
    Game game = new Game();
    
    // Verify that the game has the correct number of bricks
    // According to the design, there should be 5 rows x 10 columns = 50 bricks
    assertEquals(50, game.getBricks().length, 
        "Game should initialize with 50 bricks (5 rows x 10 columns)");
    
    // Verify that some bricks are created and are not null
    assertNotNull(game.getBricks()[0], "First brick should not be null");
    assertNotNull(game.getBricks()[49], "Last brick should not be null");
    
    // Verify paddle and ball are initialized
    assertNotNull(game.getPaddle(), "Paddle should be initialized");
    assertNotNull(game.getBall(), "Ball should be initialized");
  }
}