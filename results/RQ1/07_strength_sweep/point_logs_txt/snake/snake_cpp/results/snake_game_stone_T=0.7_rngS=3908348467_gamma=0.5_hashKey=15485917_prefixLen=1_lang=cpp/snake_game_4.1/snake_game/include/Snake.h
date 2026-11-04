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
 * This class manages the snake's position, length, and movement logic.
 * It provides methods for moving the snake and growing its body when it
 * consumes food.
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
   * Updates the snake's head position based on its current direction.
   * The rest of the body follows the head in the next frame.
   */
  void Move();

  /**
   * @brief Grows the snake by adding a new segment at the tail.
   * 
   * This method is typically called when the snake consumes food.
   * It increases the snake's total length by one segment.
   */
  void Grow();

  /**
   * @brief Sets the current direction of the snake.
   * 
   * @param direction The new direction for the snake (e.g., up, down, left, right).
   */
  void SetDirection(const Position& direction);

  /**
   * @brief Gets the current position of the snake's head.
   * 
   * @return The head position as a coordinate pair.
   */
  Position GetHeadPosition() const;

  /**
   * @brief Gets the current length of the snake.
   * 
   * @return The number of segments in the snake.
   */
  size_t GetLength() const;

  /**
   * @brief Gets the positions of all segments of the snake.
   * 
   * @return A vector containing all positions of the snake's body segments.
   */
  std::vector<Position> GetBody() const;

 private:
  /// @brief The current direction of the snake's movement.
  Position direction_;

  /// @brief The list of positions representing the snake's body segments.
  std::vector<Position> body_;

  /// @brief The initial length of the snake.
  static constexpr size_t kInitialLength = 3;
};

#endif  // INCLUDE_SNAKE_H_