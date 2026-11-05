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
 * The Map class handles the game map dimensions and provides methods
 * to draw the map and check if positions are within the map boundaries.
 */
class Map {
 public:
  /**
   * @brief Constructs a new Map instance.
   * 
   * Initializes the map with default dimensions. The map size can be
   * configured through the constructor parameters.
   * 
   * @param width The width of the game map (default: 20)
   * @param height The height of the game map (default: 20)
   */
  Map(int width = 20, int height = 20);

  /**
   * @brief Draws the game map.
   * 
   * This method renders the game map to the console or other output
   * device. It shows the boundaries of the map and any game elements
   * that need to be displayed.
   */
  void Draw() const;

  /**
   * @brief Checks if a given position is within the map boundaries.
   * 
   * @param position The position to check (x, y coordinates)
   * @return bool True if the position is within the map, false otherwise
   */
  bool IsWithinBounds(const std::pair<int, int>& position) const;

  /**
   * @brief Gets the dimensions of the game map.
   * 
   * @return std::pair<int, int> The width and height of the map
   */
  std::pair<int, int> GetDimensions() const;

 private:
  // Width of the game map
  int width_;

  // Height of the game map
  int height_;
};

#endif  // INCLUDE_MAP_H_