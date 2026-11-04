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
 * @brief Represents a point in the game grid.
 */
using Point = std::pair<int, int>;

/**
 * @brief Represents the snake entity in the game.
 * 
 * The Snake class handles the snake's position, movement, and growth logic.
 */
class Snake {
 public:
  /**
   * @brief Constructs a new Snake instance.
   * 
   * @param initial_position The starting position of the snake's head.
   */
  explicit Snake(const Point& initial_position);

  /**
   * @brief Moves the snake in the specified direction.
   * 
   * Updates the snake's position by moving its head in the given direction.
   * The body follows the head's movement.
   * 
   * @param direction The direction to move the snake.
   */
  void Move(Direction direction);

  /**
   * @brief Increases the length of the snake by one segment.
   * 
   * This method should be called when the snake consumes food.
   */
  void Grow();

  /**
   * @brief Gets the current position of the snake's head.
   * 
   * @return The coordinates of the snake's head.
   */
  const Point& GetHead() const;

  /**
   * @brief Gets all segments of the snake's body.
   * 
   * @return A vector containing all positions of the snake's body segments.
   */
  const std::vector<Point>& GetBody() const;

 private:
  // The snake's body segments, where the first element is the head
  std::vector<Point> body_;
};

#endif  // INCLUDE_SNAKE_H_