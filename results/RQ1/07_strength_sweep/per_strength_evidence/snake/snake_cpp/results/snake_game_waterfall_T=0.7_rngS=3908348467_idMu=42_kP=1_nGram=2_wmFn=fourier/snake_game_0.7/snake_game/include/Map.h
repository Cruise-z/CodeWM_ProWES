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

/// @brief Map boundary dimensions
struct MapBounds {
  uint16_t width;
  uint16_t height;
};

/// @brief Game map class
class Map {
 public:
  /// @brief Construct a new Map object with default bounds
  Map();

  /// @brief Construct a new Map object with specified bounds
  /// @param bounds Map dimensions
  explicit Map(MapBounds bounds);

  /// @brief Draw the game map (placeholder for rendering logic)
  void Draw() const;

  /// @brief Get the map bounds
  /// @return MapBounds structure containing width and height
  MapBounds GetBounds() const;

  /// @brief Check if a position is within map boundaries
  /// @param position Position to check
  /// @return True if position is within bounds, false otherwise
  bool IsWithinBounds(Position position) const;

 private:
  /// @brief Map dimensions
  MapBounds bounds_;
};

#endif  // INCLUDE_MAP_H_