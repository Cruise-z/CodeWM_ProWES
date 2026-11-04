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
 * @param head Initial position of the snake's head.
 * @param direction Initial direction of the snake's movement.
 */
Snake::Snake(const Point& head, Direction direction)
    : direction_(direction) {
  body_.push_back(head);
}

/**
 * @brief Moves the snake one step in its current direction.
 * 
 * Updates the snake's position by adding a new head segment and removing
 * the tail segment to simulate movement.
 */
void Snake::Move() {
  if (body_.empty()) {
    return;
  }

  // Calculate new head position based on current direction
  Point new_head = body_.front();
  switch (direction_) {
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

  // Add new head
  body_.insert(body_.begin(), new_head);
  
  // Remove tail
  body_.pop_back();
}

/**
 * @brief Grows the snake by adding a new head segment.
 * 
 * This method is called when the snake consumes food, extending its body
 * by one segment at the head position.
 */
void Snake::Grow() {
  // Add a new head segment at the same position as the current head
  // This effectively extends the snake without changing its position
  body_.insert(body_.begin(), body_.front());
}

/**
 * @brief Gets the current position of the snake's head.
 * 
 * @return The coordinates of the snake's head.
 */
const Point& Snake::GetHead() const {
  if (body_.empty()) {
    // Return a default point if body is empty
    static const Point kEmptyHead = {0, 0};
    return kEmptyHead;
  }
  return body_.front();
}

/**
 * @brief Gets all segments of the snake's body.
 * 
 * @return A vector containing all body segments including the head.
 */
const std::vector<Point>& Snake::GetBody() const {
  return body_;
}

/**
 * @brief Gets the current direction of the snake.
 * 
 * @return The direction in which the snake is currently moving.
 */
Direction Snake::GetDirection() const {
  return direction_;
}

/**
 * @brief Changes the direction of the snake.
 * 
 * @param new_direction The new direction to set for the snake.
 */
void Snake::SetDirection(Direction new_direction) {
  // Prevent 180-degree turns (can't go directly opposite to current direction)
  if ((direction_ == Direction::UP && new_direction != Direction::DOWN) ||
      (direction_ == Direction::DOWN && new_direction != Direction::UP) ||
      (direction_ == Direction::LEFT && new_direction != Direction::RIGHT) ||
      (direction_ == Direction::RIGHT && new_direction != Direction::LEFT)) {
    direction_ = new_direction;
  }
}