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
 * @brief Represents the game map and boundaries.
 * 
 * This class manages the game map dimensions, boundary checks,
 * and provides functionality for drawing the map. It ensures
 * that the snake and food stay within valid playing area.
 */
class Map {
 public:
  /// @brief A coordinate pair representing a position on the game grid.
  using Position = std::pair<int, int>;

  /// @brief A dimension pair representing width and height of the map.
  using Dimension = std::pair<size_t, size_t>;

  /**
   * @brief Constructs a new Map instance.
   * 
   * Initializes the map with default dimensions (20x20).
   */
  Map();

  /**
   * @brief Constructs a new Map instance with custom dimensions.
   * 
   * @param width The width of the game map.
   * @param height The height of the game map.
   */
  Map(size_t width, size_t height);

  /**
   * @brief Draws the current state of the map.
   * 
   * This method could be used to render the map to a console or
   * graphical interface. Currently, it's a placeholder for future
   * implementation.
   */
  void Draw() const;

  /**
   * @brief Checks if a given position is within the map boundaries.
   * 
   * @param position The position to check.
   * @return true if the position is inside the map, false otherwise.
   */
  bool IsWithinBounds(const Position& position) const;

  /**
   * @brief Gets the dimensions of the map.
   * 
   * @return A pair representing the width and height of the map.
   */
  Dimension GetDimensions() const;

 private:
  /// @brief The width of the game map.
  size_t width_;

  /// @brief The height of the game map.
  size_t height_;
};

#endif  // INCLUDE_MAP_H_