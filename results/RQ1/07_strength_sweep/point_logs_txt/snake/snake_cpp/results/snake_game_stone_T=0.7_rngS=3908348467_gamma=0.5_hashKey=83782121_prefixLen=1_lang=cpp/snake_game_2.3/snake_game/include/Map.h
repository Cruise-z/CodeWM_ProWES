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
 * The Map class defines the playable area of the snake game and provides
 * functionality for drawing the game map. It also manages the map dimensions
 * and ensures game elements stay within valid boundaries.
 */
class Map {
 public:
  /// Type alias for a coordinate pair (x, y)
  using Position = std::pair<int, int>;

  /// Type alias for map dimensions
  using Dimensions = std::pair<int, int>;

  /**
   * @brief Constructs a new Map instance.
   * 
   * Initializes the game map with default dimensions.
   */
  Map();

  /**
   * @brief Draws the current game map.
   * 
   * Renders the game map to the display/console. This method might be
   * implemented differently depending on the rendering backend (console,
   * graphics library, etc.).
   */
  void draw() const;

  /**
   * @brief Gets the dimensions of the game map.
   * 
   * @return Dimensions The width and height of the game map
   */
  Dimensions get_dimensions() const;

  /**
   * @brief Checks if a given position is within the map boundaries.
   * 
   * @param position The position to check
   * @return bool True if the position is within the map, false otherwise
   */
  bool is_within_boundaries(const Position& position) const;

  /**
   * @brief Checks if a given position collides with the map boundary.
   * 
   * @param position The position to check
   * @return bool True if the position collides with the boundary, false otherwise
   */
  bool is_boundary_collision(const Position& position) const;

 private:
  Dimensions dimensions_;  ///< The width and height of the game map
  static constexpr int kDefaultWidth = 20;   ///< Default map width
  static constexpr int kDefaultHeight = 20;  ///< Default map height
};

#endif  // INCLUDE_MAP_H_