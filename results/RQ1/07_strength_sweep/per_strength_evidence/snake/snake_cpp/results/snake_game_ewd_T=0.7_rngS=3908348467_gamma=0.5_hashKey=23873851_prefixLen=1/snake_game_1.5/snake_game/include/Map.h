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
 * @brief Represents a 2D position coordinate.
 */
struct Position {
  int x;  ///< X coordinate
  int y;  ///< Y coordinate
  
  /**
   * @brief Default constructor initializing position to (0, 0).
   */
  Position() : x(0), y(0) {}
  
  /**
   * @brief Constructor with explicit coordinates.
   * 
   * @param x_coord X coordinate
   * @param y_coord Y coordinate
   */
  Position(int x_coord, int y_coord) : x(x_coord), y(y_coord) {}
};

/**
 * @brief Represents the directions the snake can move.
 */
enum class Direction {
  UP,     ///< Move upward
  DOWN,   ///< Move downward
  LEFT,   ///< Move leftward
  RIGHT   ///< Move rightward
};

/**
 * @brief Represents the game map and its boundaries.
 * 
 * The Map class defines the playing area for the snake game, including
 * its dimensions and boundaries. It provides functionality for drawing
 * the map and checking if positions are within the valid playing area.
 */
class Map {
 public:
  /**
   * @brief Constructs a new Map instance with specified dimensions.
   * 
   * @param width The width of the map in grid units
   * @param height The height of the map in grid units
   */
  Map(int width = 20, int height = 20);

  /**
   * @brief Draws the current state of the game map.
   * 
   * This method renders the map, including boundaries and any game elements
   * that need to be displayed. In a console-based implementation, this might
   * print characters representing different elements.
   */
  void draw() const;

  /**
   * @brief Checks if a given position is within the map boundaries.
   * 
   * @param position The position to check
   * @return true if the position is valid (within map boundaries), false otherwise
   */
  bool is_valid_position(const Position& position) const;

  /**
   * @brief Gets the width of the map.
   * 
   * @return int The width in grid units
   */
  int get_width() const;

  /**
   * @brief Gets the height of the map.
   * 
   * @return int The height in grid units
   */
  int get_height() const;

 private:
  int width_;   ///< Width of the map in grid units
  int height_;  ///< Height of the map in grid units
};

#endif  // INCLUDE_MAP_H_