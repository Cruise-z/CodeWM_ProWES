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
 * @brief Represents the game map with boundaries.
 * 
 * The Map class defines the game area boundaries and provides functionality
 * to check if positions are within the map limits. It serves as the playing field
 * for the snake and food entities.
 */
class Map {
 public:
  /**
   * @brief Constructs a new Map instance.
   * 
   * Initializes the map with default dimensions. The map size can be adjusted
   * by modifying the constants MAP_WIDTH and MAP_HEIGHT.
   */
  Map();

  /**
   * @brief Checks if a given position is within the map boundaries.
   * 
   * @param position The (x, y) coordinates to check
   * @return true if the position is within the map boundaries, false otherwise
   */
  bool isWithinBounds(std::pair<int, int> position) const;

  /**
   * @brief Gets the width of the map.
   * 
   * @return int The width of the game map
   */
  int getWidth() const;

  /**
   * @brief Gets the height of the map.
   * 
   * @return int The height of the game map
   */
  int getHeight() const;

 private:
  /// @brief The width of the game map
  static constexpr int MAP_WIDTH = 20;
  
  /// @brief The height of the game map
  static constexpr int MAP_HEIGHT = 20;
};

#endif  // INCLUDE_MAP_H_