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
 * Map represents the game map, handling collision detection with boundaries.
 */
public class Map {
  private static final int BOARD_WIDTH = 600;
  private static final int BOARD_HEIGHT = 600;
  private static final int UNIT_SIZE = 25;

  /**
   * Checks if a given point collides with the map boundaries.
   *
   * @param point The point to check for collision
   * @param boardWidth The width of the game board
   * @param boardHeight The height of the game board
   * @return true if the point collides with the boundary, false otherwise
   */
  public boolean checkCollision(Point point, int boardWidth, int boardHeight) {
    // Check if point is outside the board boundaries
    return point.x < 0 || point.x >= boardWidth || point.y < 0 || point.y >= boardHeight;
  }

  /**
   * Checks if a given point collides with the map boundaries using default board dimensions.
   *
   * @param point The point to check for collision
   * @return true if the point collides with the boundary, false otherwise
   */
  public boolean checkCollision(Point point) {
    return checkCollision(point, BOARD_WIDTH, BOARD_HEIGHT);
  }
}