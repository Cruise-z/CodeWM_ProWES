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

#include <cstdint>

/// @brief Represents a 2D coordinate
struct Point {
  int32_t x;
  int32_t y;
  
  /// @brief Equality operator for Point
  bool operator==(const Point& other) const {
    return x == other.x && y == other.y;
  }
};

/// @brief Game map class representing boundaries and dimensions
class Map {
 public:
  /// @brief Constructs a new Map instance with specified dimensions
  /// @param width Width of the map
  /// @param height Height of the map
  explicit Map(int32_t width = 20, int32_t height = 20);

  /// @brief Gets the width of the map
  /// @return Width of the map
  int32_t GetWidth() const;

  /// @brief Gets the height of the map
  /// @return Height of the map
  int32_t GetHeight() const;

  /// @brief Checks if a given position is within the map boundaries
  /// @param position Position to check
  /// @return True if position is valid, false otherwise
  bool IsValidPosition(const Point& position) const;

  /// @brief Draws the game map (placeholder for rendering logic)
  void Draw() const;

 private:
  /// @brief Width of the game map
  int32_t width_;

  /// @brief Height of the game map
  int32_t height_;
};

#endif  // INCLUDE_MAP_H_