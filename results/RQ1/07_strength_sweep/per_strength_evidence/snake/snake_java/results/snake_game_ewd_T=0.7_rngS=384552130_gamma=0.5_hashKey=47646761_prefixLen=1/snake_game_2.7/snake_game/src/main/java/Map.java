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
   * Check if the snake collides with the boundaries or itself.
   *
   * @param snake The snake instance to check for collisions
   * @return true if collision occurs, false otherwise
   */
  public boolean checkCollision(Snake snake) {
    Point head = snake.getHead();
    
    // Check boundary collision
    if (head.x < 0 || head.x >= BOARD_WIDTH || head.y < 0 || head.y >= BOARD_HEIGHT) {
      return true;
    }
    
    // Check self collision (skip the head)
    for (int i = 1; i < snake.getBody().size(); i++) {
      if (head.equals(snake.getBody().get(i))) {
        return true;
      }
    }
    
    return false;
  }
}