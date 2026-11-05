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

/// @brief Game map class representing the boundaries and drawing area
class Map {
 public:
  /// @brief Constructs a new Map instance with specified dimensions
  /// @param width The width of the game map
  /// @param height The height of the game map
  Map(int width, int height);

  /// @brief Draws the game map (placeholder for drawing implementation)
  void Draw() const;

  /// @brief Checks if the given coordinates are within the map boundaries
  /// @param x The x-coordinate to check
  /// @param y The y-coordinate to check
  /// @return True if coordinates are within boundaries, false otherwise
  bool IsWithinBounds(int x, int y) const;

 private:
  /// @brief Width of the game map
  int width_;

  /// @brief Height of the game map
  int height_;
};

#endif  // INCLUDE_MAP_H_