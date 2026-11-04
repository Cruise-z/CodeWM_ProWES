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
   * @param width  The width of the game map
   * @param height The height of the game map
   * @param unitSize The size of each unit in the game grid
   */
  public Map(int width, int height, int unitSize) {
    this.width = width;
    this.height = height;
    this.unitSize = unitSize;
  }

  /**
   * Checks if a given position collides with the map boundaries.
   *
   * @param x The x-coordinate to check
   * @param y The y-coordinate to check
   * @return true if the position collides with the map boundaries, false otherwise
   */
  public boolean checkCollision(int x, int y) {
    return x < 0 || x >= width || y < 0 || y >= height;
  }
}