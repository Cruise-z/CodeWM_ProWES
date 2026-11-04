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
 * The Snake class manages the snake's position, growth, and movement logic.
 * It provides methods for moving the snake and growing its body when it consumes food.
 */
class Snake {
 public:
  /// @brief A coordinate pair representing a position on the game grid.
  using Position = std::pair<int, int>;

  /**
   * @brief Constructs a new Snake instance.
   * 
   * Initializes the snake with a default starting position and length.
   */
  Snake();

  /**
   * @brief Moves the snake one step in the current direction.
   * 
   * Updates the snake's position by moving its head one grid cell forward
   * in the current direction, and shifts the rest of the body accordingly.
   */
  void Move();

  /**
   * @brief Increases the length of the snake by one segment.
   * 
   * This method should be called when the snake consumes food.
   * The new segment is added to the tail of the snake.
   */
  void Grow();

  /**
   * @brief Gets the current length of the snake.
   * 
   * @return size_t The number of segments in the snake.
   */
  size_t GetLength() const;

  /**
   * @brief Gets the current position of the snake's head.
   * 
   * @return Position The coordinates of the snake's head.
   */
  Position GetHeadPosition() const;

  /**
   * @brief Gets all positions occupied by the snake's body.
   * 
   * @return std::vector<Position> A vector containing all body segment positions.
   */
  std::vector<Position> GetBodyPositions() const;

 private:
  /// @brief The body segments of the snake, ordered from head to tail.
  std::vector<Position> body_;

  /// @brief The current direction of snake movement.
  enum class Direction {
    kUp,
    kDown,
    kLeft,
    kRight
  };
  
  /// @brief Current movement direction of the snake.
  Direction direction_;
};

#endif  // INCLUDE_SNAKE_H_