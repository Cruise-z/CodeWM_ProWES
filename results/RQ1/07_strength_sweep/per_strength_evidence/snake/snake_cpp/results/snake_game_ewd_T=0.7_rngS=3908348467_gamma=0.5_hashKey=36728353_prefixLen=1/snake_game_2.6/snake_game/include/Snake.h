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
   * @brief Moves the snake in the current direction.
   * 
   * Updates the snake's position by one step in its current direction.
   */
  void move();

  /**
   * @brief Increases the length of the snake.
   * 
   * Called when the snake consumes food to grow its body.
   */
  void grow();

  /**
   * @brief Sets the current direction of the snake.
   * 
   * @param dx Change in x coordinate for the next move
   * @param dy Change in y coordinate for the next move
   */
  void setDirection(int dx, int dy);

  /**
   * @brief Gets the current position of the snake's head.
   * 
   * @return The head position as a pair of integers
   */
  Position getPosition() const;

  /**
   * @brief Sets the position of the snake's head.
   * 
   * @param pos New head position
   */
  void setPosition(const Position& pos);

  /**
   * @brief Gets the current length of the snake.
   * 
   * @return The number of segments in the snake
   */
  size_t getLength() const;

  /**
   * @brief Gets all positions of the snake's body.
   * 
   * @return Vector containing all body segment positions
   */
  Positions getPositions() const;

 private:
  /// The snake's body segments, stored as positions
  Positions body_;
  
  /// Current direction of movement (delta x, delta y)
  Position direction_;
};

#endif  // INCLUDE_SNAKE_H_