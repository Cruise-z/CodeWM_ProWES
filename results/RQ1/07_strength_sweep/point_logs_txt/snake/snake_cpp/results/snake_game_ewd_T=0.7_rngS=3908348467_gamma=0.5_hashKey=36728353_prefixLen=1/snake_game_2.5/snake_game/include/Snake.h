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
 * @brief Represents the snake entity in the game.
 * 
 * The Snake class manages the snake's position, length, and movement logic.
 */
class Snake {
 public:
  /// Type alias for a coordinate pair (x, y)
  using Position = std::pair<int, int>;
  
  /// Type alias for a list of positions
  using Positions = std::vector<Position>;

  /**
   * @brief Constructs a new Snake instance.
   * 
   * Initializes the snake with a default starting position and length.
   */
  Snake();

  /**
   * @brief Moves the snake in the specified direction.
   * 
   * Updates the snake's position by moving it one step in the given direction.
   * The snake's body follows its head.
   * 
   * @param direction The direction to move (e.g., up, down, left, right)
   */
  void move(const Position& direction);

  /**
   * @brief Increases the length of the snake.
   * 
   * Called when the snake consumes food. This increases the snake's length
   * by one segment.
   */
  void grow();

  /**
   * @brief Gets the current position of the snake's head.
   * 
   * @return The position of the snake's head
   */
  Position getHeadPosition() const;

  /**
   * @brief Gets the current length of the snake.
   * 
   * @return The number of segments in the snake
   */
  size_t getLength() const;

  /**
   * @brief Sets the position of the snake's head.
   * 
   * @param position The new head position
   */
  void setPosition(const Position& position);

  /**
   * @brief Gets all positions occupied by the snake.
   * 
   * @return Vector containing all snake segment positions
   */
  Positions getPositions() const;

 private:
  /// The list of positions occupied by the snake segments
  Positions positions_;
  
  /// The direction the snake is currently moving
  Position direction_;
};

#endif  // INCLUDE_SNAKE_H_