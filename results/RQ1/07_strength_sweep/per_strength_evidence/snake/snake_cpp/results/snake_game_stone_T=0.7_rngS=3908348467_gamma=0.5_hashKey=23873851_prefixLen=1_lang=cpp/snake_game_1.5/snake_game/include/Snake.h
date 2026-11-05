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

/**
 * @brief Represents the snake entity in the game.
 * 
 * The Snake class manages the snake's position, movement, and growth.
 * It provides methods for moving the snake in different directions and
 * growing the snake when it consumes food.
 */
class Snake {
 public:
  /**
   * @brief Constructs a new Snake object.
   * 
   * Initializes the snake with a default starting position.
   */
  Snake();

  /**
   * @brief Moves the snake in the specified direction.
   * 
   * Updates the snake's position based on the given direction.
   * Valid directions are 'u' (up), 'd' (down), 'l' (left), 'r' (right).
   * 
   * @param direction The direction to move the snake ('u', 'd', 'l', 'r')
   */
  void move(char direction);

  /**
   * @brief Makes the snake grow by adding a new segment.
   * 
   * Increases the snake's length by adding a new segment at the tail.
   */
  void grow();

  /**
   * @brief Gets the x-coordinate of the snake's head.
   * 
   * @return int The x-coordinate of the snake's head
   */
  int get_head_x() const;

  /**
   * @brief Gets the y-coordinate of the snake's head.
   * 
   * @return int The y-coordinate of the snake's head
   */
  int get_head_y() const;

 private:
  int head_x_;  ///< The x-coordinate of the snake's head
  int head_y_;  ///< The y-coordinate of the snake's head
};

#endif  // INCLUDE_SNAKE_H_