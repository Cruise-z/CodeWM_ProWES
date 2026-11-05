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

/// @brief Represents the dimensions of the game map
struct MapDimensions {
  uint32_t width;
  uint32_t height;
};

/// @brief Game map class that defines boundaries and drawing operations
class Map {
 public:
  /// @brief Constructs a new Map instance with specified dimensions
  /// @param width The width of the map
  /// @param height The height of the map
  explicit Map(uint32_t width = 20, uint32_t height = 20);

  /// @brief Draws the game map (placeholder implementation)
  void Draw() const;

  /// @brief Gets the dimensions of the map
  /// @return The map dimensions
  MapDimensions GetDimensions() const;

  /// @brief Checks if a given position is within the map boundaries
  /// @param x The x-coordinate to check
  /// @param y The y-coordinate to check
  /// @return True if position is within bounds, false otherwise
  bool IsWithinBounds(int32_t x, int32_t y) const;

 private:
  /// @brief The width of the game map
  uint32_t width_;

  /// @brief The height of the game map
  uint32_t height_;
};

#endif  // INCLUDE_MAP_H_