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
 * @brief Enum representing possible directions for snake movement.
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
 * The Snake class manages the snake's position, direction, and growth behavior.
 * It provides methods for moving the snake and growing its body.
 */
class Snake {
 public:
  /**
   * @brief Constructs a new Snake instance.
   * 
   * Initializes the snake at the starting position (0, 0) facing right.
   */
  Snake();

  /**
   * @brief Moves the snake one step in its current direction.
   * 
   * Updates the snake's position based on its current direction.
   * The snake's body follows behind its head.
   */
  void Move();

  /**
   * @brief Grows the snake by adding a new segment at the tail.
   * 
   * This method is called when the snake consumes food, extending its length.
   */
  void Grow();

  /**
   * @brief Gets the current position of the snake's head.
   * 
   * @return std::pair<int, int> The x and y coordinates of the snake's head.
   */
  std::pair<int, int> GetPosition() const;

  /**
   * @brief Sets the direction of the snake's movement.
   * 
   * @param direction The new direction for the snake.
   */
  void SetDirection(Direction direction);

 private:
  // Snake's current position (head)
  std::pair<int, int> position_;
  
  // Snake's current direction of movement
  Direction direction_;
  
  // Snake's body segments (excluding head)
  std::vector<std::pair<int, int>> body_;
};

#endif  // INCLUDE_SNAKE_H_