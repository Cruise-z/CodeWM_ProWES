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
 * It defines the boundaries of the game area and checks if positions are valid.
 */
public class Map {
  private final int width;
  private final int height;
  private final int unitSize;

  /**
   * Constructor initializes the map with specified dimensions and unit size.
   *
   * @param width  Width of the map
   * @param height Height of the map
   * @param unitSize Size of each unit on the map
   */
  public Map(int width, int height, int unitSize) {
    this.width = width;
    this.height = height;
    this.unitSize = unitSize;
  }

  /**
   * Checks if a given point is within the valid boundaries of the map.
   *
   * @param point Point to check for validity
   * @return true if the point is within the map boundaries, false otherwise
   */
  public boolean isValidPosition(Point point) {
    return point.x >= 0 && point.x < width && point.y >= 0 && point.y < height;
  }

  /**
   * Gets the width of the map.
   *
   * @return Width of the map
   */
  public int getWidth() {
    return width;
  }

  /**
   * Gets the height of the map.
   *
   * @return Height of the map
   */
  public int getHeight() {
    return height;
  }

  /**
   * Gets the unit size of the map.
   *
   * @return Unit size of the map
   */
  public int getUnitSize() {
    return unitSize;
  }
}