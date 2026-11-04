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
 * @brief Represents the game map boundaries and provides map-related functionality.
 * 
 * The Map class defines the game area boundaries and provides methods for
 * checking if positions are within the map and drawing the game map.
 */
class Map {
 public:
  /**
   * @brief Constructs a new Map instance with specified dimensions.
   * 
   * @param width Width of the game map in cells.
   * @param height Height of the game map in cells.
   */
  Map(int width = 20, int height = 20);

  /**
   * @brief Checks if a given point is within the map boundaries.
   * 
   * @param point The point to check.
   * @return true if the point is within the map, false otherwise.
   */
  bool IsWithinBounds(const std::pair<int, int>& point) const;

  /**
   * @brief Gets the width of the game map.
   * 
   * @return The width in cells.
   */
  int GetWidth() const;

  /**
   * @brief Gets the height of the game map.
   * 
   * @return The height in cells.
   */
  int GetHeight() const;

  /**
   * @brief Draws the game map.
   * 
   * This method would typically render the map to the display.
   * For now, it's a placeholder that can be extended for visualization.
   */
  void Draw() const;

 private:
  /// Width of the game map in cells
  int width_;
  
  /// Height of the game map in cells
  int height_;
};

#endif  // INCLUDE_MAP_H_