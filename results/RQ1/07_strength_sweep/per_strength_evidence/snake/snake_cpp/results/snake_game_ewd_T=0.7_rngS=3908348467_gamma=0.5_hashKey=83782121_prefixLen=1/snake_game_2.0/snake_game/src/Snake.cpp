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
 * @brief Constructs a new Snake instance with default initial state.
 * 
 * Creates a snake with an initial position and length. The default
 * initial position is at (5, 5) with a length of 3 segments.
 */
Snake::Snake()
    : direction_(0, 1),  // Initially moving upwards
      body_() {
    // Initialize the snake body with default length
    for (size_t i = 0; i < kDefaultLength; ++i) {
        body_.push_back({kDefaultHeadX, kDefaultHeadY - static_cast<int>(i)});
    }
}

/**
 * @brief Moves the snake one step in its current direction.
 * 
 * Updates the snake's position by moving it one grid cell in the
 * direction it is currently facing.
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
    
    // Insert new head at the beginning
    body_.insert(body_.begin(), {new_x, new_y});
    
    // Remove tail (last element)
    body_.pop_back();
}

/**
 * @brief Increases the snake's length by one segment.
 * 
 * Called when the snake consumes food. This method adds a new segment
 * to the snake's body, effectively increasing its length by one.
 */
void Snake::grow() {
    if (body_.empty()) {
        return;
    }
    
    // Get the position of the tail
    auto tail = body_.back();
    
    // Add new segment at the tail position (snake grows by adding to the back)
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
 * @brief Gets the current length of the snake.
 * 
 * @return size_t The number of segments in the snake.
 */
size_t Snake::get_length() const {
    return body_.size();
}

/**
 * @brief Sets the direction the snake will move in the next step.
 * 
 * @param dx Change in x coordinate for the next move
 * @param dy Change in y coordinate for the next move
 */
void Snake::set_direction(int dx, int dy) {
    // Avoid 180-degree turns (can't reverse direction)
    if ((dx != 0 || dy != 0) && 
        !(dx == -direction_.first && dy == -direction_.second)) {
        direction_ = {dx, dy};
    }
}