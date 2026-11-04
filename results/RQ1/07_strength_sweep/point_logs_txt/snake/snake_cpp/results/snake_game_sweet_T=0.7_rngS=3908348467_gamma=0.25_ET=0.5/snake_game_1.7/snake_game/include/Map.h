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

/// @brief Represents the size of the game map
struct MapSize {
  uint32_t width;
  uint32_t height;
};

/// @brief Game map boundaries
class Map {
 public:
  /// @brief Constructs a new Map instance with default size
  Map();

  /// @brief Constructs a new Map instance with specified size
  /// @param size Width and height of the map
  explicit Map(const MapSize& size);

  /// @brief Draws the game map
  void Draw() const;

  /// @brief Gets the size of the map
  /// @return MapSize struct containing width and height
  MapSize GetSize() const;

  /// @brief Checks if a position is within the map boundaries
  /// @param pos Position to check
  /// @return true if position is within map boundaries, false otherwise
  bool IsWithinBounds(const Position& pos) const;

 private:
  /// @brief Size of the game map
  MapSize size_;
};

#endif  // INCLUDE_MAP_H_