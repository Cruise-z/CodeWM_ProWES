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
 * @brief Represents a point on the game grid.
 */
using Point = std::pair<int, int>;

/**
 * @brief Snake class represents the player's snake in the game.
 * 
 * This class handles the snake's movement, growth, and position tracking.
 * It encapsulates the core behavior of the snake as defined in the game rules.
 */
class Snake {
 public:
  /**
   * @brief Construct a new Snake object.
   * 
   * Initializes the snake with a default starting position and length.
   */
  Snake();

  /**
   * @brief Destroy the Snake object.
   */
  ~Snake() = default;

  /**
   * @brief Move the snake one step in its current direction.
   * 
   * Updates the snake's position by moving its head one cell forward
   * in the current direction and shifting the rest of the body accordingly.
   */
  void move();

  /**
   * @brief Grow the snake by adding a new segment at the tail.
   * 
   * This method is called when the snake consumes food, extending its length
   * by one segment at the end of its body.
   */
  void grow();

  /**
   * @brief Get the current position of the snake's head.
   * 
   * @return Point The coordinates of the snake's head.
   */
  Point get_head_position() const;

  /**
   * @brief Get the current positions of all segments of the snake.
   * 
   * @return std::vector<Point> Vector containing all snake segment positions.
   */
  std::vector<Point> get_body_positions() const;

  /**
   * @brief Set the direction of the snake's movement.
   * 
   * @param direction The new direction for the snake (e.g., up, down, left, right).
   */
  void set_direction(const Point& direction);

  /**
   * @brief Get the current direction of the snake.
   * 
   * @return Point The current movement direction of the snake.
   */
  Point get_direction() const;

 private:
  // Snake body segments represented as points on the grid
  std::vector<Point> body_;
  
  // Current movement direction of the snake
  Point direction_;
  
  // Default starting position for the snake
  static const Point kDefaultStartPos_;
  
  // Default starting direction for the snake
  static const Point kDefaultDirection_;
};

#endif  // INCLUDE_SNAKE_H_