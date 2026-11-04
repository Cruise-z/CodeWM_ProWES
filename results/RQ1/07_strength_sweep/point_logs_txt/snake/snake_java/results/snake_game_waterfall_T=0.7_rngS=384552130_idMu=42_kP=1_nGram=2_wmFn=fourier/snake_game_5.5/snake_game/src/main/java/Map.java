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

import java.awt.*;

/**
 * Map represents the game map and handles collision detection.
 */
public class Map {
  private static final int BOARD_WIDTH = 600;
  private static final int BOARD_HEIGHT = 600;
  private static final int UNIT_SIZE = 25;

  /**
   * Checks for collisions between the snake and the map boundaries or itself.
   *
   * @param snake the snake object to check for collisions
   * @return true if collision detected, false otherwise
   */
  public boolean checkCollision(Snake snake) {
    // Get the snake's head position
    int headX = snake.getHeadX();
    int headY = snake.getHeadY();
    
    // Check if snake hits the boundaries
    if (headX < 0 || headX >= BOARD_WIDTH || headY < 0 || headY >= BOARD_HEIGHT) {
      return true;
    }
    
    // Check if snake collides with itself
    // Start from index 1 to avoid checking head against itself
    for (int i = 1; i < snake.getBody().size(); i++) {
      Point segment = snake.getBody().get(i);
      if (segment.x == headX && segment.y == headY) {
        return true;
      }
    }
    
    return false;
  }
  
  /**
   * Gets the width of the game board.
   *
   * @return the width of the game board
   */
  public int getWidth() {
    return BOARD_WIDTH;
  }
  
  /**
   * Gets the height of the game board.
   *
   * @return the height of the game board
   */
  public int getHeight() {
    return BOARD_HEIGHT;
  }
}