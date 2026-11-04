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
 * @brief Represents the game map and boundaries in the Snake game.
 * 
 * The Map class manages the game boundaries and provides functionality
 * for drawing the game map. It defines the playable area where the snake
 * and food exist.
 */
class Map {
 public:
  /// @brief Type alias for position coordinates
  using Position = std::pair<int, int>;

  /// @brief Type alias for map dimensions
  using Dimensions = std::pair<int, int>;

  /**
   * @brief Constructs a new Map instance.
   * 
   * Initializes the game map with default dimensions.
   */
  Map();

  /**
   * @brief Draws the current game map.
   * 
   * Renders the game map to the display, showing boundaries and any
   * relevant game elements. In a console-based implementation, this might
   * print characters to represent the map.
   */
  void Draw() const;

  /**
   * @brief Gets the dimensions of the game map.
   * 
   * @return Dimensions The width and height of the game map
   */
  Dimensions GetDimensions() const;

  /**
   * @brief Checks if a given position is within the map boundaries.
   * 
   * @param position The position to check
   * @return true if the position is inside the map, false otherwise
   */
  bool IsWithinBounds(const Position& position) const;

  /**
   * @brief Checks if a given position is occupied by the snake.
   * 
   * @param position The position to check
   * @return true if the position is occupied by the snake, false otherwise
   */
  bool IsSnakeOccupying(const Position& position) const;

  /**
   * @brief Checks if a given position is occupied by food.
   * 
   * @param position The position to check
   * @return true if the position is occupied by food, false otherwise
   */
  bool IsFoodOccupying(const Position& position) const;

 private:
  /// @brief The width of the game map
  static const int kDefaultWidth;
  
  /// @brief The height of the game map
  static const int kDefaultHeight;
  
  /// @brief The dimensions of the game map
  Dimensions dimensions_;
};

#endif  // INCLUDE_MAP_H_