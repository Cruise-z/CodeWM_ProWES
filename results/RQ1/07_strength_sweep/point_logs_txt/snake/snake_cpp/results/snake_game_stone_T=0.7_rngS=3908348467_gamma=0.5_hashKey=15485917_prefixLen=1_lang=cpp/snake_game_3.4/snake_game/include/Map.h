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

/**
 * @brief Represents the game map and its boundaries.
 * 
 * This class manages the dimensions of the game map and provides
 * functionality for drawing the map and checking boundaries.
 */
class Map {
 public:
  /// @brief Type alias for a position coordinate.
  using Position = std::pair<int, int>;

  /**
   * @brief Constructs a new Map instance.
   * 
   * @param width The width of the map.
   * @param height The height of the map.
   */
  Map(int width = 20, int height = 20);

  /**
   * @brief Draws the current state of the map.
   * 
   * This method could be used to render the map to a console or
   * graphical interface. Currently, it's a placeholder for future
   * rendering implementation.
   */
  void Draw() const;

  /**
   * @brief Checks if a given position is within the map boundaries.
   * 
   * @param position The position to check.
   * @return bool True if the position is within bounds, false otherwise.
   */
  bool IsWithinBounds(const Position& position) const;

  /**
   * @brief Gets the width of the map.
   * 
   * @return int The width of the map.
   */
  int GetWidth() const;

  /**
   * @brief Gets the height of the map.
   * 
   * @return int The height of the map.
   */
  int GetHeight() const;

 private:
  /// @brief The width of the game map.
  int width_;

  /// @brief The height of the game map.
  int height_;
};

#endif  // INCLUDE_MAP_H_