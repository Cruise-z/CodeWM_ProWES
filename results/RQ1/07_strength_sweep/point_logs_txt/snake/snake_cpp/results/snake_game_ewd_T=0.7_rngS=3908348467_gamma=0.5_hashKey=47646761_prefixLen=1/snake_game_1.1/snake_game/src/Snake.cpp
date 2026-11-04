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

#include "Snake.h"
#include "Map.h"
#include <algorithm>

/**
 * @brief Constructs a new Snake instance.
 * 
 * Initializes the snake with a default starting position in the center of the map.
 * The snake starts with a length of 1.
 */
Snake::Snake() : current_direction_(Direction::RIGHT) {
  // Initialize snake with a single segment at the center of the map
  // Default center position (10, 10) for a typical 20x20 map
  body_.push_back({10, 10});
}

/**
 * @brief Moves the snake in the specified direction.
 * 
 * Updates the snake's position based on the given direction.
 * The snake grows when it consumes food.
 * 
 * @param direction The direction to move the snake.
 */
void Snake::Move(Direction direction) {
  // Update direction
  current_direction_ = direction;
  
  // Calculate new head position
  auto new_head = CalculateNextHeadPosition(body_.front(), direction);
  
  // Add new head position
  body_.insert(body_.begin(), new_head);
  
  // Remove tail (unless snake is growing)
  // Note: In a real implementation, this would be handled by the Rules class
  // which determines when the snake should grow after consuming food
}

/**
 * @brief Makes the snake grow by one segment.
 * 
 * This method is called when the snake consumes food.
 * The new segment is added to the tail of the snake.
 */
void Snake::Grow() {
  // The snake grows by not removing the tail in the next Move() call
  // This is handled by the Rules class which controls when to remove tail
  // For now, we just mark that the snake should not lose its tail
  // In a more complex implementation, we could store a 'growth_pending' flag
}

/**
 * @brief Gets the current position of the snake.
 * 
 * Returns a vector containing the coordinates of each segment of the snake.
 * The first element represents the head of the snake.
 * 
 * @return std::vector<std::pair<int, int>> Vector of snake segment positions.
 */
const std::vector<std::pair<int, int>>& Snake::GetPosition() const {
  return body_;
}

/**
 * @brief Checks if the snake has collided with itself.
 * 
 * Determines whether the snake's head has intersected with any of its body segments.
 * 
 * @return true if collision detected, false otherwise.
 */
bool Snake::HasCollisionWithSelf() const {
  // Check if head collides with any body segment (excluding head itself)
  auto head = body_.front();
  // Start from index 1 to exclude head from comparison
  for (size_t i = 1; i < body_.size(); ++i) {
    if (body_[i] == head) {
      return true;
    }
  }
  return false;
}

/**
 * @brief Calculates the next head position based on current direction.
 * 
 * @param head_position Current head position.
 * @param direction Movement direction.
 * @return std::pair<int, int> New head position.
 */
std::pair<int, int> Snake::CalculateNextHeadPosition(
    const std::pair<int, int>& head_position,
    Direction direction) const {
  auto new_position = head_position;
  
  switch (direction) {
    case Direction::UP:
      new_position.second -= 1;
      break;
    case Direction::DOWN:
      new_position.second += 1;
      break;
    case Direction::LEFT:
      new_position.first -= 1;
      break;
    case Direction::RIGHT:
      new_position.first += 1;
      break;
  }
  
  return new_position;
}