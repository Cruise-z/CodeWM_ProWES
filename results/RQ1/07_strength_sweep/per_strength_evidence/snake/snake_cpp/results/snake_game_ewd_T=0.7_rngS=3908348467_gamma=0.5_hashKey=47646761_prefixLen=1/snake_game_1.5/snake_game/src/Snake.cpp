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
 * @param initial_position Starting position of the snake
 */
Snake::Snake(const Position& initial_position)
    : current_direction_(Direction::RIGHT) {
  body_.push_back(initial_position);
}

/**
 * @brief Moves the snake in the specified direction.
 * 
 * @param direction Direction to move the snake
 */
void Snake::move(Direction direction) {
  // Update direction
  current_direction_ = direction;
  
  // Calculate new head position based on current direction
  Position new_head = body_.front();
  switch (direction) {
    case Direction::UP:
      new_head.y--;
      break;
    case Direction::DOWN:
      new_head.y++;
      break;
    case Direction::LEFT:
      new_head.x--;
      break;
    case Direction::RIGHT:
      new_head.x++;
      break;
  }
  
  // Add new head position to front of body
  body_.insert(body_.begin(), new_head);
}

/**
 * @brief Grows the snake by adding a new segment at the tail.
 */
void Snake::grow() {
  // Simply add a duplicate of the tail segment to extend the snake
  body_.push_back(body_.back());
}

/**
 * @brief Gets the current position of the snake's head.
 * 
 * @return Position of the snake's head
 */
Position Snake::getPosition() const {
  return body_.front();
}

/**
 * @brief Gets the current length of the snake.
 * 
 * @return Length of the snake
 */
size_t Snake::getLength() const {
  return body_.size();
}

/**
 * @brief Checks if the snake has collided with itself.
 * 
 * @return true if collision occurred, false otherwise
 */
bool Snake::checkSelfCollision() const {
  // Get the head position
  Position head = body_.front();
  
  // Check if head collides with any other body segment (excluding the head itself)
  // We skip the first element since that's the head
  auto head_it = body_.begin();
  ++head_it;  // Move to the second element
  
  return std::any_of(head_it, body_.end(),
                     [&head](const Position& segment) {
                       return segment.x == head.x && segment.y == head.y;
                     });
}