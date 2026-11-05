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
 * The Snake class manages the snake's position, direction, and growth behavior.
 * It provides methods for moving the snake and growing its body when it consumes food.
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
   * Updates the snake's head position and shifts the body segments accordingly.
   * The tail segment is removed to maintain constant length unless Grow() is called.
   */
  void Move();

  /**
   * @brief Grows the snake by adding a new segment at the tail.
   * 
   * This method should be called when the snake consumes food.
   * The new segment is added at the current tail position.
   */
  void Grow();

  /**
   * @brief Gets the current head position of the snake.
   * 
   * @return The head position as a Point.
   */
  const Point& GetHead() const;

  /**
   * @brief Gets the current direction of the snake.
   * 
   * @return The direction as a Direction enum value.
   */
  Direction GetDirection() const;

  /**
   * @brief Sets the direction of the snake.
   * 
   * @param direction New direction for the snake.
   */
  void SetDirection(Direction direction);

  /**
   * @brief Gets all body segments of the snake.
   * 
   * @return Vector of Points representing each body segment.
   */
  const std::vector<Point>& GetBody() const;

 private:
  /// The head position of the snake
  Point head_;
  
  /// The direction the snake is currently moving
  Direction direction_;
  
  /// All body segments of the snake, including head
  std::vector<Point> body_;
};

#endif  // INCLUDE_SNAKE_H_