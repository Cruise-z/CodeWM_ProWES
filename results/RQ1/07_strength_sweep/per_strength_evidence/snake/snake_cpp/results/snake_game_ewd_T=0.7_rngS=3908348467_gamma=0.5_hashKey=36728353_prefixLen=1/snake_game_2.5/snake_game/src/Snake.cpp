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
#include <algorithm>

/**
 * @brief Constructs a new Snake instance.
 * 
 * Initializes the snake with a default starting position and length.
 */
Snake::Snake() : positions_{{10, 10}}, direction_{1, 0} {
}

/**
 * @brief Moves the snake in the specified direction.
 * 
 * Updates the snake's position by moving it one step in the given direction.
 * The snake's body follows its head.
 * 
 * @param direction The direction to move (e.g., up, down, left, right)
 */
void Snake::move(const Position& direction) {
  // Store the current head position
  Position head = positions_.front();
  
  // Calculate new head position based on direction
  Position new_head{head.first + direction.first, head.second + direction.second};
  
  // Insert new head position at the beginning of the vector
  positions_.insert(positions_.begin(), new_head);
  
  // Remove the last segment (tail) to maintain snake length
  positions_.pop_back();
  
  // Update the direction
  direction_ = direction;
}

/**
 * @brief Increases the length of the snake.
 * 
 * Called when the snake consumes food. This increases the snake's length
 * by one segment.
 */
void Snake::grow() {
  // Get the position of the tail segment
  Position tail = positions_.back();
  
  // Add a new segment at the tail position (effectively increasing length)
  positions_.push_back(tail);
}

/**
 * @brief Gets the current position of the snake's head.
 * 
 * @return The position of the snake's head
 */
Snake::Position Snake::getHeadPosition() const {
  return positions_.front();
}

/**
 * @brief Gets the current length of the snake.
 * 
 * @return The number of segments in the snake
 */
size_t Snake::getLength() const {
  return positions_.size();
}

/**
 * @brief Sets the position of the snake's head.
 * 
 * @param position The new head position
 */
void Snake::setPosition(const Position& position) {
  // Remove the current head
  positions_.erase(positions_.begin());
  
  // Add the new head position
  positions_.insert(positions_.begin(), position);
}

/**
 * @brief Gets all positions occupied by the snake.
 * 
 * @return Vector containing all snake segment positions
 */
Snake::Positions Snake::getPositions() const {
  return positions_;
}