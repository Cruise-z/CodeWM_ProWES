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
#include "Point.h"

/// @brief Game map class representing the boundaries and drawing area
class Map {
 public:
  /// @brief Constructs a new Map instance with specified dimensions
  /// @param width Width of the game map
  /// @param height Height of the game map
  explicit Map(int width, int height);

  /// @brief Draws the current state of the map
  void Draw() const;

  /// @brief Gets the width of the map
  /// @return Width of the map
  int GetWidth() const;

  /// @brief Gets the height of the map
  /// @return Height of the map
  int GetHeight() const;

  /// @brief Checks if a given point is within the map boundaries
  /// @param point Point to check
  /// @return True if point is within boundaries, false otherwise
  bool IsWithinBounds(const Point& point) const;

  /// @brief Checks if a given point is occupied by the snake
  /// @param point Point to check
  /// @param snake_segments Vector of snake segments to check against
  /// @return True if point is occupied by snake, false otherwise
  bool IsOccupiedBySnake(const Point& point, 
                         const std::vector<Point>& snake_segments) const;

 private:
  /// @brief Width of the game map
  int width_;

  /// @brief Height of the game map
  int height_;
};

#endif  // INCLUDE_MAP_H_