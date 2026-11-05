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
 * Game map that handles boundary checking and collision detection.
 */
public class Map {
  private static final int BOARD_WIDTH = 600;
  private static final int BOARD_HEIGHT = 600;
  private static final int UNIT_SIZE = 25;

  /**
   * Check if a given position collides with map boundaries.
   *
   * @param x x-coordinate to check
   * @param y y-coordinate to check
   * @return true if collision with boundaries occurs, false otherwise
   */
  public boolean checkBoundaryCollision(int x, int y) {
    return x < 0 || x >= BOARD_WIDTH || y < 0 || y >= BOARD_HEIGHT;
  }

  /**
   * Check if snake head collides with any part of the snake body.
   *
   * @param snake The snake object to check against
   * @return true if collision with snake body occurs, false otherwise
   */
  public boolean checkBodyCollision(Snake snake) {
    int headX = snake.getX()[0];
    int headY = snake.getY()[0];
    
    // Check if head collides with any body segment
    for (int i = snake.getLength(); i > 0; i--) {
      if (headX == snake.getX()[i] && headY == snake.getY()[i]) {
        return true;
      }
    }
    
    return false;
  }
}