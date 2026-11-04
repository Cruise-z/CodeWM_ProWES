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
import java.util.List;

/**
 * Map represents the game map and handles collision detection.
 * It defines the boundaries of the game area and checks for collisions.
 */
public class Map {
  private static final int DEFAULT_WIDTH = 600;
  private static final int DEFAULT_HEIGHT = 600;
  private static final int DEFAULT_UNIT_SIZE = 25;
  
  private final int width;
  private final int height;
  private final int unitSize;

  /**
   * Constructor initializes the game map with specified dimensions.
   *
   * @param width the width of the map
   * @param height the height of the map
   * @param unitSize the size of each unit on the map
   */
  public Map(int width, int height, int unitSize) {
    this.width = width;
    this.height = height;
    this.unitSize = unitSize;
  }

  /**
   * Checks if a given point collides with the map boundaries.
   *
   * @param x the x coordinate to check
   * @param y the y coordinate to check
   * @return true if the point collides with boundaries, false otherwise
   */
  public boolean checkBoundaryCollision(int x, int y) {
    return x < 0 || x >= width || y < 0 || y >= height;
  }

  /**
   * Checks if a given point collides with any segment of the snake's body.
   *
   * @param x the x coordinate to check
   * @param y the y coordinate to check
   * @param snakeBody the snake's body segments
   * @return true if the point collides with snake body, false otherwise
   */
  public boolean checkSnakeCollision(int x, int y, List<Point> snakeBody) {
    for (Point segment : snakeBody) {
      if (segment.x == x && segment.y == y) {
        return true;
      }
    }
    return false;
  }

  /**
   * Checks if a given point collides with the snake's body (excluding the head).
   *
   * @param x the x coordinate to check
   * @param y the y coordinate to check
   * @param snakeBody the snake's body segments
   * @return true if the point collides with snake body (excluding head), false otherwise
   */
  public boolean checkBodyCollision(int x, int y, List<Point> snakeBody) {
    // Skip checking the head (index 0) as it's allowed to collide with itself
    for (int i = 1; i < snakeBody.size(); i++) {
      Point segment = snakeBody.get(i);
      if (segment.x == x && segment.y == y) {
        return true;
      }
    }
    return false;
  }

  /**
   * Gets the width of the map.
   *
   * @return the width of the map
   */
  public int getWidth() {
    return width;
  }

  /**
   * Gets the height of the map.
   *
   * @return the height of the map
   */
  public int getHeight() {
    return height;
  }

  /**
   * Gets the unit size of the map.
   *
   * @return the unit size of the map
   */
  public int getUnitSize() {
    return unitSize;
  }
}