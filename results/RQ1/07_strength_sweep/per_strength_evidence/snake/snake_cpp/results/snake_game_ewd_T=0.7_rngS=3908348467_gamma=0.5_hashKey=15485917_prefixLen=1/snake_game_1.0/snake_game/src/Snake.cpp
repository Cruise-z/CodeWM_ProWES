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

// Define static constants
const Position Snake::kDefaultStartPos = {10, 10};
const size_t Snake::kDefaultLength = 1;

/**
 * @brief Constructs a new Snake instance.
 * 
 * Initializes the snake with a default starting position and length.
 */
Snake::Snake() : direction_(1) {  // Start moving right
    // Initialize snake with default starting position and length
    body_.push_back(kDefaultStartPos);
}

/**
 * @brief Moves the snake one step in its current direction.
 * 
 * Updates the snake's head position based on its current direction.
 * The tail position is removed to maintain the snake's length.
 */
void Snake::move() {
    if (body_.empty()) {
        return;
    }

    // Get current head position
    Position head = body_.front();
    
    // Calculate new head position based on direction
    switch (direction_) {
        case 0:  // Up
            head.y -= 1;
            break;
        case 1:  // Right
            head.x += 1;
            break;
        case 2:  // Down
            head.y += 1;
            break;
        case 3:  // Left
            head.x -= 1;
            break;
        default:
            throw std::invalid_argument("Invalid snake direction");
    }
    
    // Add new head position
    body_.insert(body_.begin(), head);
    
    // Remove tail (keep snake length constant)
    body_.pop_back();
}

/**
 * @brief Increases the snake's length by one segment.
 * 
 * Adds a new segment to the snake's body at the tail position.
 */
void Snake::grow() {
    if (body_.empty()) {
        // If snake is empty, initialize with default position
        body_.push_back(kDefaultStartPos);
        return;
    }
    
    // Get the last segment (tail)
    Position tail = body_.back();
    
    // Add new segment at the tail position
    body_.push_back(tail);
}

/**
 * @brief Gets the current length of the snake.
 * 
 * @return The number of segments in the snake.
 */
size_t Snake::get_length() const {
    return body_.size();
}

/**
 * @brief Gets the position of the snake's head.
 * 
 * @return The Position of the snake's head segment.
 */
Position Snake::get_head_position() const {
    if (body_.empty()) {
        return Position{0, 0};  // Return default position if empty
    }
    return body_.front();
}

/**
 * @brief Gets the positions of all snake segments.
 * 
 * @return A vector containing the positions of all snake segments.
 */
std::vector<Position> Snake::get_body_positions() const {
    return body_;
}