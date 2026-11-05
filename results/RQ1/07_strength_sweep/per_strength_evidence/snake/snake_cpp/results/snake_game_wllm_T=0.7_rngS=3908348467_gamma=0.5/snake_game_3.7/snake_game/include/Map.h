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

#include <cstdint>

/// @brief Map entity class that manages game map boundaries and drawing
class Map {
 public:
  /// @brief Constructs a new Map instance with specified dimensions
  /// @param width The width of the game map
  /// @param height The height of the game map
  explicit Map(uint16_t width, uint16_t height);

  /// @brief Draws the game map (placeholder for drawing logic)
  void draw() const;

  /// @brief Gets the width of the game map
  /// @return The width of the map
  uint16_t get_width() const;

  /// @brief Gets the height of the game map
  /// @return The height of the map
  uint16_t get_height() const;

  /// @brief Checks if a given position is within the map boundaries
  /// @param position The position to check
  /// @return True if the position is inside the map, false otherwise
  bool is_inside_bounds(const Position& position) const;

 private:
  /// @brief The width of the game map
  uint16_t width_;

  /// @brief The height of the game map
  uint16_t height_;
};

#endif  // INCLUDE_MAP_H_