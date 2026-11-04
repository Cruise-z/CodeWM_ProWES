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
 * The Snake class manages the snake's position, movement, and growth behavior.
 * It provides methods for moving the snake and growing its body when food is consumed.
 */
class Snake {
 public:
  /// @brief Type alias for a coordinate pair (x, y)
  using Position = std::pair<int, int>;
  
  /// @brief Type alias for a list of positions representing the snake body
  using Body = std::vector<Position>;

  /**
   * @brief Constructs a new Snake instance.
   * 
   * Initializes the snake with a default starting position and length.
   */
  Snake();

  /**
   * @brief Moves the snake one step in its current direction.
   * 
   * Updates the snake's body by adding a new head position and removing the tail,
   * effectively moving the snake forward.
   */
  void Move();

  /**
   * @brief Grows the snake by adding a new segment at the tail.
   * 
   * This method should be called when the snake consumes food to increase its length.
   */
  void Grow();

  /**
   * @brief Gets the current position of the snake's head.
   * 
   * @return Position The current head position of the snake
   */
  Position GetHeadPosition() const;

  /**
   * @brief Gets the complete body of the snake.
   * 
   * @return Body The vector of positions representing the snake's body
   */
  Body GetBody() const;

  /**
   * @brief Checks if the snake has collided with itself.
   * 
   * @return true if the snake's head has intersected with any part of its body
   * @return false otherwise
   */
  bool IsSelfCollision() const;

 private:
  /// @brief The body segments of the snake
  Body body_;
  
  /// @brief Current direction of snake movement
  enum class Direction {
    UP,
    DOWN,
    LEFT,
    RIGHT
  };
  
  /// @brief Current movement direction of the snake
  Direction direction_;
};

#endif  // INCLUDE_SNAKE_H_