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
#include <vector>

/// @brief Represents a point in the game grid
using Point = std::pair<int, int>;

/// @brief Game map class
class Map {
 public:
  /// @brief Constructs a new Map instance
  /// @param width Width of the game map
  /// @param height Height of the game map
  explicit Map(int width, int height);

  /// @brief Draws the game map
  void Draw() const;

  /// @brief Gets the width of the game map
  /// @return The width of the map
  int GetWidth() const;

  /// @brief Gets the height of the game map
  /// @return The height of the map
  int GetHeight() const;

  /// @brief Checks if a point is within the map boundaries
  /// @param point The point to check
  /// @return True if the point is within the map, false otherwise
  bool IsWithinBounds(const Point& point) const;

  /// @brief Checks if a point collides with the map boundaries
  /// @param point The point to check
  /// @return True if the point is outside the map boundaries, false otherwise
  bool IsCollision(const Point& point) const;

 private:
  /// @brief Width of the game map
  int width_;

  /// @brief Height of the game map
  int height_;
};

#endif  // INCLUDE_MAP_H_