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
 * The Map class defines the playing field for the snake game,
 * including its dimensions and boundaries. It provides methods
 * to check if positions are within the map boundaries.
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
   * Creates a map with standard dimensions of 20x20 grid cells.
   */
  Map();

  /**
   * @brief Constructs a new Map instance with specified dimensions.
   * 
   * @param width Width of the map in grid cells
   * @param height Height of the map in grid cells
   */
  Map(size_t width, size_t height);

  /**
   * @brief Checks if a given position is within the map boundaries.
   * 
   * @param position The position to check
   * @return true if the position is within the map
   * @return false if the position is outside the map
   */
  bool is_within_bounds(const Position& position) const;

  /**
   * @brief Gets the dimensions of the map.
   * 
   * @return Dimensions Width and height of the map
   */
  Dimensions get_dimensions() const;

  /**
   * @brief Draws the current state of the map.
   * 
   * This method would typically render the map to the screen,
   * showing the snake, food, and other game elements.
   */
  void draw() const;

 private:
  /// @brief Width of the game map in grid cells
  size_t width_;

  /// @brief Height of the game map in grid cells
  size_t height_;
};

#endif  // INCLUDE_MAP_H_