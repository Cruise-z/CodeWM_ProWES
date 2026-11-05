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
 * It provides methods for moving the snake and growing its body when it eats food.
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
   * @brief Moves the snake one step in its current direction.
   * 
   * Updates the snake's head position based on its current direction.
   * The rest of the body follows the head.
   */
  void move();

  /**
   * @brief Grows the snake by adding a new segment at the tail.
   * 
   * This method is called when the snake consumes food, increasing its length.
   */
  void grow();

  /**
   * @brief Sets the snake's current direction.
   * 
   * @param dx Change in x-coordinate for the next move
   * @param dy Change in y-coordinate for the next move
   */
  void setDirection(int dx, int dy);

  /**
   * @brief Gets the current head position of the snake.
   * 
   * @return std::pair<int, int> The x and y coordinates of the snake's head
   */
  std::pair<int, int> getPosition() const;

  /**
   * @brief Sets the snake's head position.
   * 
   * @param x The new x-coordinate for the snake's head
   * @param y The new y-coordinate for the snake's head
   */
  void setPosition(int x, int y);

  /**
   * @brief Gets the current length of the snake.
   * 
   * @return size_t The number of segments in the snake's body
   */
  size_t getLength() const;

 private:
  // Snake body segments stored as (x, y) coordinates
  std::vector<std::pair<int, int>> body_;
  
  // Current movement direction (dx, dy)
  std::pair<int, int> direction_;
};

#endif  // INCLUDE_SNAKE_H_