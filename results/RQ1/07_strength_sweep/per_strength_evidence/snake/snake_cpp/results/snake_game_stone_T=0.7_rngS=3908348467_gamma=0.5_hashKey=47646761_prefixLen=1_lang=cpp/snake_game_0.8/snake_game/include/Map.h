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
  
  /// @brief Default constructor
  Point() : x(0), y(0) {}
  
  /// @brief Constructor with explicit coordinates
  Point(int32_t x, int32_t y) : x(x), y(y) {}
};

/// @brief Game map class
class Map {
 public:
  /// @brief Constructs a new Map instance
  /// @param width The width of the map
  /// @param height The height of the map
  explicit Map(uint32_t width, uint32_t height);

  /// @brief Draws the game map
  void Draw() const;

  /// @brief Gets the width of the map
  /// @return The width of the map
  uint32_t GetWidth() const;

  /// @brief Gets the height of the map
  /// @return The height of the map
  uint32_t GetHeight() const;

  /// @brief Checks if a point is within the map boundaries
  /// @param point The point to check
  /// @return True if the point is within the map, false otherwise
  bool IsWithinBounds(const Point& point) const;

 private:
  /// @brief The width of the map
  uint32_t width_;
  
  /// @brief The height of the map
  uint32_t height_;
};

#endif  // INCLUDE_MAP_H_