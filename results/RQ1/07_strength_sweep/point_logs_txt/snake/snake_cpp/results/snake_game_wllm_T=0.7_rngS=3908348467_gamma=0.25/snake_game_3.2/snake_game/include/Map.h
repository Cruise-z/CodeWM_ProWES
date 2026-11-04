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

/// @brief Map entity class representing the game boundaries
class Map {
 public:
  /// @brief Constructor initializes map with specified dimensions
  /// @param width Width of the map
  /// @param height Height of the map
  explicit Map(int width = 20, int height = 20);
  
  /// @brief Draw the current state of the map
  void Draw() const;
  
  /// @brief Check if a given position is within the map boundaries
  /// @param position The position to check
  /// @return True if position is valid, false otherwise
  bool IsValidPosition(Position position) const;
  
  /// @brief Get the width of the map
  /// @return Width of the map
  int GetWidth() const;
  
  /// @brief Get the height of the map
  /// @return Height of the map
  int GetHeight() const;

 private:
  /// @brief Width of the game map
  int width_;
  
  /// @brief Height of the game map
  int height_;
};

#endif  // INCLUDE_MAP_H_