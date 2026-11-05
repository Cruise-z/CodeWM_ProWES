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
#include <vector>

/**
 * @brief Represents the snake entity in the game.
 * 
 * The Snake class manages the snake's position, movement, and growth
 * mechanics. It provides methods to move the snake in different directions
 * and to grow its body when it consumes food.
 */
class Snake {
 public:
  /**
   * @brief Constructs a new Snake instance.
   * 
   * Initializes the snake with a default starting position and length.
   */
  Snake();

  /**
   * @brief Moves the snake in the specified direction.
   * 
   * Updates the snake's position by moving one step in the given direction.
   * The snake's body follows the head's movement.
   * 
   * @param direction A pair representing the movement vector (dx, dy)
   */
  void move(const std::pair<int, int>& direction);

  /**
   * @brief Grows the snake by adding a new segment at the tail.
   * 
   * This method is called when the snake consumes food, increasing its length
   * by one segment.
   */
  void grow();

  /**
   * @brief Gets the current position of the snake's head.
   * 
   * @return A pair representing the x and y coordinates of the snake's head
   */
  const std::pair<int, int>& getPosition() const;

  /**
   * @brief Sets the position of the snake's head.
   * 
   * @param position A pair representing the new x and y coordinates
   */
  void setPosition(const std::pair<int, int>& position);

  /**
   * @brief Gets the current length of the snake.
   * 
   * @return The number of segments in the snake's body
   */
  size_t getLength() const;

 private:
  // Snake body segments, stored as pairs of (x, y) coordinates
  std::vector<std::pair<int, int>> body_;
  
  // Current direction of movement (default is right)
  std::pair<int, int> direction_;
};

#endif  // INCLUDE_SNAKE_H_