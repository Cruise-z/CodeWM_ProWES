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
#include <utility>

/**
 * @brief Represents a point in 2D space.
 */
using Point = std::pair<int, int>;

/**
 * @brief Game map class.
 * 
 * This class represents the game map with defined boundaries and provides
 * functionality for drawing the game state. It manages the map dimensions
 * and ensures game elements stay within valid bounds.
 */
class Map {
 public:
  /**
   * @brief Constructs a new Map instance.
   * 
   * @param width The width of the map in cells.
   * @param height The height of the map in cells.
   */
  Map(int width = 20, int height = 20);

  /**
   * @brief Draws the current game state on the map.
   * 
   * This method should render the map with all game elements (snake, food)
   * at their current positions. In a console-based implementation, this might
   * involve printing characters to represent different elements.
   */
  void Draw() const;

  /**
   * @brief Gets the width of the map.
   * 
   * @return The width of the map in cells.
   */
  int GetWidth() const;

  /**
   * @brief Gets the height of the map.
   * 
   * @return The height of the map in cells.
   */
  int GetHeight() const;

  /**
   * @brief Checks if a given point is within the map boundaries.
   * 
   * @param point The point to check.
   * @return true if the point is within the map boundaries, false otherwise.
   */
  bool IsValidPoint(const Point& point) const;

 private:
  /// The width of the map in cells
  int width_;
  
  /// The height of the map in cells
  int height_;
};

#endif  // INCLUDE_MAP_H_