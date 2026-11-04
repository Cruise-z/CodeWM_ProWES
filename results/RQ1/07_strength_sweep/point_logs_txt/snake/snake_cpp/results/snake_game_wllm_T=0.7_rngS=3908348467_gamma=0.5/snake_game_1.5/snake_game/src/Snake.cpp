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
 * @brief Construct a new Snake object.
 * 
 * Initializes the snake at the specified starting position.
 * 
 * @param start_position The initial position of the snake's head.
 */
Snake::Snake(const std::vector<int>& start_position)
    : direction_(Direction::RIGHT) {
    body_.push_back(start_position);
}

/**
 * @brief Move the snake one step in its current direction.
 * 
 * Updates the snake's position based on its current direction.
 * The snake grows if it consumes food in the next position.
 */
void Snake::Move() {
    if (body_.empty()) {
        return;
    }

    // Get the current head position
    auto head = body_[0];
    
    // Calculate new head position based on direction
    switch (direction_) {
        case Direction::UP:
            head[1] -= 1;
            break;
        case Direction::DOWN:
            head[1] += 1;
            break;
        case Direction::LEFT:
            head[0] -= 1;
            break;
        case Direction::RIGHT:
            head[0] += 1;
            break;
    }
    
    // Insert new head position at the beginning of the body
    body_.insert(body_.begin(), head);
    
    // Remove the tail (unless we just grew)
    if (body_.size() > 1) {
        body_.pop_back();
    }
}

/**
 * @brief Grow the snake by adding a new segment.
 * 
 * This method adds a new segment to the snake's body.
 * Typically called when the snake consumes food.
 */
void Snake::Grow() {
    if (body_.empty()) {
        return;
    }
    
    // Add a new segment at the tail position
    body_.push_back(body_.back());
}

/**
 * @brief Get the current position of the snake's head.
 * 
 * @return std::vector<int> The x,y coordinates of the snake's head.
 */
const std::vector<int>& Snake::GetPosition() const {
    if (body_.empty()) {
        throw std::runtime_error("Snake has no body segments");
    }
    return body_[0];
}

/**
 * @brief Set the direction of the snake's movement.
 * 
 * @param direction The new direction for the snake.
 */
void Snake::SetDirection(Direction direction) {
    direction_ = direction;
}

/**
 * @brief Get the current direction of the snake.
 * 
 * @return Direction The current direction of the snake.
 */
Direction Snake::GetDirection() const {
    return direction_;
}