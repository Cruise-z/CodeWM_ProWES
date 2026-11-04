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

#include <utility>

/**
 * @brief Represents the game map and its boundaries.
 * 
 * The Map class manages the game board dimensions and provides methods
 * for drawing the map and checking boundaries. It ensures that the snake
 * and food stay within valid game area.
 */
class Map {
 public:
  /**
   * @brief Constructs a new Map instance.
   * 
   * Initializes the map with default dimensions.
   */
  Map();

  /**
   * @brief Draws the current game map.
   * 
   * This method could be used to render the map to a display or log its state.
   * For a headless implementation, this might simply output debug information.
   */
  void draw();

  /**
   * @brief Checks if a given position is within the map boundaries.
   * 
   * @param x The x-coordinate to check
   * @param y The y-coordinate to check
   * @return bool True if the position is within bounds, false otherwise
   */
  bool is_within_bounds(int x, int y) const;

  /**
   * @brief Gets the width of the game map.
   * 
   * @return int The width of the map in cells
   */
  int get_width() const;

  /**
   * @brief Gets the height of the game map.
   * 
   * @return int The height of the map in cells
   */
  int get_height() const;

 private:
  static constexpr int kDefaultWidth = 20;   ///< Default map width in cells
  static constexpr int kDefaultHeight = 20;  ///< Default map height in cells
  
  int width_;   ///< Width of the game map
  int height_;  ///< Height of the game map
};

#endif  // INCLUDE_MAP_H_