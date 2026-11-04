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
Snake::Snake()
    : body_{{5, 5}},  // Start at center of map (assuming 20x20 map)
      direction_(Direction::RIGHT) {
}

/**
 * @brief Moves the snake in its current direction.
 * 
 * Updates the snake's body positions by shifting each segment
 * to the position of the previous segment, and moves the head
 * in the current direction.
 */
void Snake::move() {
  // Save the current head position
  Position new_head = body_.front();
  
  // Move head based on current direction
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
  
  // Shift body segments (remove tail, add new head)
  body_.pop_back();  // Remove tail
  body_.insert(body_.begin(), new_head);  // Add new head
}

/**
 * @brief Makes the snake grow by adding a new segment.
 * 
 * The new segment is added at the tail position, effectively
 * increasing the snake's length.
 */
void Snake::grow() {
  // Get the position of the last segment (tail)
  Position tail = body_.back();
  
  // Add a new segment at the tail position
  body_.push_back(tail);
}

/**
 * @brief Gets the current head position of the snake.
 * 
 * @return Position The coordinates of the snake's head.
 */
Position Snake::get_head_position() const {
  return body_.front();
}

/**
 * @brief Gets the current length of the snake.
 * 
 * @return size_t The number of segments in the snake's body.
 */
size_t Snake::get_length() const {
  return body_.size();
}