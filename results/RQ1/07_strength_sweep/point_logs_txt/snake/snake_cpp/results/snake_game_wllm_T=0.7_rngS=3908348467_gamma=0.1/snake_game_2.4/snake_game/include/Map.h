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
 * The map defines the playing area and provides methods for drawing and boundary checking.
 */
class Map {
 public:
  /**
   * @brief Constructs a new Map instance with specified dimensions.
   * @param width The width of the map.
   * @param height The height of the map.
   */
  Map(int width, int height);

  /**
   * @brief Draws the current state of the map.
   * This method could be used to render the map to console or graphics.
   */
  void draw() const;

  /**
   * @brief Checks if a given position is within the map boundaries.
   * @param position The position to check as (x, y).
   * @return True if the position is within bounds, false otherwise.
   */
  bool is_within_bounds(std::pair<int, int> position) const;

  /**
   * @brief Gets the width of the map.
   * @return The width of the map.
   */
  int get_width() const;

  /**
   * @brief Gets the height of the map.
   * @return The height of the map.
   */
  int get_height() const;

 private:
  // Dimensions of the map
  int width_;
  int height_;
};

#endif  // INCLUDE_MAP_H_