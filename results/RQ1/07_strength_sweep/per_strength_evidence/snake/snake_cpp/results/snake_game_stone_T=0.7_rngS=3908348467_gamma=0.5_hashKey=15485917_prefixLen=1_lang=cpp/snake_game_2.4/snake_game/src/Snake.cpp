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
 * Initializes the snake with a starting position.
 * 
 * @param start_position The initial position of the snake's head
 */
Snake::Snake(const std::vector<std::int32_t>& start_position)
    : body_({start_position}), current_direction_(Direction::UP) {}

/**
 * @brief Moves the snake in the specified direction.
 * 
 * Updates the snake's position based on the current direction.
 * The snake's body follows the head's movement.
 * 
 * @param direction The direction to move the snake
 */
void Snake::move(Direction direction) {
    // Store the current head position
    auto head = body_.front();
    
    // Calculate new head position based on direction
    switch (direction) {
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
    
    // Update the direction
    current_direction_ = direction;
    
    // Add new head position to the front of the body
    body_.insert(body_.begin(), head);
    
    // Remove the tail (unless we're growing)
    if (body_.size() > 1) {
        body_.pop_back();
    }
}

/**
 * @brief Grows the snake by adding a new segment.
 * 
 * Increases the snake's length by one segment. This method is typically
 * called when the snake consumes food.
 */
void Snake::grow() {
    // Get the position of the tail
    auto tail = body_.back();
    
    // Add a new segment at the tail position
    body_.push_back(tail);
}

/**
 * @brief Gets the current position of the snake's head.
 * 
 * @return A vector containing the x and y coordinates of the snake's head
 */
const std::vector<std::int32_t>& Snake::get_position() const {
    return body_.front();
}

/**
 * @brief Gets the current length of the snake.
 * 
 * @return The number of segments in the snake
 */
std::size_t Snake::get_length() const {
    return body_.size();
}