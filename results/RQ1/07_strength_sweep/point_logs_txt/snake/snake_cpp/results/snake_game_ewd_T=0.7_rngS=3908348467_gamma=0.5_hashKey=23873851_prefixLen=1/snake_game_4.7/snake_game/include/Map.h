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

namespace snake_game {

/// @brief Represents the game map boundaries and handles map-related operations.
class Map {
 public:
  /// @brief Constructs a new Map instance with default dimensions.
  Map();

  /// @brief Draws the current game map (placeholder for visualization).
  void Draw() const;

  /// @brief Gets the width of the game map.
  /// @return The width of the map in cells.
  int GetWidth() const;

  /// @brief Gets the height of the game map.
  /// @return The height of the map in cells.
  int GetHeight() const;

  /// @brief Checks if a given position is within the map boundaries.
  /// @param position Pair representing (row, column) to check.
  /// @return True if the position is within the map, false otherwise.
  bool IsWithinBounds(const std::pair<int, int>& position) const;

  /// @brief Checks if a given position collides with the map boundaries.
  /// @param position Pair representing (row, column) to check.
  /// @return True if the position is outside the map boundaries, false otherwise.
  bool IsCollision(const std::pair<int, int>& position) const;

 private:
  /// @brief Width of the game map in cells.
  static constexpr int kDefaultWidth = 20;

  /// @brief Height of the game map in cells.
  static constexpr int kDefaultHeight = 20;
};

}  // namespace snake_game

#endif  // INCLUDE_MAP_H_