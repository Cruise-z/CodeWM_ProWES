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
#include <iostream>

/**
 * @brief Represents the game map boundaries and drawing functionality.
 * 
 * The Map class defines the playable area of the game and provides
 * methods for drawing the game state to the console.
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
   * @brief Draws the current game state to the console.
   * 
   * This method renders the map boundaries, snake, and food to
   * the standard output stream.
   * 
   * @param snake The snake object to render.
   * @param food The food object to render.
   * @param map_width The width of the game map.
   * @param map_height The height of the game map.
   */
  void draw(const class Snake& snake, const class Food& food, int map_width, int map_height) const;

  /**
   * @brief Gets the width of the game map.
   * 
   * @return int The width of the map in grid cells.
   */
  int get_width() const;

  /**
   * @brief Gets the height of the game map.
   * 
   * @return int The height of the map in grid cells.
   */
  int get_height() const;

 private:
  /// The width of the game map in grid cells
  static constexpr int kDefaultWidth = 20;
  
  /// The height of the game map in grid cells
  static constexpr int kDefaultHeight = 20;
  
  /// The width of the game map
  int width_;
  
  /// The height of the game map
  int height_;
};

#endif  // INCLUDE_MAP_H_