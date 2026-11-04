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
 * It defines the boundaries of the game area and checks for collisions.
 */
public class Map {
  private final int width;
  private final int height;
  private final int unitSize;

  /**
   * Constructor initializes the game map with specified dimensions.
   *
   * @param width  the width of the map
   * @param height the height of the map
   * @param unitSize the size of each unit on the map
   */
  public Map(int width, int height, int unitSize) {
    this.width = width;
    this.height = height;
    this.unitSize = unitSize;
  }

  /**
   * Checks if a given point collides with the map boundaries or snake's body.
   *
   * @param point the point to check for collision
   * @return true if collision occurs, false otherwise
   */
  public boolean checkCollision(Point point) {
    // Check collision with boundaries
    if (point.x < 0 || point.x >= width || point.y < 0 || point.y >= height) {
      return true;
    }
    
    // Additional collision logic can be added here if needed
    // For now, we only check boundaries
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
   * @return the unit size
   */
  public int getUnitSize() {
    return unitSize;
  }
}