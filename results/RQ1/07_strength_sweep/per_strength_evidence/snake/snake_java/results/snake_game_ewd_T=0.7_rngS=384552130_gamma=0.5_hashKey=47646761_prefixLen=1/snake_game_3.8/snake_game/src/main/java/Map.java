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

/**
 * Map entity that handles game map boundaries and collision detection.
 */
public class Map {
  private static final int BOARD_WIDTH = 600;
  private static final int BOARD_HEIGHT = 600;
  private static final int UNIT_SIZE = 25;

  /**
   * Default constructor for Map class.
   */
  public Map() {
    // Map initialization if needed
  }

  /**
   * Check for collisions between snake and map boundaries.
   *
   * @param snake the snake object to check for collisions
   * @return true if collision detected, false otherwise
   */
  public boolean checkCollision(Snake snake) {
    // Check if head touches borders
    if (snake.getX()[0] < 0 || 
        snake.getX()[0] >= BOARD_WIDTH || 
        snake.getY()[0] < 0 || 
        snake.getY()[0] >= BOARD_HEIGHT) {
      return true;
    }
    
    // Check if head collides with body
    for (int i = snake.getLength(); i > 0; i--) {
      if ((snake.getX()[0] == snake.getX()[i]) && (snake.getY()[0] == snake.getY()[i])) {
        return true;
      }
    }
    
    return false;
  }

  /**
   * Get the width of the game board.
   *
   * @return board width
   */
  public int getWidth() {
    return BOARD_WIDTH;
  }

  /**
   * Get the height of the game board.
   *
   * @return board height
   */
  public int getHeight() {
    return BOARD_HEIGHT;
  }
}