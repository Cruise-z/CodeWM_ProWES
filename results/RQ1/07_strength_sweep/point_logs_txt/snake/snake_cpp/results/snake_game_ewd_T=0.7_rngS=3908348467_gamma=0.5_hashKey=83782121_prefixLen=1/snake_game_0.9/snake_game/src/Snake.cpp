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
#include <stdexcept>

/**
 * @brief Constructs a new Snake instance.
 * 
 * Initializes the snake with a default starting position and length.
 */
Snake::Snake()
    : direction_(Direction::RIGHT) {
  // Initialize with a default body consisting of one segment at position (0,0)
  body_.push_back({0, 0});
}

/**
 * @brief Moves the snake one step in the current direction.
 * 
 * Updates the snake's position based on its current direction.
 * The head moves forward while the tail follows.
 */
void Snake::Move() {
  if (body_.empty()) {
    return;
  }

  // Get current head position
  Position head = body_.front();
  
  // Calculate new head position based on direction
  switch (direction_) {
    case Direction::UP:
      head.first -= 1;
      break;
    case Direction::DOWN:
      head.first += 1;
      break;
    case Direction::LEFT:
      head.second -= 1;
      break;
    case Direction::RIGHT:
      head.second += 1;
      break;
  }
  
  // Add new head position to front
  body_.insert(body_.begin(), head);
  
  // Remove tail segment (last element)
  body_.pop_back();
}

/**
 * @brief Makes the snake grow by one segment.
 * 
 * Increases the snake's length by adding a new segment at the tail.
 * This is typically called when the snake consumes food.
 */
void Snake::Grow() {
  if (body_.empty()) {
    return;
  }
  
  // Get the position of the last segment (tail)
  Position tail = body_.back();
  
  // Add new segment at the same position as tail
  // In a real implementation, this might be handled differently
  body_.push_back(tail);
}

/**
 * @brief Sets the snake's current position.
 * 
 * @param position New position for the snake's head
 */
void Snake::SetPosition(const Position& position) {
  if (body_.empty()) {
    body_.push_back(position);
  } else {
    body_.front() = position;
  }
}

/**
 * @brief Gets the snake's current position.
 * 
 * @return Current position of the snake's head
 */
Snake::Position Snake::GetPosition() const {
  if (body_.empty()) {
    return {0, 0};
  }
  return body_.front();
}