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
 * It provides methods for moving the snake and growing it when it consumes food.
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
   * Updates the snake's position by moving its head one unit forward
   * in the current direction while maintaining the body segments.
   */
  void move();

  /**
   * @brief Grows the snake by adding a new segment at the tail.
   * 
   * This method is called when the snake consumes food, extending its length
   * by one segment at the end of its body.
   */
  void grow();

  /**
   * @brief Gets the current position of the snake's head.
   * 
   * @return std::pair<int, int> The x and y coordinates of the snake's head
   */
  std::pair<int, int> get_head_position() const;

  /**
   * @brief Gets the current length of the snake.
   * 
   * @return size_t The number of segments in the snake
   */
  size_t get_length() const;

  /**
   * @brief Sets the direction for the snake's next move.
   * 
   * @param dx Change in x coordinate for the next move
   * @param dy Change in y coordinate for the next move
   */
  void set_direction(int dx, int dy);

 private:
  static constexpr int kDefaultStartX = 10;  ///< Default starting x-coordinate
  static constexpr int kDefaultStartY = 10;  ///< Default starting y-coordinate
  static constexpr size_t kDefaultLength = 3;///< Default initial snake length
  
  std::vector<std::pair<int, int>> body_;    ///< Snake body segments
  int dx_;                                   ///< Change in x for next move
  int dy_;                                   ///< Change in y for next move
};

#endif  // INCLUDE_SNAKE_H_