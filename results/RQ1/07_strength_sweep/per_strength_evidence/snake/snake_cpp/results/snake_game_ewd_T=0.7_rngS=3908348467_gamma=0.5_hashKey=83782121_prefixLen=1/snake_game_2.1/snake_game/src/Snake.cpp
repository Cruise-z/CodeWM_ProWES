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
Snake::Snake() : direction_(Direction::RIGHT) {
    // Initialize with a simple body consisting of 3 segments
    body_.push_back({10, 10});  // Head
    body_.push_back({9, 10});   // Body segment
    body_.push_back({8, 10});   // Tail
}

/**
 * @brief Moves the snake one step in its current direction.
 * 
 * Updates the snake's position based on its current direction.
 * The tail segment is removed, and a new head segment is added.
 */
void Snake::move() {
    if (body_.empty()) {
        return;
    }

    // Get the current head position
    auto head = body_.front();
    
    // Calculate new head position based on direction
    switch (direction_) {
        case Direction::UP:
            head.first -= 1;
            break;
        case Direction::DOWN:
            head.first += 1;
            break;
        case Direction::LEFT:
            head.second -= 1;
            break;
        case Direction::RIGHT:
            head.second += 1;
            break;
    }
    
    // Add new head position to front
    body_.insert(body_.begin(), head);
    
    // Remove tail segment
    body_.pop_back();
}

/**
 * @brief Grows the snake by adding a new segment to its body.
 * 
 * Called when the snake consumes food. Adds a new segment to the tail
 * of the snake's body.
 */
void Snake::grow() {
    if (body_.empty()) {
        return;
    }
    
    // Get the position of the last segment (tail)
    auto tail = body_.back();
    
    // Add new segment at the tail position
    body_.push_back(tail);
}

/**
 * @brief Gets the current position of the snake's head.
 * 
 * @return Position The coordinates of the snake's head
 */
Snake::Position Snake::get_position() const {
    if (body_.empty()) {
        return {0, 0};
    }
    return body_.front();
}

/**
 * @brief Gets the current length of the snake.
 * 
 * @return size_t The number of segments in the snake's body
 */
size_t Snake::get_length() const {
    return body_.size();
}