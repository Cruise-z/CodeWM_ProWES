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

#ifndef INCLUDE_MAP_H_
#define INCLUDE_MAP_H_

/**
 * @brief Represents the game map and boundaries.
 * 
 * The Map class defines the game boundaries and provides functionality
 * for drawing the game map. It manages the dimensions of the game area
 * and ensures that game elements stay within valid bounds.
 */
class Map {
 public:
  /**
   * @brief Constructs a new Map object.
   * 
   * Initializes the game map with default dimensions.
   */
  Map();

  /**
   * @brief Draws the game map.
   * 
   * Renders the game map to the display. This method could be implemented
   * to output the map to console, render to a graphics window, or handle
   * any other form of visualization.
   */
  void draw();

  /**
   * @brief Gets the width of the game map.
   * 
   * @return int The width of the game map
   */
  int get_width() const;

  /**
   * @brief Gets the height of the game map.
   * 
   * @return int The height of the game map
   */
  int get_height() const;

  /**
   * @brief Checks if a given position is within the map boundaries.
   * 
   * @param x The x-coordinate to check
   * @param y The y-coordinate to check
   * @return bool True if the position is within bounds, false otherwise
   */
  bool is_within_bounds(int x, int y) const;

 private:
  static constexpr int kDefaultWidth = 20;   ///< Default width of the game map
  static constexpr int kDefaultHeight = 20;  ///< Default height of the game map
  int width_;   ///< The width of the game map
  int height_;  ///< The height of the game map
};

#endif  // INCLUDE_MAP_H_