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

// Forward declaration to avoid circular dependency
class Map;

/**
 * @brief Direction enum for snake movement.
 */
enum class Direction {
  kUp,
  kDown,
  kLeft,
  kRight
};

/**
 * @brief Snake class represents the snake in the game.
 *
 * This class manages the snake's position, growth, and movement.
 */
class Snake {
 public:
  /**
   * @brief Construct a new Snake object.
   *
   * Initializes the snake with a default starting position.
   */
  Snake();

  /**
   * @brief Get the current position of the snake.
   *
   * @return std::vector<std::pair<int, int>> Vector of positions representing
   *         the snake's body segments.
   */
  const std::vector<std::pair<int, int>>& GetPosition() const;

  /**
   * @brief Move the snake in the specified direction.
   *
   * Updates the snake's position based on the given direction.
   *
   * @param direction The direction to move the snake.
   */
  void Move(Direction direction);

  /**
   * @brief Grow the snake by adding a new segment at the tail.
   *
   * This method should be called when the snake eats food.
   */
  void Grow();

 private:
  /// The body segments of the snake
  std::vector<std::pair<int, int>> body_;
  
  /// The direction the snake is currently moving
  Direction direction_;
};

#endif  // INCLUDE_SNAKE_H_