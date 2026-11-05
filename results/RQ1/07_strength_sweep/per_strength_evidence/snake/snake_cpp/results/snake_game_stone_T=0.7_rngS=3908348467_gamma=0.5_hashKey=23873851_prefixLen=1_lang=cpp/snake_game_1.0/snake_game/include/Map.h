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
 * The Map class manages the game grid dimensions and provides methods
 * for drawing the game map. It defines the playable area and ensures
 * that game elements stay within bounds.
 */
class Map {
 public:
  /**
   * @brief Constructs a new Map instance with default dimensions.
   * 
   * Initializes the map with standard width and height values.
   */
  Map();

  /**
   * @brief Draws the current game map.
   * 
   * This method renders the game map, typically for visualization
   * purposes. In a headless environment, this might be a no-op.
   */
  void Draw() const;

  /**
   * @brief Gets the width of the game map.
   * 
   * @return int The width of the map in grid units.
   */
  int GetWidth() const;

  /**
   * @brief Gets the height of the game map.
   * 
   * @return int The height of the map in grid units.
   */
  int GetHeight() const;

  /**
   * @brief Checks if a given position is within the map boundaries.
   * 
   * @param position The (x, y) coordinates to check.
   * @return bool True if the position is valid, false otherwise.
   */
  bool IsValidPosition(const std::pair<int, int>& position) const;

 private:
  // Width of the game map in grid units
  static constexpr int kDefaultWidth = 20;
  
  // Height of the game map in grid units
  static constexpr int kDefaultHeight = 20;
  
  // Map dimensions
  int width_;
  int height_;
};

#endif  // INCLUDE_MAP_H_