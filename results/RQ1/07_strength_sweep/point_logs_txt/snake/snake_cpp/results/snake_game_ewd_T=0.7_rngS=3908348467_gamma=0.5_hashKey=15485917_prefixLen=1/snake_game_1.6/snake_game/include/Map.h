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
 * The Map class defines the game area, including its dimensions and
 * boundary constraints. It provides functionality to check if positions
 * are within the map boundaries and to draw the map.
 */
class Map {
 public:
  /**
   * @brief Constructs a new Map instance.
   * 
   * Initializes the map with specified width and height dimensions.
   * 
   * @param width The width of the map (default: 20)
   * @param height The height of the map (default: 20)
   */
  Map(int width = 20, int height = 20);

  /**
   * @brief Draws the current state of the map.
   * 
   * This method could be used to render the map to a display or log
   * its current state for debugging purposes.
   */
  void draw() const;

  /**
   * @brief Checks if a given position is within the map boundaries.
   * 
   * @param position A pair representing the x and y coordinates to check
   * @return true if the position is within the map, false otherwise
   */
  bool isValidPosition(const std::pair<int, int>& position) const;

  /**
   * @brief Gets the width of the map.
   * 
   * @return The width of the map
   */
  int getWidth() const;

  /**
   * @brief Gets the height of the map.
   * 
   * @return The height of the map
   */
  int getHeight() const;

 private:
  // Dimensions of the map
  int width_;
  int height_;
};

#endif  // INCLUDE_MAP_H_