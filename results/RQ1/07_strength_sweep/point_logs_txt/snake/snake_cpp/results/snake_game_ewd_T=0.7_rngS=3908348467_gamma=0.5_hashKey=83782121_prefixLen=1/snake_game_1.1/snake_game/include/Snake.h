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
 * The Snake class manages the snake's position, growth, and movement
 * within the game environment.
 */
class Snake {
 public:
  /// Type alias for a coordinate pair (x, y)
  using Position = std::pair<int, int>;
  
  /// Type alias for a vector of positions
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
   * Updates the snake's body position based on its current direction.
   * The head moves forward while the tail follows.
   */
  void Move();

  /**
   * @brief Makes the snake grow by adding a new segment.
   * 
   * Increases the snake's length by one segment, typically called
   * when the snake consumes food.
   */
  void Grow();

  /**
   * @brief Gets the current position of the snake's head.
   * 
   * @return Position The current head position of the snake
   */
  Position GetHeadPosition() const;

  /**
   * @brief Gets the full body of the snake.
   * 
   * @return Body The current body positions of the snake
   */
  Body GetBody() const;

  /**
   * @brief Checks if the snake has collided with itself.
   * 
   * @return true if the snake has collided with itself, false otherwise
   */
  bool HasCollidedWithSelf() const;

 private:
  /// The body segments of the snake
  Body body_;
  
  /// The current direction of snake movement
  enum class Direction {
    kUp,
    kDown,
    kLeft,
    kRight
  };
  
  /// Current movement direction of the snake
  Direction direction_;

  /**
   * @brief Updates the snake's body based on movement.
   * 
   * Adds a new head position and removes the tail segment to simulate
   * movement. This is an internal helper method.
   */
  void UpdateBody();
};

#endif  // INCLUDE_SNAKE_H_