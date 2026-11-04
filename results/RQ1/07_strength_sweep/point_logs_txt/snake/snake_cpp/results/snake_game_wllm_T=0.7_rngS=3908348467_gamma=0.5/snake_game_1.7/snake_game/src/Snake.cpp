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
 * @param initial_position The starting position of the snake.
 */
Snake::Snake(const std::vector<int>& initial_position)
    : direction_(Direction::RIGHT) {
    // Initialize the snake body with the initial position
    body_.push_back(initial_position);
}

/**
 * @brief Moves the snake one step in its current direction.
 * 
 * Updates the snake's position based on its current direction.
 */
void Snake::Move() {
    if (body_.empty()) {
        return;
    }

    // Get the current head position
    auto head = body_.front();
    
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
    
    // Add new head position
    body_.insert(body_.begin(), head);
    
    // Remove the tail (unless we're growing)
    if (!body_.empty()) {
        body_.pop_back();
    }
}

/**
 * @brief Makes the snake grow by adding a new segment.
 * 
 * The new segment is added at the tail of the snake.
 */
void Snake::Grow() {
    if (body_.empty()) {
        return;
    }
    
    // Get the current tail position
    auto tail = body_.back();
    
    // Add the tail position to the body (this effectively grows the snake)
    body_.push_back(tail);
}

/**
 * @brief Gets the current position of the snake's head.
 * 
 * @return A vector containing the x and y coordinates of the head.
 */
const std::vector<int>& Snake::GetPosition() const {
    if (body_.empty()) {
        throw std::runtime_error("Snake has no body segments");
    }
    return body_.front();
}

/**
 * @brief Sets the direction the snake should move next.
 * 
 * @param direction The new direction for the snake.
 */
void Snake::SetDirection(Direction direction) {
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