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
 * @brief Construct a new Snake object.
 *
 * Initializes the snake with a default starting position at (0, 0).
 */
Snake::Snake() : body_({{0, 0}}), direction_(Direction::kRight) {}

/**
 * @brief Get the current position of the snake.
 *
 * @return std::vector<std::pair<int, int>> Vector of positions representing
 *         the snake's body segments.
 */
const std::vector<std::pair<int, int>>& Snake::GetPosition() const {
  return body_;
}

/**
 * @brief Move the snake in the specified direction.
 *
 * Updates the snake's position based on the given direction.
 *
 * @param direction The direction to move the snake.
 */
void Snake::Move(Direction direction) {
  // Store the current head position
  auto head = body_.front();
  
  // Calculate new head position based on direction
  switch (direction) {
    case Direction::kUp:
      head.second -= 1;
      break;
    case Direction::kDown:
      head.second += 1;
      break;
    case Direction::kLeft:
      head.first -= 1;
      break;
    case Direction::kRight:
      head.first += 1;
      break;
  }
  
  // Add new head position
  body_.insert(body_.begin(), head);
  
  // Remove the tail (unless we're growing)
  body_.pop_back();
  
  // Update direction
  direction_ = direction;
}

/**
 * @brief Grow the snake by adding a new segment at the tail.
 *
 * This method should be called when the snake eats food.
 */
void Snake::Grow() {
  // Get the current tail position
  auto tail = body_.back();
  
  // Add a new segment at the tail position
  body_.push_back(tail);
}