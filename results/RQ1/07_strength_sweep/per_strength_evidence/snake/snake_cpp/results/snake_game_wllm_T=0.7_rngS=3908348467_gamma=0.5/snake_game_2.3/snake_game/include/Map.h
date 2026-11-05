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

/// @brief Dimensions of the game map
struct Dimensions {
  int width;
  int height;
};

/// @brief Game map boundaries
class Map {
 public:
  /// @brief Constructs a new Map instance with default dimensions
  Map();

  /// @brief Constructs a new Map instance with specified dimensions
  /// @param width Width of the map
  /// @param height Height of the map
  Map(int width, int height);

  /// @brief Draws the game map (placeholder implementation)
  void Draw() const;

  /// @brief Gets the boundaries of the map
  /// @return Dimensions struct containing width and height
  Dimensions GetBounds() const;

  /// @brief Checks if a position is within the map boundaries
  /// @param position Position to check
  /// @return True if position is within boundaries, false otherwise
  bool IsValidPosition(const Position& position) const;

 private:
  /// @brief Width of the game map
  int width_;

  /// @brief Height of the game map
  int height_;
};

#endif  // INCLUDE_MAP_H_