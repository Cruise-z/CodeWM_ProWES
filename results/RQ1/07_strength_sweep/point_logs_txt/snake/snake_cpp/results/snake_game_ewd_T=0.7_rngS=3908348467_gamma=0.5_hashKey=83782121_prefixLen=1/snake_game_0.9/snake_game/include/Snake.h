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
 * The Snake class handles the snake's movement, growth, and position tracking.
 * It provides methods to move the snake in different directions and to grow
 * when it consumes food.
 */
class Snake {
 public:
  /// @brief Type alias for position coordinates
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
   * Updates the snake's position based on its current direction.
   * The head moves forward while the tail follows.
   */
  void Move();

  /**
   * @brief Makes the snake grow by one segment.
   * 
   * Increases the snake's length by adding a new segment at the tail.
   * This is typically called when the snake consumes food.
   */
  void Grow();

  /**
   * @brief Sets the snake's current position.
   * 
   * @param position New position for the snake's head
   */
  void SetPosition(const Position& position);

  /**
   * @brief Gets the snake's current position.
   * 
   * @return Current position of the snake's head
   */
  Position GetPosition() const;

 private:
  /// @brief The snake's body segments represented as positions
  std::vector<Position> body_;
  
  /// @brief Current direction of snake movement
  enum class Direction {
    UP,
    DOWN,
    LEFT,
    RIGHT
  };
  
  /// @brief Current movement direction
  Direction direction_;
};

#endif  // INCLUDE_SNAKE_H_