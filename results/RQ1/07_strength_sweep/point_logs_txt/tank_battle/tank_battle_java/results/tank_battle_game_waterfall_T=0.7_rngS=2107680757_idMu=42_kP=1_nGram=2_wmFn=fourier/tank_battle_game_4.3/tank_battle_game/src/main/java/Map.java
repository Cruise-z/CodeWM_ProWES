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
 * Map class represents the game map boundaries.
 */
public class Map {
  private static final int DEFAULT_WIDTH = 800;
  private static final int DEFAULT_HEIGHT = 600;
  private int width;
  private int height;

  /**
   * Default constructor initializes map with default dimensions.
   */
  public Map() {
    this.width = DEFAULT_WIDTH;
    this.height = DEFAULT_HEIGHT;
  }

  /**
   * Constructor for Map with specified dimensions.
   *
   * @param width map width
   * @param height map height
   */
  public Map(int width, int height) {
    this.width = width;
    this.height = height;
  }

  /**
   * Gets the boundaries of the map as a rectangle.
   *
   * @return rectangle representing map boundaries
   */
  public Rectangle getBoundaries() {
    return new Rectangle(0, 0, this.width, this.height);
  }

  /**
   * Checks if a point is within the map boundaries.
   *
   * @param x x coordinate
   * @param y y coordinate
   * @return true if point is within boundaries, false otherwise
   */
  public boolean isWithinBoundaries(int x, int y) {
    return x >= 0 && x <= this.width && y >= 0 && y <= this.height;
  }

  /**
   * Gets the width of the map.
   *
   * @return map width
   */
  public int getWidth() {
    return this.width;
  }

  /**
   * Gets the height of the map.
   *
   * @return map height
   */
  public int getHeight() {
    return this.height;
  }
}