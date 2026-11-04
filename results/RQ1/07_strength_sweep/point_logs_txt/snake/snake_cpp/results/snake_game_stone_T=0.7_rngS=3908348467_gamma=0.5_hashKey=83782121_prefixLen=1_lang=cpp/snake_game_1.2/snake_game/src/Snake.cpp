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
Snake::Snake() : direction_(1, 0) {
  // Initialize with a simple body consisting of 3 segments
  body_.push_back({10, 10});  // Head
  body_.push_back({9, 10});   // Body segment
  body_.push_back({8, 10});   // Body segment
}

/**
 * @brief Moves the snake one step in its current direction.
 * 
 * Updates the snake's position based on its current direction.
 * The tail position is removed, and a new head position is added.
 */
void Snake::Move() {
  if (body_.empty()) {
    return;
  }

  // Calculate new head position
  Position new_head = {
    body_.front().first + direction_.first,
    body_.front().second + direction_.second
  };

  // Add new head
  body_.insert(body_.begin(), new_head);

  // Remove tail
  body_.pop_back();
}

/**
 * @brief Grows the snake by adding a new segment at the tail.
 * 
 * This method is called when the snake consumes food, causing it to grow
 * by one segment at its tail.
 */
void Snake::Grow() {
  if (body_.empty()) {
    return;
  }

  // Add new segment at the tail position
  body_.push_back(body_.back());
}

/**
 * @brief Gets the current position of the snake's head.
 * 
 * @return Position The current head position of the snake
 */
Snake::Position Snake::GetPosition() const {
  if (body_.empty()) {
    return {0, 0};
  }
  return body_.front();
}

/**
 * @brief Gets the full body position of the snake.
 * 
 * @return std::vector<Position> Vector containing all positions of the snake's body
 */
std::vector<Snake::Position> Snake::GetBody() const {
  return body_;
}

/**
 * @brief Sets the direction for the snake's next move.
 * 
 * @param dx Change in x coordinate for the next move
 * @param dy Change in y coordinate for the next move
 */
void Snake::SetDirection(int dx, int dy) {
  // Prevent 180-degree turns (can't go backwards)
  if ((dx != 0 && direction_.first == 0) || (dy != 0 && direction_.second == 0)) {
    direction_.first = dx;
    direction_.second = dy;
  }
}