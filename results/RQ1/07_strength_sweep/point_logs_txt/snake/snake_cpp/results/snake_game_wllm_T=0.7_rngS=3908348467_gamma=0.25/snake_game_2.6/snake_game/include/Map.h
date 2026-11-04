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
#include <string>

/// @brief Game map class to define boundaries and draw the game area
class Map {
 public:
  /// @brief Constructs a new Map instance with default dimensions
  Map();
  
  /// @brief Constructs a new Map instance with specified dimensions
  /// @param width Width of the game map
  /// @param height Height of the game map
  Map(int width, int height);
  
  /// @brief Draws the game map
  /// @return String representation of the map
  std::string Draw() const;
  
  /// @brief Gets the width of the game map
  /// @return Width of the map
  int GetWidth() const;
  
  /// @brief Gets the height of the game map
  /// @return Height of the map
  int GetHeight() const;
  
  /// @brief Checks if a position is within the map boundaries
  /// @param position The position to check
  /// @return True if position is within boundaries, false otherwise
  bool IsWithinBounds(const Position& position) const;

 private:
  /// @brief Width of the game map
  int width_;
  
  /// @brief Height of the game map
  int height_;
  
  /// @brief Game map representation as a 2D grid
  std::vector<std::vector<char>> grid_;
};

#endif  // INCLUDE_MAP_H_