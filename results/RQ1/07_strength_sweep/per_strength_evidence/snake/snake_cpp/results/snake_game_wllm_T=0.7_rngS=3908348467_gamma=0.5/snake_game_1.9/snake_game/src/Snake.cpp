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
#include <stdexcept>

/**
 * @brief Constructs a new Snake instance.
 * 
 * Initializes the snake at the specified starting position.
 * 
 * @param start_position The initial position of the snake's head.
 */
Snake::Snake(const std::vector<std::int32_t>& start_position)
    : position_(start_position),
      direction_(Direction::RIGHT),
      body_() {
    // Initialize body with the starting position
    body_.push_back(start_position);
}

/**
 * @brief Moves the snake one step in its current direction.
 * 
 * Updates the snake's position based on its current direction.
 * The snake's body follows the head's movement.
 */
void Snake::Move() {
    // Calculate new head position based on current direction
    std::vector<std::int32_t> new_head = position_;
    
    switch (direction_) {
        case Direction::UP:
            new_head[1] -= 1;
            break;
        case Direction::DOWN:
            new_head[1] += 1;
            break;
        case Direction::LEFT:
            new_head[0] -= 1;
            break;
        case Direction::RIGHT:
            new_head[0] += 1;
            break;
    }
    
    // Update head position
    position_ = new_head;
    
    // Add new head to body
    body_.insert(body_.begin(), position_);
    
    // Remove tail segment (unless growing)
    if (body_.size() > 1) {
        body_.pop_back();
    }
}

/**
 * @brief Grows the snake by adding a new segment at the tail.
 * 
 * This method is typically called when the snake consumes food.
 */
void Snake::Grow() {
    // Add a new segment at the tail position
    if (!body_.empty()) {
        body_.push_back(body_.back());
    }
}

/**
 * @brief Gets the current position of the snake's head.
 * 
 * @return A vector containing the x and y coordinates of the head.
 */
const std::vector<std::int32_t>& Snake::GetPosition() const {
    return position_;
}

/**
 * @brief Sets the direction the snake should move next.
 * 
 * @param direction The new direction for the snake.
 */
void Snake::SetDirection(Direction direction) {
    // Prevent 180-degree turns
    if ((direction_ == Direction::UP && direction == Direction::DOWN) ||
        (direction_ == Direction::DOWN && direction == Direction::UP) ||
        (direction_ == Direction::LEFT && direction == Direction::RIGHT) ||
        (direction_ == Direction::RIGHT && direction == Direction::LEFT)) {
        return;
    }
    
    direction_ = direction;
}

/**
 * @brief Gets the current direction of the snake.
 * 
 * @return The current direction of the snake.
 */
Direction Snake::GetDirection() const {
    return direction_;
}

/**
 * @brief Gets the length of the snake.
 * 
 * @return The number of segments in the snake.
 */
std::size_t Snake::GetLength() const {
    return body_.size();
}