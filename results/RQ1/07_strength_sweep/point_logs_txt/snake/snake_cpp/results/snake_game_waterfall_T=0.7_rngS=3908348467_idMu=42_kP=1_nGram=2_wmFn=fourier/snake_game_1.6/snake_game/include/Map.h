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

#include <vector>
#include <utility>

/// @brief Game map class to define boundaries and drawing functionality
class Map {
 public:
  /// @brief Construct a new Map object with specified dimensions
  /// @param width Width of the game map
  /// @param height Height of the game map
  explicit Map(size_t width = 20, size_t height = 20);

  /// @brief Draw the game map
  void Draw() const;

  /// @brief Get the width of the map
  /// @return Width of the map
  size_t GetWidth() const;

  /// @brief Get the height of the map
  /// @return Height of the map
  size_t GetHeight() const;

  /// @brief Check if a position is within the map boundaries
  /// @param x X coordinate to check
  /// @param y Y coordinate to check
  /// @return True if position is valid, false otherwise
  bool IsValidPosition(int x, int y) const;

 private:
  /// @brief Width of the game map
  size_t width_;

  /// @brief Height of the game map
  size_t height_;
};

#endif  // INCLUDE_MAP_H_