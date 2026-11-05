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

/**
 * @brief Represents the game map boundaries and provides map-related operations.
 * 
 * The Map class defines the playing area for the snake game, including its
 * dimensions and methods for drawing the map and checking position validity.
 */
class Map {
 public:
  /**
   * @brief Constructs a new Map instance.
   * 
   * Initializes the map with specified width and height dimensions.
   * 
   * @param width The width of the map in grid cells.
   * @param height The height of the map in grid cells.
   */
  Map(int width, int height);

  /**
   * @brief Draws the current state of the map.
   * 
   * This method renders the map, typically for visualization purposes.
   * In a headless environment, this might be a no-op or log the map state.
   */
  void draw() const;

  /**
   * @brief Checks if a given position is within the map boundaries.
   * 
   * Validates whether a specified position falls within the valid range
   * of the map dimensions.
   * 
   * @param position The position to check.
   * @return true if the position is valid, false otherwise.
   */
  bool is_valid_position(const std::pair<int, int>& position) const;

  /**
   * @brief Gets the width of the map.
   * 
   * @return The width of the map in grid cells.
   */
  int get_width() const;

  /**
   * @brief Gets the height of the map.
   * 
   * @return The height of the map in grid cells.
   */
  int get_height() const;

 private:
  /// The width of the map in grid cells
  int width_;
  
  /// The height of the map in grid cells
  int height_;
};

#endif  // INCLUDE_MAP_H_