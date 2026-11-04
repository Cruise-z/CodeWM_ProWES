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
 * It provides methods for moving the snake and growing its body when it eats food.
 */
class Snake {
 public:
  /// Type alias for a coordinate pair (x, y)
  using Position = std::pair<int, int>;
  
  /// Type alias for a vector of positions representing the snake body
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
   * Updates the snake's body positions to reflect movement. The head moves
   * according to the current direction, and the tail follows.
   */
  void move();

  /**
   * @brief Grows the snake by adding a new segment to its body.
   * 
   * Called when the snake consumes food. Adds a new segment at the tail
   * of the snake, effectively increasing its length.
   */
  void grow();

  /**
   * @brief Gets the current position of the snake's head.
   * 
   * @return Position The coordinates of the snake's head
   */
  Position get_head_position() const;

  /**
   * @brief Gets the current body segments of the snake.
   * 
   * @return Body A vector containing all body segment positions
   */
  Body get_body() const;

 private:
  Body body_;             ///< The body segments of the snake
  Position direction_;    ///< The current movement direction of the snake
  static constexpr int kDefaultLength = 3;  ///< Default initial length of the snake
  static constexpr int kDefaultX = 10;      ///< Default initial x-coordinate
  static constexpr int kDefaultY = 10;      ///< Default initial y-coordinate
};

#endif  // INCLUDE_SNAKE_H_