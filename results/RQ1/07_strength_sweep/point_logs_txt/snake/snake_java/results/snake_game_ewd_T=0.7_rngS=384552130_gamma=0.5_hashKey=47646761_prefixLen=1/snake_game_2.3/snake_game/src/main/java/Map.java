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
 * It checks if the snake collides with the boundaries or itself.
 */
public class Map {
  private static final int BOARD_WIDTH = 600;
  private static final int BOARD_HEIGHT = 600;
  private static final int UNIT_SIZE = 25;

  /**
   * Constructor for Map class.
   * Initializes the game map.
   */
  public Map() {
    // Map initialization can be empty as it's primarily used for collision detection
  }

  /**
   * Checks if the snake has collided with the boundaries or itself.
   *
   * @param snake The snake object to check for collisions
   * @return true if collision occurred, false otherwise
   */
  public boolean checkCollision(Snake snake) {
    if (snake == null) {
      return false;
    }
    
    // Get the snake head position
    Point head = snake.getBody().get(0);
    
    // Check boundary collisions
    if (head.x < 0 || head.x >= BOARD_WIDTH || head.y < 0 || head.y >= BOARD_HEIGHT) {
      return true;
    }
    
    // Check self collision (skip the head)
    for (int i = 1; i < snake.getBody().size(); i++) {
      Point segment = snake.getBody().get(i);
      if (head.x == segment.x && head.y == segment.y) {
        return true;
      }
    }
    
    return false;
  }
}