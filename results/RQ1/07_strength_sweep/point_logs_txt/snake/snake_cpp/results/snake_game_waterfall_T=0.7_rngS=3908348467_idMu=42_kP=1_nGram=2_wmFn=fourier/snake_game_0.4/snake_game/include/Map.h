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

/// @brief Map boundaries class for the snake game
class Map {
 public:
  /// @brief Constructs a new Map instance with default dimensions
  Map();

  /// @brief Draws the game map (placeholder for rendering logic)
  void Draw() const;

  /// @brief Gets the width of the game map
  /// @return The width as an integer
  uint16_t GetWidth() const;

  /// @brief Gets the height of the game map
  /// @return The height as an integer
  uint16_t GetHeight() const;

  /// @brief Checks if a given position is within map boundaries
  /// @param position The position to check
  /// @return True if position is valid, false otherwise
  bool IsValidPosition(const Position& position) const;

 private:
  /// @brief Width of the game map
  static constexpr uint16_t kDefaultWidth = 20;

  /// @brief Height of the game map
  static constexpr uint16_t kDefaultHeight = 20;

  /// @brief Width of the game map
  uint16_t width_;

  /// @brief Height of the game map
  uint16_t height_;
};

#endif  // INCLUDE_MAP_H_