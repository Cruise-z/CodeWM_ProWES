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

/// @brief Represents the game map and its boundaries
class Map {
 public:
  /// @brief Construct a new Map object with specified dimensions
  /// @param width Width of the map
  /// @param height Height of the map
  explicit Map(int width = 20, int height = 20);

  /// @brief Get the width of the map
  /// @return Width of the map
  int getWidth() const;

  /// @brief Get the height of the map
  /// @return Height of the map
  int getHeight() const;

  /// @brief Check if a position is within the map boundaries
  /// @param x X coordinate
  /// @param y Y coordinate
  /// @return True if position is valid, false otherwise
  bool isValidPosition(int x, int y) const;

  /// @brief Check if a position is within the map boundaries
  /// @param position Vector containing x and y coordinates
  /// @return True if position is valid, false otherwise
  bool isValidPosition(const std::vector<int>& position) const;

  /// @brief Draw the game map (placeholder for rendering logic)
  void draw() const;

 private:
  /// @brief Width of the map
  int width_;

  /// @brief Height of the map
  int height_;
};

#endif  // INCLUDE_MAP_H_