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
 * The Map class defines the playing field for the snake game, including
 * its dimensions and drawing functionality.
 */
class Map {
 public:
  /**
   * @brief Constructs a new Map instance.
   * 
   * Initializes the map with default dimensions.
   */
  Map();

  /**
   * @brief Draws the game map.
   * 
   * Renders the map boundaries and any game elements on it.
   */
  void draw();

  /**
   * @brief Gets the width of the map.
   * 
   * @return int The width of the game map
   */
  int get_width() const;

  /**
   * @brief Gets the height of the map.
   * 
   * @return int The height of the game map
   */
  int get_height() const;

  /**
   * @brief Checks if a given position is within the map boundaries.
   * 
   * @param position The x,y coordinates to check
   * @return bool True if the position is within bounds, false otherwise
   */
  bool is_within_bounds(const std::pair<int, int>& position) const;

 private:
  static constexpr int kDefaultWidth = 20;   ///< Default width of the game map
  static constexpr int kDefaultHeight = 20;  ///< Default height of the game map
  
  int width_;   ///< Width of the game map
  int height_;  ///< Height of the game map
};

#endif  // INCLUDE_MAP_H_