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
 * @param initial_position The starting position of the snake's head.
 */
Snake::Snake(const Point& initial_position) : body_({initial_position}) {}

/**
 * @brief Moves the snake in the specified direction.
 * 
 * Updates the snake's position by moving its head in the given direction.
 * The body follows the head's movement.
 * 
 * @param direction The direction to move the snake.
 */
void Snake::Move(Direction direction) {
  if (body_.empty()) {
    return;
  }

  // Save the current head position
  Point new_head = body_.front();

  // Calculate new head position based on direction
  switch (direction) {
    case Direction::UP:
      new_head.first -= 1;
      break;
    case Direction::DOWN:
      new_head.first += 1;
      break;
    case Direction::LEFT:
      new_head.second -= 1;
      break;
    case Direction::RIGHT:
      new_head.second += 1;
      break;
  }

  // Insert new head at the beginning of the body
  body_.insert(body_.begin(), new_head);

  // Remove the tail (last element) to maintain snake length
  body_.pop_back();
}

/**
 * @brief Increases the length of the snake by one segment.
 * 
 * This method should be called when the snake consumes food.
 */
void Snake::Grow() {
  if (body_.empty()) {
    return;
  }
  
  // Add a new segment at the tail position
  body_.push_back(body_.back());
}

/**
 * @brief Gets the current position of the snake's head.
 * 
 * @return The coordinates of the snake's head.
 */
const Point& Snake::GetHead() const {
  if (body_.empty()) {
    // Return a reference to the first element even if empty
    // This is safe because we initialize with at least one element
    static Point empty_point = {0, 0};
    return empty_point;
  }
  return body_.front();
}

/**
 * @brief Gets all segments of the snake's body.
 * 
 * @return A vector containing all positions of the snake's body segments.
 */
const std::vector<Point>& Snake::GetBody() const {
  return body_;
}