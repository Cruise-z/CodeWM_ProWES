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
Snake::Snake()
    : body_{{10, 10}, {9, 10}, {8, 10}},  // Default snake with length 3
      direction_(1, 0) {                   // Moving right by default
}

/**
 * @brief Moves the snake one step in its current direction.
 * 
 * Updates the snake's position based on its current direction.
 * The snake's body follows the head's movement.
 */
void Snake::move() {
    if (body_.empty()) {
        return;
    }

    // Save the current head position
    auto head = body_.front();
    
    // Calculate new head position based on direction
    int new_x = head.first + direction_.first;
    int new_y = head.second + direction_.second;
    
    // Insert new head at the front
    body_.insert(body_.begin(), {new_x, new_y});
    
    // Remove the tail (last segment)
    body_.pop_back();
}

/**
 * @brief Grows the snake by adding a new segment to its body.
 * 
 * Called when the snake consumes food. Adds a new segment to the tail
 * of the snake, effectively increasing its length.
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
 * @return std::pair<int, int> The x and y coordinates of the snake's head.
 */
std::pair<int, int> Snake::get_head_position() const {
    if (body_.empty()) {
        return {0, 0};
    }
    return body_.front();
}

/**
 * @brief Gets the current positions of all segments of the snake.
 * 
 * @return std::vector<std::pair<int, int>> Vector containing positions of all snake segments.
 */
std::vector<std::pair<int, int>> Snake::get_body_positions() const {
    return body_;
}

/**
 * @brief Sets the direction for the snake to move.
 * 
 * @param dx Change in x-coordinate for the next move.
 * @param dy Change in y-coordinate for the next move.
 */
void Snake::set_direction(int dx, int dy) {
    // Prevent 180-degree turns (can't reverse direction)
    if ((dx != 0 || dy != 0) && 
        !(dx == -direction_.first && dy == -direction_.second)) {
        direction_.first = dx;
        direction_.second = dy;
    }
}