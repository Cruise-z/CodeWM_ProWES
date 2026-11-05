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

/// @brief Represents the game map and its boundaries
class Map {
 public:
  /// @brief Constructs a new Map instance with default dimensions
  Map();

  /// @brief Draws the game map (placeholder for visualization)
  void Draw() const;

  /// @brief Gets the width of the map
  /// @return Width of the map in cells
  int GetWidth() const;

  /// @brief Gets the height of the map
  /// @return Height of the map in cells
  int GetHeight() const;

  /// @brief Checks if a given position is within the map boundaries
  /// @param x X coordinate to check
  /// @param y Y coordinate to check
  /// @return True if position is within map boundaries, false otherwise
  bool IsWithinBounds(int x, int y) const;

 private:
  /// @brief Width of the game map in cells
  static constexpr int kDefaultWidth = 20;
  
  /// @brief Height of the game map in cells
  static constexpr int kDefaultHeight = 20;
  
  /// @brief Width of the map
  int width_;
  
  /// @brief Height of the map
  int height_;
};

#endif  // INCLUDE_MAP_H_