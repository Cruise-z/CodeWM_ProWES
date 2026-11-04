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
 * @brief Represents the snake entity in the Snake game.
 * 
 * The Snake class manages the snake's position, movement, and growth behavior.
 * It encapsulates the logic for moving the snake in response to player input
 * and growing when it consumes food.
 */
class Snake {
 public:
  /// @brief Type alias for position coordinates
  using Position = std::pair<int, int>;
  
  /// @brief Type alias for snake body segments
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
   * Called when the snake consumes food. Increases the snake's length by one segment.
   */
  void Grow();

  /**
   * @brief Gets the current position of the snake's head.
   * 
   * @return Position The coordinates of the snake's head
   */
  Position GetHeadPosition() const;

  /**
   * @brief Gets the complete body of the snake.
   * 
   * @return Body The vector of positions representing the snake's body segments
   */
  Body GetBody() const;

  /**
   * @brief Sets the direction the snake should move next.
   * 
   * @param dx Change in x coordinate for next move
   * @param dy Change in y coordinate for next move
   */
  void SetDirection(int dx, int dy);

 private:
  /// @brief The body segments of the snake
  Body body_;
  
  /// @brief The direction the snake is currently moving (dx, dy)
  std::pair<int, int> direction_;
  
  /// @brief Default starting position for the snake
  static const Position kDefaultStartPosition;
  
  /// @brief Default starting length of the snake
  static const size_t kDefaultLength;
  
  /// @brief Default movement direction (right)
  static const std::pair<int, int> kDefaultDirection;
};

#endif  // INCLUDE_SNAKE_H_