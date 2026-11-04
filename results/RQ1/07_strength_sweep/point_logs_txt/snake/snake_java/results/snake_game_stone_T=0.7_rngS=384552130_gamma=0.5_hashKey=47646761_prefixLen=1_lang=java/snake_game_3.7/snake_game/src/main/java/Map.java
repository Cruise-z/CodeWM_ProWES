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
   * Checks if the snake has collided with the boundaries of the map.
   *
   * @param snake The snake object to check for collisions
   * @return true if snake collides with map boundaries, false otherwise
   */
  public boolean checkCollision(Snake snake) {
    Point head = snake.getHead();
    
    // Check boundary collisions
    if (head.x < 0 || head.x >= BOARD_WIDTH || head.y < 0 || head.y >= BOARD_HEIGHT) {
      return true;
    }
    
    // Check self-collision
    return snake.checkSelfCollision();
  }

  /**
   * Checks if a given point is within the boundaries of the map.
   *
   * @param point The point to check
   * @return true if point is within map boundaries, false otherwise
   */
  public boolean isWithinBounds(Point point) {
    return point.x >= 0 && point.x < BOARD_WIDTH && point.y >= 0 && point.y < BOARD_HEIGHT;
  }

  /**
   * Gets the width of the game board.
   *
   * @return Width of the game board
   */
  public int getWidth() {
    return BOARD_WIDTH;
  }

  /**
   * Gets the height of the game board.
   *
   * @return Height of the game board
   */
  public int getHeight() {
    return BOARD_HEIGHT;
  }
}