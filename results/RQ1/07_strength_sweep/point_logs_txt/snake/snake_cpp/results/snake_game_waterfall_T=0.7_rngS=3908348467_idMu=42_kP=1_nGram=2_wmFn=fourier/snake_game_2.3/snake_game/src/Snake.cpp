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
 * @brief Construct a new Snake object.
 *
 * Initializes the snake with a default starting position at (0, 0)
 * and a default direction of right (1, 0).
 */
Snake::Snake() : body_({{0, 0}}), direction_{1, 0} {}

/**
 * @brief Move the snake one step in its current direction.
 *
 * Updates the snake's position based on its current direction.
 * The head moves one step in the current direction, and the tail
 * segment is removed to maintain the snake's length until it grows.
 */
void Snake::Move() {
  // Calculate new head position based on current direction
  auto new_head = body_.front();
  new_head.first += direction_.first;
  new_head.second += direction_.second;
  
  // Add new head position
  body_.insert(body_.begin(), new_head);
  
  // Remove the tail (unless snake is growing)
  body_.pop_back();
}

/**
 * @brief Grow the snake by adding a new segment at the tail.
 *
 * Increases the snake's length by one segment by adding a new
 * segment at the tail position.
 */
void Snake::Grow() {
  // Add a new segment at the tail position
  body_.push_back(body_.back());
}

/**
 * @brief Get the current position of the snake.
 *
 * @return const std::vector<std::pair<int, int>>& The positions of all segments.
 */
const std::vector<std::pair<int, int>>& Snake::GetPosition() const {
  return body_;
}