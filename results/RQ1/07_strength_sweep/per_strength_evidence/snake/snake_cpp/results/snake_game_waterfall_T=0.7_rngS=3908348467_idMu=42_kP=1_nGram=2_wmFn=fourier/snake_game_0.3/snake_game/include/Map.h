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

/// @brief Dimensions struct to represent map size
struct Dimensions {
  int width;
  int height;
};

/// @brief Game map class
class Map {
 public:
  /// @brief Constructs a new Map instance with default dimensions
  Map();

  /// @brief Constructs a new Map instance with specified dimensions
  /// @param width The width of the map
  /// @param height The height of the map
  Map(int width, int height);

  /// @brief Gets the dimensions of the map
  /// @return The map dimensions
  Dimensions GetBounds() const;

  /// @brief Checks if a position is within the map boundaries
  /// @param position The position to check
  /// @return True if position is within bounds, false otherwise
  bool IsWithinBounds(Position position) const;

 private:
  /// @brief Width of the map
  int width_;

  /// @brief Height of the map
  int height_;
};

#endif  // INCLUDE_MAP_H_