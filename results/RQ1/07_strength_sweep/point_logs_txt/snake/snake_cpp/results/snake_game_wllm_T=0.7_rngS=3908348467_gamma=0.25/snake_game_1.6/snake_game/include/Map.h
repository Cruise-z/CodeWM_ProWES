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

#include "Snake.h"
#include <vector>

/// @brief Position structure representing a coordinate on the game map
struct Position {
  int x;
  int y;
};

/// @brief Game map class
class Map {
 public:
  /// @brief Constructs a new Map instance
  /// @param width Width of the game map
  /// @param height Height of the game map
  Map(int width, int height);

  /// @brief Draws the game map (placeholder for visualization)
  void Draw() const;

  /// @brief Checks if a given position is within the map boundaries
  /// @param position Position to check
  /// @return True if position is valid, false otherwise
  bool IsValidPosition(const Position& position) const;

  /// @brief Gets the width of the game map
  /// @return Width of the map
  int GetWidth() const;

  /// @brief Gets the height of the game map
  /// @return Height of the map
  int GetHeight() const;

 private:
  /// @brief Width of the game map
  int width_;

  /// @brief Height of the game map
  int height_;

  /// @brief Vector storing all snake segments for collision checking
  std::vector<Position> snake_segments_;
};

#endif  // INCLUDE_MAP_H_