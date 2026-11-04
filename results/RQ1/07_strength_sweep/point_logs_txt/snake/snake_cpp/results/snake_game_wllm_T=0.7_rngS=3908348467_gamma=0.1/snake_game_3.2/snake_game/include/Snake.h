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
#include <cstdint>

/**
 * @brief Represents a direction in which the snake can move.
 */
enum class Direction : int8_t {
  UP = 0,
  DOWN = 1,
  LEFT = 2,
  RIGHT = 3
};

/**
 * @brief Represents a point on the game grid.
 */
struct Point {
  int16_t x;
  int16_t y;
  
  /**
   * @brief Default constructor initializes to (0, 0).
   */
  Point() : x(0), y(0) {}
  
  /**
   * @brief Constructor with explicit coordinates.
   * @param x_coord X coordinate
   * @param y_coord Y coordinate
   */
  Point(int16_t x_coord, int16_t y_coord) : x(x_coord), y(y_coord) {}
};

/**
 * @brief Represents the snake entity in the game.
 * 
 * The snake has a position, direction, and can grow when consuming food.
 */
class Snake {
 public:
  /**
   * @brief Constructs a new Snake instance.
   * 
   * Initializes the snake with a default starting position and direction.
   */
  Snake();

  /**
   * @brief Moves the snake one step in its current direction.
   * 
   * Updates the snake's head position based on its current direction.
   */
  void Move();

  /**
   * @brief Makes the snake grow by adding a new segment at the tail.
   * 
   * This method should be called when the snake consumes food.
   */
  void Grow();

  /**
   * @brief Sets the direction the snake is moving.
   * 
   * @param direction New direction for the snake
   */
  void SetDirection(Direction direction);

  /**
   * @brief Gets the current direction of the snake.
   * 
   * @return Current direction of the snake
   */
  Direction GetDirection() const;

  /**
   * @brief Gets the current head position of the snake.
   * 
   * @return Position of the snake's head
   */
  Point GetPosition() const;

  /**
   * @brief Gets the full body of the snake.
   * 
   * @return Vector containing all points that make up the snake's body
   */
  std::vector<Point> GetBody() const;

 private:
  /// The snake's body segments, stored as Points
  std::vector<Point> body_;
  
  /// The current direction the snake is moving
  Direction direction_;
  
  /// The snake's head position
  Point head_position_;
};

#endif  // INCLUDE_SNAKE_H_