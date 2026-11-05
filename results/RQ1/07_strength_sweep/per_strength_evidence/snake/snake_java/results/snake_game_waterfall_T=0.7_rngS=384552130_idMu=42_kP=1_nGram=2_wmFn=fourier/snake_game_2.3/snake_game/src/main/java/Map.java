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
 * Map entity that handles game boundaries and collision detection.
 */
public class Map {
  private static final int BOARD_WIDTH = 600;
  private static final int BOARD_HEIGHT = 600;
  private static final int UNIT_SIZE = 25;

  /**
   * Checks if the snake has collided with the boundaries of the map.
   *
   * @param snake the snake object to check for collisions
   * @return true if collision with boundaries occurs, false otherwise
   */
  public boolean checkCollision(Snake snake) {
    // Check if snake head hits the borders
    if (snake.getX() < 0 || snake.getX() >= BOARD_WIDTH || 
        snake.getY() < 0 || snake.getY() >= BOARD_HEIGHT) {
      return true;
    }
    
    // Check if snake head collides with its own body
    for (int i = 1; i < snake.getLength(); i++) {
      if (snake.getX() == snake.getX(i) && snake.getY() == snake.getY(i)) {
        return true;
      }
    }
    
    return false;
  }

  /**
   * Checks if the given coordinates are out of bounds of the map.
   *
   * @param x the x coordinate to check
   * @param y the y coordinate to check
   * @return true if the coordinates are out of bounds, false otherwise
   */
  public boolean isOutOfBounds(int x, int y) {
    return x < 0 || x >= BOARD_WIDTH || y < 0 || y >= BOARD_HEIGHT;
  }
}