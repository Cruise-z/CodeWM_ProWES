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
Snake::Snake(const Point& initial_position)
    : segments_({initial_position}) {}

/**
 * @brief Moves the snake in the specified direction.
 * 
 * Updates the snake's position by moving its head in the given direction
 * and shifting the rest of the body accordingly.
 * 
 * @param direction The direction to move the snake.
 */
void Snake::Move(Direction direction) {
  if (segments_.empty()) {
    return;
  }

  // Calculate new head position based on direction
  Point new_head = segments_.front();
  switch (direction) {
    case Direction::UP:
      new_head.second -= 1;
      break;
    case Direction::DOWN:
      new_head.second += 1;
      break;
    case Direction::LEFT:
      new_head.first -= 1;
      break;
    case Direction::RIGHT:
      new_head.first += 1;
      break;
  }

  // Shift all segments to the right (body follows head)
  segments_.insert(segments_.begin(), new_head);
  segments_.pop_back();
}

/**
 * @brief Makes the snake grow by adding a new segment at its tail.
 * 
 * This method should be called when the snake consumes food.
 */
void Snake::Grow() {
  if (segments_.empty()) {
    return;
  }

  // Add new segment at the tail position
  segments_.push_back(segments_.back());
}

/**
 * @brief Gets the current position of the snake's head.
 * 
 * @return The position of the snake's head as a Point.
 */
Point Snake::GetHeadPosition() const {
  if (segments_.empty()) {
    return {0, 0};
  }
  return segments_.front();
}

/**
 * @brief Gets all segments of the snake.
 * 
 * @return A vector containing all points occupied by the snake.
 */
std::vector<Point> Snake::GetSegments() const {
  return segments_;
}