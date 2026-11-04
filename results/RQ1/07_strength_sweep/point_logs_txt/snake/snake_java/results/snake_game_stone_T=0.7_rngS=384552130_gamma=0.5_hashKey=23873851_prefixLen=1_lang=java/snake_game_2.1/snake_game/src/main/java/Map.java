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
 * Map represents the game map, handling boundaries and collision detection.
 */
public class Map {
  private final int width;
  private final int height;
  private final int unitSize;

  /**
   * Constructor initializes the game map with specified dimensions.
   *
   * @param width the width of the game map
   * @param height the height of the game map
   * @param unitSize the size of each unit in the game grid
   */
  public Map(int width, int height, int unitSize) {
    this.width = width;
    this.height = height;
    this.unitSize = unitSize;
  }

  /**
   * Checks if the snake has collided with the boundaries of the map.
   *
   * @param snake the snake object to check for collisions
   * @return true if the snake has collided with the boundary, false otherwise
   */
  public boolean checkCollision(Snake snake) {
    Point head = snake.getHead();
    
    // Check if head is outside the boundaries
    if (head.x < 0 || head.x >= width || head.y < 0 || head.y >= height) {
      return true;
    }
    
    // Check if snake collides with itself
    return snake.checkSelfCollision();
  }

  /**
   * Gets the width of the game map.
   *
   * @return the width of the map
   */
  public int getWidth() {
    return width;
  }

  /**
   * Gets the height of the game map.
   *
   * @return the height of the map
   */
  public int getHeight() {
    return height;
  }

  /**
   * Gets the unit size of the game map.
   *
   * @return the unit size
   */
  public int getUnitSize() {
    return unitSize;
  }
}