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

/// @brief Position structure representing coordinates
struct Position {
  int x;
  int y;
  
  /// @brief Default constructor
  Position() : x(0), y(0) {}
  
  /// @brief Parameterized constructor
  Position(int x_val, int y_val) : x(x_val), y(y_val) {}
};

/// @brief Game map class
class Map {
 public:
  /// @brief Constructor initializes map with default dimensions
  /// @param width Width of the map
  /// @param height Height of the map
  Map(int width = 20, int height = 20);

  /// @brief Draw the game map
  void Draw() const;

  /// @brief Get the width of the map
  /// @return Width of the map
  int GetWidth() const;

  /// @brief Get the height of the map
  /// @return Height of the map
  int GetHeight() const;

  /// @brief Check if a position is within map boundaries
  /// @param pos Position to check
  /// @return True if position is within boundaries, false otherwise
  bool IsWithinBounds(const Position& pos) const;

 private:
  /// @brief Width of the game map
  int width_;

  /// @brief Height of the game map
  int height_;

  /// @brief 2D vector representing the map grid
  std::vector<std::vector<char>> grid_;
};

#endif  // INCLUDE_MAP_H_