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
    : head_(head), direction_(direction) {
  body_.push_back(head_);
}

/**
 * @brief Moves the snake one step in its current direction.
 * 
 * Updates the snake's head position and shifts the body segments accordingly.
 * The tail segment is removed to maintain constant length unless Grow() is called.
 */
void Snake::Move() {
  // Calculate new head position based on current direction
  Point new_head = head_;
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

  // Insert new head at the beginning of body
  body_.insert(body_.begin(), new_head);
  
  // Remove the tail (last element) to maintain constant length
  body_.pop_back();
  
  // Update head position
  head_ = new_head;
}

/**
 * @brief Grows the snake by adding a new segment at the tail.
 * 
 * This method should be called when the snake consumes food.
 * The new segment is added at the current tail position.
 */
void Snake::Grow() {
  // Add new segment at the tail position
  body_.push_back(body_.back());
}

/**
 * @brief Gets the current head position of the snake.
 * 
 * @return The head position as a Point.
 */
const Point& Snake::GetHead() const {
  return head_;
}

/**
 * @brief Gets the current direction of the snake.
 * 
 * @return The direction as a Direction enum value.
 */
Direction Snake::GetDirection() const {
  return direction_;
}

/**
 * @brief Sets the direction of the snake.
 * 
 * @param direction New direction for the snake.
 */
void Snake::SetDirection(Direction direction) {
  direction_ = direction;
}

/**
 * @brief Gets all body segments of the snake.
 * 
 * @return Vector of Points representing each body segment.
 */
const std::vector<Point>& Snake::GetBody() const {
  return body_;
}