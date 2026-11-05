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
#include <iostream>

/// @brief Position structure for map coordinates
struct Position {
  int x;
  int y;
  
  /// @brief Equality operator for Position
  bool operator==(const Position& other) const {
    return x == other.x && y == other.y;
  }
};

/// @brief Game map class
class Map {
 public:
  /// @brief Constructs a new Map instance with default size
  Map();

  /// @brief Draws the game map to standard output
  void Draw() const;

  /// @brief Checks if a position is within the map boundaries
  /// @param position The position to check
  /// @return True if position is within bounds, false otherwise
  bool IsWithinBounds(Position position) const;

  /// @brief Gets the width of the map
  /// @return Map width
  int GetWidth() const;

  /// @brief Gets the height of the map
  /// @return Map height
  int GetHeight() const;

 private:
  /// @brief Width of the game map
  static constexpr int kDefaultWidth = 20;
  
  /// @brief Height of the game map
  static constexpr int kDefaultHeight = 20;
  
  /// @brief Width of the map
  int width_;
  
  /// @brief Height of the map
  int height_;
};

#endif  // INCLUDE_MAP_H_