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

/// @brief Represents the game map and its boundaries
class Map {
 public:
  /// @brief Constructs a new Map object with specified dimensions
  /// @param width The width of the map
  /// @param height The height of the map
  explicit Map(int width = 20, int height = 20);

  /// @brief Draws the current state of the map
  void draw() const;

  /// @brief Gets the width of the map
  /// @return The width as an integer
  int get_width() const;

  /// @brief Gets the height of the map
  /// @return The height as an integer
  int get_height() const;

  /// @brief Checks if a given position is within the map boundaries
  /// @param position The position to check
  /// @return True if position is valid, false otherwise
  bool is_valid_position(const std::pair<int, int>& position) const;

 private:
  /// @brief The width of the map
  int width_;

  /// @brief The height of the map
  int height_;
};

#endif  // INCLUDE_MAP_H_