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
 * @brief Represents the game map and its boundaries.
 * 
 * The Map class defines the playing area for the Snake game, including
 * its dimensions and boundaries. It provides functionality for drawing
 * the map and checking if positions are within the valid playing area.
 */
class Map {
 public:
  /**
   * @brief Constructs a new Map instance with default dimensions.
   * 
   * Initializes the map with a standard size of 20x20 cells.
   */
  Map();

  /**
   * @brief Constructs a new Map instance with specified dimensions.
   * 
   * @param width The width of the map in cells.
   * @param height The height of the map in cells.
   */
  Map(int width, int height);

  /**
   * @brief Draws the current state of the game map.
   * 
   * This method outputs the visual representation of the map to the console.
   * It shows the boundaries and any game elements such as the snake and food.
   */
  void Draw() const;

  /**
   * @brief Checks if a given position is within the map boundaries.
   * 
   * @param x The x-coordinate to check.
   * @param y The y-coordinate to check.
   * @return bool True if the position is within the map, false otherwise.
   */
  bool IsValidPosition(int x, int y) const;

  /**
   * @brief Gets the width of the map.
   * 
   * @return int The width of the map in cells.
   */
  int GetWidth() const;

  /**
   * @brief Gets the height of the map.
   * 
   * @return int The height of the map in cells.
   */
  int GetHeight() const;

 private:
  // Width of the map in cells
  int width_;
  
  // Height of the map in cells
  int height_;
  
  // Default map dimensions
  static const int kDefaultWidth_;
  static const int kDefaultHeight_;
};

#endif  // INCLUDE_MAP_H_