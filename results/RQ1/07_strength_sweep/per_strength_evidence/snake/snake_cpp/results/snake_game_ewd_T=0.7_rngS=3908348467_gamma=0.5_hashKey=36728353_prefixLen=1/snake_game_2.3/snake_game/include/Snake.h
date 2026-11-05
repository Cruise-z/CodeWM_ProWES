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
 * @brief Represents a point on the game grid.
 */
using Position = std::pair<int, int>;

/**
 * @brief Represents the snake entity in the game.
 * 
 * The snake has a head position and a body consisting of multiple positions.
 * It can move in a specified direction and grow when it consumes food.
 */
class Snake {
 public:
  /**
   * @brief Constructs a new Snake instance.
   * 
   * Initializes the snake with a starting head position.
   * 
   * @param head_position The initial position of the snake's head.
   */
  explicit Snake(const Position& head_position);

  /**
   * @brief Moves the snake in the current direction.
   * 
   * Updates the snake's position by moving its head one step forward
   * in the current direction. The body follows the head.
   */
  void move();

  /**
   * @brief Makes the snake grow by adding a new segment at the tail.
   * 
   * This method is typically called when the snake consumes food.
   */
  void grow();

  /**
   * @brief Sets the direction for the snake's next move.
   * 
   * @param direction The new direction to set for the snake.
   */
  void set_direction(Direction direction);

  /**
   * @brief Gets the current head position of the snake.
   * 
   * @return The position of the snake's head.
   */
  Position get_head() const;

  /**
   * @brief Gets the current body segments of the snake.
   * 
   * @return A vector containing all body segment positions.
   */
  std::vector<Position> get_body() const;

 private:
  /// The current direction of the snake's movement
  Direction direction_;

  /// The snake's body segments, where the first element is the head
  std::vector<Position> body_;
};

#endif  // INCLUDE_SNAKE_H_