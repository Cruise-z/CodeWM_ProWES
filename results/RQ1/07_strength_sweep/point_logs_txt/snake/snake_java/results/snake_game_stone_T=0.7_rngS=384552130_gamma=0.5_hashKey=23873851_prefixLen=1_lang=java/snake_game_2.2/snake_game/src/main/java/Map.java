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
  private static final int UNIT_SIZE = 25;
  private final int width;
  private final int height;

  /**
   * Constructor initializes the map with specified dimensions.
   *
   * @param width  the width of the map
   * @param height the height of the map
   * @param unitSize the size of each unit on the map
   */
  public Map(int width, int height, int unitSize) {
    this.width = width;
    this.height = height;
    // Note: unitSize parameter is accepted but not used directly in this implementation
    // as UNIT_SIZE is defined as a constant. This maintains compatibility with existing
    // code that uses the constant.
  }

  /**
   * Checks if a given position is within the bounds of the map.
   *
   * @param x the x coordinate to check
   * @param y the y coordinate to check
   * @return true if the position is within the map boundaries, false otherwise
   */
  public boolean isInBounds(int x, int y) {
    return x >= 0 && x < width && y >= 0 && y < height;
  }

  /**
   * Checks if the snake has collided with the map boundaries or itself.
   *
   * @param snake the snake to check for collisions
   * @return true if a collision occurred, false otherwise
   */
  public boolean checkCollision(Snake snake) {
    Point head = snake.getHead();
    
    // Check boundary collision
    if (!isInBounds(head.x, head.y)) {
      return true;
    }
    
    // Check self collision
    return snake.collidesWithSelf();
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
}