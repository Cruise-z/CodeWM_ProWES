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
   * Check if a point collides with the boundaries of the map.
   *
   * @param point The point to check for collision
   * @param width The width of the game board
   * @param height The height of the game board
   * @return true if no collision, false otherwise
   */
  public boolean checkCollision(Point point, int width, int height) {
    // Check if point is within the board boundaries
    return point.x >= 0 && point.x < width && point.y >= 0 && point.y < height;
  }

  /**
   * Get the width of the game board.
   *
   * @return Width of the game board
   */
  public int getWidth() {
    return BOARD_WIDTH;
  }

  /**
   * Get the height of the game board.
   *
   * @return Height of the game board
   */
  public int getHeight() {
    return BOARD_HEIGHT;
  }
}