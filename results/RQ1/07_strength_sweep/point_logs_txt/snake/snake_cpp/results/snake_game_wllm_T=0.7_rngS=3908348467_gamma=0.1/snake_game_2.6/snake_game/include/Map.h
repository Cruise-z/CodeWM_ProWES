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
#include <vector>

/**
 * @brief Represents the game map and its boundaries.
 * 
 * The Map class defines the playing area for the game, including its dimensions
 * and boundaries. It provides methods to check if positions are within the map
 * and to draw the current state of the game.
 */
class Map {
 public:
  /**
   * @brief Constructs a new Map instance with specified dimensions.
   * 
   * Initializes the game map with given width and height. The map boundaries
   * are defined by these dimensions.
   * 
   * @param width The width of the game map.
   * @param height The height of the game map.
   */
  Map(int width = 20, int height = 20);

  /**
   * @brief Checks if a given position is within the map boundaries.
   * 
   * Determines whether a position (x, y) lies within the valid range of the map.
   * 
   * @param position A pair representing the x and y coordinates to check.
   * @return true if the position is within the map boundaries, false otherwise.
   */
  bool is_within_boundaries(const std::pair<int, int>& position) const;

  /**
   * @brief Draws the current state of the game map.
   * 
   * Renders the game map including the snake and food positions.
   * This method is typically called during the game loop to update the display.
   * 
   * @param snake_positions The current positions of the snake segments.
   * @param food_position The current position of the food item.
   */
  void draw(const std::vector<std::pair<int, int>>& snake_positions,
            const std::pair<int, int>& food_position) const;

  /**
   * @brief Gets the width of the game map.
   * 
   * @return The width of the game map.
   */
  int get_width() const;

  /**
   * @brief Gets the height of the game map.
   * 
   * @return The height of the game map.
   */
  int get_height() const;

 private:
  // Width of the game map
  int width_;
  
  // Height of the game map
  int height_;
};

#endif  // INCLUDE_MAP_H_