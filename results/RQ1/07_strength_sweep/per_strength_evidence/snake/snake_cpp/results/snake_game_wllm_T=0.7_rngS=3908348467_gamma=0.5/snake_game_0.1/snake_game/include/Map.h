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

/// @brief Represents the game map boundaries and dimensions
class Map {
 public:
  /// @brief Constructs a new Map instance with specified width and height
  /// @param width Width of the map in cells
  /// @param height Height of the map in cells
  Map(int width = 20, int height = 20);

  /// @brief Draws the game map (placeholder for rendering logic)
  void Draw() const;

  /// @brief Gets the width of the map
  /// @return Width of the map in cells
  int GetWidth() const;

  /// @brief Gets the height of the map
  /// @return Height of the map in cells
  int GetHeight() const;

  /// @brief Checks if a given position is within the map boundaries
  /// @param position Position to check
  /// @return true if position is within map boundaries, false otherwise
  bool IsWithinBounds(const std::pair<int, int>& position) const;

  /// @brief Checks if a given position is valid (within bounds and not occupied)
  /// @param position Position to check
  /// @return true if position is valid, false otherwise
  bool IsValidPosition(const std::pair<int, int>& position) const;

 private:
  /// @brief Width of the game map in cells
  int width_;

  /// @brief Height of the game map in cells
  int height_;
};

#endif  // INCLUDE_MAP_H_