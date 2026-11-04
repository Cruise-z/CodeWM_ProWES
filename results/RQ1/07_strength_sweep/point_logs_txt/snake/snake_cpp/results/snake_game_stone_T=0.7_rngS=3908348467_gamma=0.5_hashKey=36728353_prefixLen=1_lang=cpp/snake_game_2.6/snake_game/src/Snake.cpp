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
#include <cassert>

/**
 * @brief Constructs a new Snake instance.
 * 
 * Initializes the snake with a default starting position and length.
 */
Snake::Snake() : direction_(Direction::RIGHT) {
  // Start with a single segment at the center of the map
  body_.push_back(Position(10, 10));
}

/**
 * @brief Moves the snake one step in its current direction.
 * 
 * Updates the snake's position based on its current direction.
 * The snake's body follows the head position.
 */
void Snake::move() {
  if (body_.empty()) {
    return;
  }

  // Save the current head position
  Position old_head = body_[0];
  
  // Calculate new head position based on direction
  Position new_head = old_head;
  switch (direction_) {
    case Direction::UP:
      new_head.y -= 1;
      break;
    case Direction::DOWN:
      new_head.y += 1;
      break;
    case Direction::LEFT:
      new_head.x -= 1;
      break;
    case Direction::RIGHT:
      new_head.x += 1;
      break;
  }
  
  // Insert new head at the beginning of the body
  body_.insert(body_.begin(), new_head);
  
  // Remove the tail (last segment)
  body_.pop_back();
}

/**
 * @brief Increases the length of the snake by one segment.
 * 
 * This method is called when the snake consumes food. It adds a new segment
 * to the snake's body.
 */
void Snake::grow() {
  if (body_.empty()) {
    return;
  }
  
  // Get the position of the last segment (tail)
  Position tail = body_.back();
  
  // Add a new segment at the tail position
  body_.push_back(tail);
}

/**
 * @brief Gets the current length of the snake.
 * 
 * @return size_t The number of segments in the snake.
 */
size_t Snake::get_length() const {
  return body_.size();
}

/**
 * @brief Gets the current position of the snake's head.
 * 
 * @return Position The coordinates of the snake's head.
 */
Position Snake::get_head_position() const {
  if (body_.empty()) {
    return Position(0, 0);
  }
  return body_[0];
}