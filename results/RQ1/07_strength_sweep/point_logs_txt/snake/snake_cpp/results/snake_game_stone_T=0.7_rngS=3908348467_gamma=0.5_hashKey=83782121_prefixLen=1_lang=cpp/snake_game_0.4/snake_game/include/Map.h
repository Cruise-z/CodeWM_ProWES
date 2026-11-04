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

#include <vector>
#include <cstdint>

/**
 * @brief Represents the game map and its boundaries.
 * 
 * The Map class manages the game board dimensions and provides methods
 * for drawing the map and checking boundaries. It defines the playable area
 * where the snake and food exist.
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
   * @brief Draws the game map.
   * 
   * Renders the map to the display or console. This method is responsible
   * for visualizing the game board and its boundaries.
   */
  void Draw();

  /**
   * @brief Checks if a given position is within the map boundaries.
   * 
   * @param position The x,y coordinates to check.
   * @return true if the position is inside the map, false otherwise.
   */
  bool IsWithinBounds(const std::vector<int>& position) const;

  /**
   * @brief Gets the width of the map.
   * 
   * @return uint32_t The width of the game map.
   */
  uint32_t GetWidth() const;

  /**
   * @brief Gets the height of the map.
   * 
   * @return uint32_t The height of the game map.
   */
  uint32_t GetHeight() const;

 private:
  // Map properties
  uint32_t width_;   ///< Width of the game map
  uint32_t height_;  ///< Height of the game map
  static constexpr uint32_t kDefaultWidth = 20;   ///< Default map width
  static constexpr uint32_t kDefaultHeight = 20;  ///< Default map height
};

#endif  // INCLUDE_MAP_H_