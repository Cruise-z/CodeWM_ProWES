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
 * Map represents the game map and handles collision detection for the snake.
 */
public class Map {
  private static final int BOARD_WIDTH = 600;
  private static final int BOARD_HEIGHT = 600;
  private static final int UNIT_SIZE = 25;

  /**
   * Checks for collisions between the snake and the boundaries of the game map.
   *
   * @param snake The snake object to check for collisions
   * @return true if collision detected, false otherwise
   */
  public boolean checkCollision(Snake snake) {
    int headX = snake.getHeadX();
    int headY = snake.getHeadY();
    
    // Check boundary collisions
    if (headX < 0 || headX >= BOARD_WIDTH || headY < 0 || headY >= BOARD_HEIGHT) {
      return true;
    }
    
    // Check self collision (skip the head when checking)
    for (int i = 1; i < snake.getLength(); i++) {
      if (headX == snake.getX(i) && headY == snake.getY(i)) {
        return true;
      }
    }
    
    return false;
  }
}