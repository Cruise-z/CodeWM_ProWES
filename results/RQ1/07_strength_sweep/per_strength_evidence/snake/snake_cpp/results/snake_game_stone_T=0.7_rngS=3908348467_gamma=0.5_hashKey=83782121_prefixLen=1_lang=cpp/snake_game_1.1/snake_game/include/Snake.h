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
 * It provides methods to move the snake in different directions and grow its body
 * when consuming food.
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
   * Updates the snake's body positions by moving the head forward and
   * shifting all other segments accordingly.
   */
  void Move();

  /**
   * @brief Grows the snake by adding a new segment at the tail.
   * 
   * This method is called when the snake consumes food, extending its body
   * by one segment.
   */
  void Grow();

  /**
   * @brief Gets the current position of the snake's head.
   * 
   * @return Position The coordinates of the snake's head
   */
  Position GetHeadPosition() const;

  /**
   * @brief Gets the current body segments of the snake.
   * 
   * @return Body The vector of position coordinates representing the snake's body
   */
  Body GetBody() const;

  /**
   * @brief Sets the direction of the snake's movement.
   * 
   * @param dx Change in x-coordinate for the next move
   * @param dy Change in y-coordinate for the next move
   */
  void SetDirection(int dx, int dy);

 private:
  /// @brief The body segments of the snake
  Body body_;
  
  /// @brief The current direction of movement (delta x, delta y)
  std::pair<int, int> direction_;
  
  /// @brief Default starting position for the snake
  static const Position kDefaultStartPosition;
  
  /// @brief Default starting length of the snake
  static const size_t kDefaultLength;
};

#endif  // INCLUDE_SNAKE_H_