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

#include <utility>

/**
 * @brief Enum class representing the four possible directions for snake movement.
 */
enum class Direction {
  UP,
  DOWN,
  LEFT,
  RIGHT
};

/**
 * @brief Structure to represent a 2D point with integer coordinates.
 */
struct Point {
  int x;
  int y;
  
  /**
   * @brief Construct a new Point object with default coordinates (0, 0).
   */
  Point() : x(0), y(0) {}
  
  /**
   * @brief Construct a new Point object with specified coordinates.
   * 
   * @param x The x-coordinate.
   * @param y The y-coordinate.
   */
  Point(int x, int y) : x(x), y(y) {}
};

/**
 * @brief Snake class representing the player's snake in the game.
 * 
 * This class manages the snake's position, growth, and movement logic.
 * The snake starts with a single segment at position (5, 5).
 */
class Snake {
 public:
  /**
   * @brief Construct a new Snake object.
   * 
   * Initializes the snake with a single segment at position (5, 5).
   */
  Snake();

  /**
   * @brief Destroy the Snake object.
   * 
   * Default destructor.
   */
  ~Snake() = default;

  /**
   * @brief Move the snake in the specified direction.
   * 
   * Updates the snake's head position based on the given direction.
   * The body segments follow the head in the next frame.
   * 
   * @param direction The direction to move the snake.
   */
  void Move(Direction direction);

  /**
   * @brief Grow the snake by adding a new segment at the tail.
   * 
   * This method should be called when the snake consumes food.
   */
  void Grow();

  /**
   * @brief Get the current position of the snake's head.
   * 
   * @return Point The current position of the snake's head.
   */
  Point GetPosition() const;

 private:
  // The snake is represented as a list of points (segments)
  // For simplicity, we'll store just the head position here
  // In a more complex implementation, this could be a vector of Points
  Point head_position_;
  Direction current_direction_;
};

#endif  // INCLUDE_SNAKE_H_