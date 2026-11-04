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
#include <utility>

/**
 * @brief Represents the direction of snake movement.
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
using Point = std::pair<int, int>;

/**
 * @brief Represents the snake entity in the game.
 * 
 * The Snake class manages the snake's position, growth, and movement.
 * It provides methods to move the snake and grow its body.
 */
class Snake {
 public:
  /**
   * @brief Constructs a new Snake instance.
   * 
   * Initializes the snake with a starting position.
   * 
   * @param start_position The initial position of the snake's head.
   */
  explicit Snake(const Point& start_position);

  /**
   * @brief Moves the snake one step in the current direction.
   * 
   * Updates the snake's position by moving its head one unit in the
   * current direction. The body follows the head.
   */
  void move();

  /**
   * @brief Makes the snake grow by adding a new segment.
   * 
   * Increases the length of the snake by adding a new segment at the tail.
   * This is typically called when the snake consumes food.
   */
  void grow();

  /**
   * @brief Gets the current position of the snake's head.
   * 
   * @return The coordinates of the snake's head.
   */
  const Point& get_head() const;

  /**
   * @brief Gets the current positions of all segments of the snake.
   * 
   * @return A vector containing the coordinates of all snake segments.
   */
  const std::vector<Point>& get_body() const;

  /**
   * @brief Sets the direction of the snake's movement.
   * 
   * @param direction The new direction for the snake.
   */
  void set_direction(Direction direction);

  /**
   * @brief Gets the current direction of the snake.
   * 
   * @return The current direction of the snake.
   */
  Direction get_direction() const;

 private:
  /// @brief The current direction of the snake's movement.
  Direction direction_;
  
  /// @brief The list of points representing the snake's body segments.
  std::vector<Point> body_;
};

#endif  // INCLUDE_SNAKE_H_