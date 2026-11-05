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
 * The Map class manages the dimensions of the game area and provides
 * functionality for drawing the game map. It ensures that game elements
 * stay within valid boundaries and can be rendered appropriately.
 */
class Map {
 public:
  // Type alias for map dimensions
  using Dimensions = std::pair<size_t, size_t>;
  
  // Type alias for position coordinates
  using Position = std::pair<int, int>;

  /**
   * @brief Constructs a new Map instance with default dimensions.
   * 
   * Initializes the game map with standard dimensions (20x20).
   */
  Map();

  /**
   * @brief Constructs a new Map instance with specified dimensions.
   * 
   * @param width The width of the game map in cells
   * @param height The height of the game map in cells
   */
  Map(size_t width, size_t height);

  /**
   * @brief Draws the current game map.
   * 
   * Renders the game map to the display. This could involve printing
   * characters to console or updating a graphical interface.
   */
  void Draw() const;

  /**
   * @brief Gets the dimensions of the game map.
   * 
   * @return Dimensions The width and height of the game map
   */
  Dimensions GetDimensions() const;

  /**
   * @brief Checks if a given position is within the map boundaries.
   * 
   * @param position The position to check
   * @return true If the position is within the map boundaries
   * @return false If the position is outside the map boundaries
   */
  bool IsWithinBounds(const Position& position) const;

 private:
  // Width of the game map in cells
  size_t width_;
  
  // Height of the game map in cells
  size_t height_;
};

#endif  // INCLUDE_MAP_H_