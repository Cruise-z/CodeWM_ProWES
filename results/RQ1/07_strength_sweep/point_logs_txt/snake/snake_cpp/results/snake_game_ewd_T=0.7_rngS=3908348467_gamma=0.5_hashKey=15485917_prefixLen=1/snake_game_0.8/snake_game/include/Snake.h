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

#ifndef INCLUDE_SNAKE_H_
#define INCLUDE_SNAKE_H_

#include <vector>
#include "Map.h"

/**
 * @brief Direction enumeration for snake movement.
 */
enum class Direction {
    UP,
    DOWN,
    LEFT,
    RIGHT
};

/**
 * @brief Represents a point in 2D space.
 */
struct Point {
    int x;
    int y;
    
    /**
     * @brief Default constructor initializes point to (0, 0).
     */
    Point() : x(0), y(0) {}
    
    /**
     * @brief Constructor with explicit coordinates.
     * 
     * @param x X coordinate
     * @param y Y coordinate
     */
    Point(int x, int y) : x(x), y(y) {}
};

/**
 * @brief Represents the snake entity in the game.
 * 
 * The Snake class handles the snake's movement, growth, and position tracking.
 * It provides methods to move the snake in a given direction and grow its body
 * when it consumes food.
 */
class Snake {
 public:
  /**
   * @brief Constructs a new Snake instance.
   * 
   * Initializes the snake with a default starting position and length.
   */
  Snake();

  /**
   * @brief Moves the snake in the specified direction.
   * 
   * Updates the snake's head position based on the current direction.
   * The body follows the head in the next update cycle.
   * 
   * @param direction The direction to move the snake
   */
  void move(Direction direction);

  /**
   * @brief Grows the snake by adding a new segment at the tail.
   * 
   * This method should be called when the snake consumes food to increase its length.
   */
  void grow();

  /**
   * @brief Gets the current position of the snake's head.
   * 
   * @return Point representing the head position
   */
  Point getPosition() const;

  /**
   * @brief Gets the current positions of all segments of the snake.
   * 
   * @return vector<Point> containing all segment positions
   */
  std::vector<Point> getPositions() const;

  /**
   * @brief Sets the position of the snake's head.
   * 
   * @param position New head position
   */
  void setPosition(const Point& position);

 private:
  /// @brief Vector storing all positions of the snake segments.
  std::vector<Point> positions_;

  /// @brief Current direction of snake movement.
  Direction direction_;
};

#endif  // INCLUDE_SNAKE_H_