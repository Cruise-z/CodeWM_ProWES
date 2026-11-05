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
 * its dimensions and boundaries. It provides functionality to draw the
 * map and manage the game area.
 */
class Map {
 public:
  /**
   * @brief Constructs a new Map instance.
   * 
   * Initializes the game map with default dimensions.
   */
  Map();

  /**
   * @brief Draws the game map.
   * 
   * Renders the visual representation of the game map, including
   * boundaries and any game elements that need to be displayed.
   */
  void draw();

  /**
   * @brief Gets the width of the game map.
   * 
   * @return int The width of the map in cells.
   */
  int get_width() const;

  /**
   * @brief Gets the height of the game map.
   * 
   * @return int The height of the map in cells.
   */
  int get_height() const;

  /**
   * @brief Checks if a given position is within the map boundaries.
   * 
   * @param position The x,y coordinates to check.
   * @return bool True if the position is inside the map, false otherwise.
   */
  bool is_within_boundaries(const std::pair<int, int>& position) const;

 private:
  static constexpr int kDefaultWidth = 20;
  static constexpr int kDefaultHeight = 20;
  
  int width_;
  int height_;
};

#endif  // INCLUDE_MAP_H_