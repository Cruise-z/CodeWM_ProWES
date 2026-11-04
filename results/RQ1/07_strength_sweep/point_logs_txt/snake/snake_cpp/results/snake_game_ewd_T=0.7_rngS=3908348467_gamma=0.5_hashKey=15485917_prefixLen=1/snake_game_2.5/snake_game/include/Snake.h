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
#include <vector>

// Forward declaration to avoid circular dependency
class Map;

/**
 * @brief Direction enum for snake movement
 */
enum class Direction {
    UP,
    DOWN,
    LEFT,
    RIGHT
};

/**
 * @brief Represents the snake entity in the game.
 * 
 * The Snake class manages the snake's position, growth, and movement logic.
 * It tracks the snake's body segments and provides methods for moving and
 * growing the snake.
 */
class Snake {
 public:
  /**
   * @brief Constructs a new Snake instance.
   * 
   * Initializes the snake with a starting position.
   * 
   * @param initial_position The initial position of the snake's head
   */
  explicit Snake(std::pair<int, int> initial_position);

  /**
   * @brief Moves the snake in the specified direction.
   * 
   * Updates the snake's position by moving its head in the given direction.
   * The rest of the body follows the head.
   * 
   * @param direction The direction to move the snake
   */
  void move(Direction direction);

  /**
   * @brief Grows the snake by adding a new segment at the tail.
   * 
   * This method is typically called when the snake consumes food.
   */
  void grow();

  /**
   * @brief Gets the current position of the snake's head.
   * 
   * @return The coordinates of the snake's head as a pair (x, y)
   */
  std::pair<int, int> getHeadPosition() const;

  /**
   * @brief Gets all positions of the snake's body segments.
   * 
   * @return A vector of pairs representing each body segment's coordinates
   */
  std::vector<std::pair<int, int>> getBodySegments() const;

  /**
   * @brief Checks if the snake has collided with itself.
   * 
   * @return true if the snake's head has collided with any body segment, false otherwise
   */
  bool isSelfCollided() const;

 private:
  /// @brief The snake's body segments, where the first element is the head
  std::vector<std::pair<int, int>> body_;

  /// @brief The direction the snake is currently moving
  Direction current_direction_;
};

#endif  // INCLUDE_SNAKE_H_