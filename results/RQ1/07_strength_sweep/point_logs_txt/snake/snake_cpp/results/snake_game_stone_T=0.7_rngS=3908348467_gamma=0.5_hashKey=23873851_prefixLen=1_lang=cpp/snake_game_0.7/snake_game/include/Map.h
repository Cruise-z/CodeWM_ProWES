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

/// @brief Game map class representing the playing field
class Map {
 public:
  /// @brief Constructs a new Map instance with specified dimensions
  /// @param width Width of the map
  /// @param height Height of the map
  Map(int32_t width, int32_t height);

  /// @brief Draws the game map (placeholder for rendering logic)
  void Draw() const;

  /// @brief Gets the width of the map
  /// @return Map width
  int32_t GetWidth() const;

  /// @brief Gets the height of the map
  /// @return Map height
  int32_t GetHeight() const;

  /// @brief Checks if a given point is within the map boundaries
  /// @param point Point to check
  /// @return True if point is within boundaries, false otherwise
  bool IsWithinBounds(const Point& point) const;

  /// @brief Checks if a given point is at the edge of the map
  /// @param point Point to check
  /// @return True if point is at edge, false otherwise
  bool IsAtEdge(const Point& point) const;

 private:
  /// @brief Width of the game map
  int32_t width_;
  
  /// @brief Height of the game map
  int32_t height_;
};

#endif  // INCLUDE_MAP_H_