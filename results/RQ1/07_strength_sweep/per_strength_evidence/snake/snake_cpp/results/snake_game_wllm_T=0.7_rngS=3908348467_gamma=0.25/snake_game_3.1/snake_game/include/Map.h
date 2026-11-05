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

#include "Snake.h"
#include "Food.h"
#include <cstdint>

/// @brief Game map that defines boundaries and handles drawing
class Map {
 public:
  /// @brief Constructs a new Map instance with default dimensions
  Map();

  /// @brief Constructs a new Map instance with specified dimensions
  /// @param width Width of the map
  /// @param height Height of the map
  Map(uint32_t width, uint32_t height);

  /// @brief Draw the current game state including snake and food
  /// @param snake The snake to draw
  /// @param food The food to draw
  void Draw(const Snake& snake, const Food& food) const;

  /// @brief Check if a given position is within the map boundaries
  /// @param position The position to check
  /// @return True if position is within bounds, false otherwise
  bool IsWithinBounds(const Position& position) const;

  /// @brief Get the width of the map
  /// @return Width of the map
  uint32_t GetWidth() const;

  /// @brief Get the height of the map
  /// @return Height of the map
  uint32_t GetHeight() const;

 private:
  /// @brief Width of the game map
  uint32_t width_;

  /// @brief Height of the game map
  uint32_t height_;
};

#endif  // INCLUDE_MAP_H_