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

/// @brief Represents the game map and its boundaries
class Map {
 public:
  /// @brief Constructs a new Map instance
  /// @param width Width of the game map
  /// @param height Height of the game map
  Map(int width = 20, int height = 20);

  /// @brief Draws the game map
  void draw() const;

  /// @brief Gets the width of the game map
  /// @return Width of the map
  int getWidth() const;

  /// @brief Gets the height of the game map
  /// @return Height of the map
  int getHeight() const;

  /// @brief Checks if a position is within the map boundaries
  /// @param x X coordinate to check
  /// @param y Y coordinate to check
  /// @return True if position is within boundaries, false otherwise
  bool isWithinBounds(int x, int y) const;

  /// @brief Checks if a position is occupied by the snake
  /// @param x X coordinate to check
  /// @param y Y coordinate to check
  /// @return True if position is occupied by snake, false otherwise
  bool isSnakeOccupied(int x, int y) const;

  /// @brief Checks if a position is occupied by food
  /// @param x X coordinate to check
  /// @param y Y coordinate to check
  /// @return True if position is occupied by food, false otherwise
  bool isFoodOccupied(int x, int y) const;

 private:
  /// @brief Width of the game map
  int width_;

  /// @brief Height of the game map
  int height_;

  /// @brief 2D vector representing the map grid
  std::vector<std::vector<char>> grid_;
};

#endif  // INCLUDE_MAP_H_