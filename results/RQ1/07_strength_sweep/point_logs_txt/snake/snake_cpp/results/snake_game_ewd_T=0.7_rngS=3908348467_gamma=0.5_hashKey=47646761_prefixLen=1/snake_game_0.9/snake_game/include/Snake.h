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
 * It maintains the snake's body segments and provides methods for moving
 * and growing the snake.
 */
class Snake {
 public:
  /**
   * @brief Constructs a new Snake instance.
   * 
   * @param head Initial position of the snake's head.
   * @param direction Initial direction of the snake's movement.
   */
  Snake(const Point& head, Direction direction);

  /**
   * @brief Moves the snake one step in its current direction.
   * 
   * Updates the snake's position by adding a new head segment and removing
   * the tail segment to simulate movement.
   */
  void Move();

  /**
   * @brief Grows the snake by adding a new head segment.
   * 
   * This method is called when the snake consumes food, extending its body
   * by one segment at the head position.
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
   * @return A vector containing all body segments including the head.
   */
  const std::vector<Point>& GetBody() const;

  /**
   * @brief Gets the current direction of the snake.
   * 
   * @return The direction in which the snake is currently moving.
   */
  Direction GetDirection() const;

  /**
   * @brief Changes the direction of the snake.
   * 
   * @param new_direction The new direction to set for the snake.
   */
  void SetDirection(Direction new_direction);

 private:
  std::vector<Point> body_;
  Direction direction_;
};

#endif  // INCLUDE_SNAKE_H_