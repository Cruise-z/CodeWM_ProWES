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

#include "Snake.h"
#include "Food.h"
#include <vector>
#include <iostream>

/**
 * @brief Map class representing the game map and its boundaries.
 * 
 * This class manages the game map dimensions, drawing functionality,
 * and boundary checking for the Snake game. The map defines the playable
 * area where the snake can move and where food can appear.
 */
class Map {
 public:
  /**
   * @brief Construct a new Map object with default dimensions.
   * 
   * Creates a map with default width and height of 20x20 cells.
   */
  Map();

  /**
   * @brief Construct a new Map object with specified dimensions.
   * 
   * @param width The width of the map in cells.
   * @param height The height of the map in cells.
   */
  Map(int width, int height);

  /**
   * @brief Destroy the Map object.
   * 
   * Default destructor.
   */
  ~Map() = default;

  /**
   * @brief Draw the current state of the game map.
   * 
   * Renders the map with the snake and food positioned on it.
   * The map is displayed using ASCII characters:
   * - 'S' represents the snake head
   * - 's' represents snake body segments
   * - 'F' represents food
   * - '.' represents empty spaces
   * 
   * @param snake The snake to render on the map.
   * @param food The food to render on the map.
   */
  void Draw(const Snake& snake, const Food& food) const;

  /**
   * @brief Check if a given point is within the map boundaries.
   * 
   * @param point The point to check.
   * @return true if the point is within the map boundaries, false otherwise.
   */
  bool IsWithinBounds(const Point& point) const;

  /**
   * @brief Get the width of the map.
   * 
   * @return int The width of the map in cells.
   */
  int GetWidth() const;

  /**
   * @brief Get the height of the map.
   * 
   * @return int The height of the map in cells.
   */
  int GetHeight() const;

 private:
  // Dimensions of the game map
  int width_;
  int height_;
  
  // Default map size
  static constexpr int kDefaultWidth = 20;
  static constexpr int kDefaultHeight = 20;
};

#endif  // INCLUDE_MAP_H_