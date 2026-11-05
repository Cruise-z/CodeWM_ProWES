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

/// @brief Game map class representing the boundaries of the game area
class Map {
 public:
  /// @brief Constructs a new Map instance
  /// @param width Width of the map
  /// @param height Height of the map
  explicit Map(uint32_t width = 20, uint32_t height = 20);

  /// @brief Draws the game map (placeholder for rendering logic)
  void Draw() const;

  /// @brief Gets the width of the map
  /// @return Width of the map
  uint32_t GetWidth() const;

  /// @brief Gets the height of the map
  /// @return Height of the map
  uint32_t GetHeight() const;

  /// @brief Checks if a given point is within the map boundaries
  /// @param point Point to check
  /// @return True if point is within boundaries, false otherwise
  bool IsWithinBounds(const Point& point) const;

 private:
  /// @brief Width of the map
  uint32_t width_;
  
  /// @brief Height of the map
  uint32_t height_;
};

#endif  // INCLUDE_MAP_H_