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

// Forward declaration to avoid circular dependency
class Map;

/**
 * @brief Represents the direction of snake movement.
 */
enum class Direction {
  UP,
  DOWN,
  LEFT,
  RIGHT
};

/**
 * @brief Represents the snake entity in the game.
 * 
 * The Snake class manages the snake's position, growth, and movement logic.
 * It interacts with the game map to ensure valid movements and growth behavior.
 */
class Snake {
 public:
  /**
   * @brief Constructs a new Snake instance.
   * 
   * Initializes the snake with a default starting position in the center of the map.
   * The snake starts with a length of 1.
   */
  Snake();

  /**
   * @brief Moves the snake in the specified direction.
   * 
   * Updates the snake's position based on the given direction.
   * The snake grows when it consumes food.
   * 
   * @param direction The direction to move the snake.
   */
  void Move(Direction direction);

  /**
   * @brief Makes the snake grow by one segment.
   * 
   * This method is called when the snake consumes food.
   * The new segment is added to the tail of the snake.
   */
  void Grow();

  /**
   * @brief Gets the current position of the snake.
   * 
   * Returns a vector containing the coordinates of each segment of the snake.
   * The first element represents the head of the snake.
   * 
   * @return std::vector<std::pair<int, int>> Vector of snake segment positions.
   */
  const std::vector<std::pair<int, int>>& GetPosition() const;

  /**
   * @brief Checks if the snake has collided with itself.
   * 
   * Determines whether the snake's head has intersected with any of its body segments.
   * 
   * @return true if collision detected, false otherwise.
   */
  bool HasCollisionWithSelf() const;

 private:
  // Snake body segments represented as (x, y) coordinates
  std::vector<std::pair<int, int>> body_;
  
  // Current direction of movement
  Direction current_direction_;

  /**
   * @brief Calculates the next head position based on current direction.
   * 
   * @param head_position Current head position.
   * @param direction Movement direction.
   * @return std::pair<int, int> New head position.
   */
  std::pair<int, int> CalculateNextHeadPosition(
      const std::pair<int, int>& head_position,
      Direction direction) const;
};

#endif  // INCLUDE_SNAKE_H_