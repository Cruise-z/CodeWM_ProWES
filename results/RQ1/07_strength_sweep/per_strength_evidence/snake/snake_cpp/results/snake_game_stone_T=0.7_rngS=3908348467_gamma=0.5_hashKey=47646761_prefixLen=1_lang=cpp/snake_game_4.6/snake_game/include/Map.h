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

/// @brief Represents a game map with boundaries
class Map {
 public:
  /// @brief Constructs a new Map instance with default dimensions (10x10)
  Map();

  /// @brief Constructs a new Map instance with specified dimensions
  /// @param width The width of the game map
  /// @param height The height of the game map
  Map(int width, int height);

  /// @brief Draws the game map (placeholder for UI rendering)
  void Draw() const;

  /// @brief Checks if a given position is within the map boundaries
  /// @param position The position to check
  /// @return True if the position is valid, false otherwise
  bool IsValidPosition(const std::pair<int, int>& position) const;

  /// @brief Gets the width of the map
  /// @return Width of the map
  int GetWidth() const;

  /// @brief Gets the height of the map
  /// @return Height of the map
  int GetHeight() const;

 private:
  /// @brief The width of the game map
  int width_;

  /// @brief The height of the game map
  int height_;
};

#endif  // INCLUDE_MAP_H_