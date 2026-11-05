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
#include <vector>

/**
 * @brief Represents the game map and its boundaries.
 * 
 * The Map class defines the playing area for the snake game,
 * including its dimensions and drawing capabilities. It provides
 * methods to check if positions are within bounds and to draw
 * the current state of the game map.
 */
class Map {
 public:
  /// @brief Type alias for position coordinates
  using Position = std::pair<int, int>;

  /// @brief Type alias for map dimensions
  using Dimensions = std::pair<size_t, size_t>;

  /**
   * @brief Constructs a new Map instance with default dimensions.
   * 
   * Creates a map with standard dimensions of 20 rows and 20 columns.
   */
  Map();

  /**
   * @brief Constructs a new Map instance with custom dimensions.
   * 
   * @param width Number of columns in the map
   * @param height Number of rows in the map
   */
  Map(size_t width, size_t height);

  /**
   * @brief Draws the current state of the game map.
   * 
   * This method outputs the visual representation of the map
   * to the console or other output device. It shows the snake,
   * food, and empty spaces.
   */
  void draw() const;

  /**
   * @brief Checks if a given position is within the map boundaries.
   * 
   * @param position The coordinates to check
   * @return true if position is within bounds, false otherwise
   */
  bool is_within_bounds(const Position& position) const;

  /**
   * @brief Gets the dimensions of the map.
   * 
   * @return Dimensions Width and height of the map
   */
  Dimensions get_dimensions() const;

 private:
  /// @brief Width of the game map in cells
  size_t width_;
  
  /// @brief Height of the game map in cells
  size_t height_;
};

#endif  // INCLUDE_MAP_H_