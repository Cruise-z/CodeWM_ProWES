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
  private int width;
  private int height;
  private static final int DEFAULT_WIDTH = 800;
  private static final int DEFAULT_HEIGHT = 600;

  /**
   * Default constructor initializes map with default dimensions.
   */
  public Map() {
    this.width = DEFAULT_WIDTH;
    this.height = DEFAULT_HEIGHT;
  }

  /**
   * Constructor for Map with custom dimensions.
   *
   * @param width the width of the map
   * @param height the height of the map
   */
  public Map(int width, int height) {
    this.width = width;
    this.height = height;
  }

  /**
   * Gets the boundaries of the map as a rectangle.
   *
   * @return a rectangle representing the map boundaries
   */
  public Rectangle getBoundaries() {
    return new Rectangle(0, 0, this.width, this.height);
  }

  /**
   * Checks if a point is within the map boundaries.
   *
   * @param x the x coordinate of the point
   * @param y the y coordinate of the point
   * @return true if the point is within the map boundaries, false otherwise
   */
  public boolean isWithinBoundaries(int x, int y) {
    Rectangle boundaries = getBoundaries();
    return boundaries.contains(x, y);
  }

  /**
   * Gets the width of the map.
   *
   * @return the width of the map
   */
  public int getWidth() {
    return this.width;
  }

  /**
   * Gets the height of the map.
   *
   * @return the height of the map
   */
  public int getHeight() {
    return this.height;
  }
}