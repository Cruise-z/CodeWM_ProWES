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

/// @brief Size constants for the game map
static constexpr int MAP_WIDTH = 20;
static constexpr int MAP_HEIGHT = 20;

/// @brief Map entity class
class Map {
 public:
  /// @brief Construct a new Map object
  Map();
  
  /// @brief Draw the current state of the map
  void Draw() const;
  
  /// @brief Check if a position is within the map boundaries
  /// @param pos The position to check
  /// @return True if position is valid, false otherwise
  bool IsValidPosition(const Position& pos) const;
  
  /// @brief Get the width of the map
  /// @return Width of the map
  static constexpr int GetWidth() { return MAP_WIDTH; }
  
  /// @brief Get the height of the map
  /// @return Height of the map
  static constexpr int GetHeight() { return MAP_HEIGHT; }

 private:
  /// @brief 2D vector representing the map grid
  std::vector<std::vector<char>> grid_;
};

#endif  // INCLUDE_MAP_H_