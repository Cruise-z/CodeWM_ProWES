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
 * functionality for drawing the game map. It defines the valid playing
 * area and ensures game objects stay within bounds.
 */
class Map {
 public:
  /// @brief Type alias for a coordinate pair (x, y)
  using Position = std::pair<int, int>;

  /**
   * @brief Constructs a new Map instance with default dimensions.
   * 
   * Initializes the map with standard dimensions suitable for a typical
   * Snake game. The map size can be customized through configuration if needed.
   */
  Map();

  /**
   * @brief Draws the current game map.
   * 
   * Renders the game map to the display or output stream. This method
   * should handle visualization of the map boundaries and any static elements.
   */
  void Draw() const;

  /**
   * @brief Gets the width of the game map.
   * 
   * @return int The width of the game map in cells
   */
  int GetWidth() const;

  /**
   * @brief Gets the height of the game map.
   * 
   * @return int The height of the game map in cells
   */
  int GetHeight() const;

  /**
   * @brief Checks if a given position is within the map boundaries.
   * 
   * @param position The position to check
   * @return true if the position is within the map boundaries
   * @return false otherwise
   */
  bool IsValidPosition(const Position& position) const;

 private:
  /// @brief Width of the game map in cells
  static constexpr int kDefaultWidth = 20;
  
  /// @brief Height of the game map in cells
  static constexpr int kDefaultHeight = 20;
  
  /// @brief The width of the game map
  int width_;
  
  /// @brief The height of the game map
  int height_;
};

#endif  // INCLUDE_MAP_H_