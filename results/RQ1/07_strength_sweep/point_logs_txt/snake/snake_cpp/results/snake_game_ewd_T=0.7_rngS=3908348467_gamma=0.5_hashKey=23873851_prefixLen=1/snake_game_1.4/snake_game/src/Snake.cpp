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
 * @brief Constructs a new Snake instance.
 * 
 * Initializes the snake with a default starting position and length.
 */
Snake::Snake()
    : dx_(1),  // Start moving right
      dy_(0) {
    // Initialize snake body with default length
    for (size_t i = 0; i < kDefaultLength; ++i) {
        body_.push_back({kDefaultStartX - static_cast<int>(i), kDefaultStartY});
    }
}

/**
 * @brief Moves the snake one step in its current direction.
 * 
 * Updates the snake's position by moving its head one unit forward
 * in the current direction while maintaining the body segments.
 */
void Snake::move() {
    if (body_.empty()) {
        return;
    }

    // Save the current head position
    auto head = body_.front();
    
    // Calculate new head position
    int new_x = head.first + dx_;
    int new_y = head.second + dy_;
    
    // Insert new head at the front
    body_.insert(body_.begin(), {new_x, new_y});
    
    // Remove the tail (last segment)
    body_.pop_back();
}

/**
 * @brief Grows the snake by adding a new segment at the tail.
 * 
 * This method is called when the snake consumes food, extending its length
 * by one segment at the end of its body.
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
 * @return std::pair<int, int> The x and y coordinates of the snake's head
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
 * @return size_t The number of segments in the snake
 */
size_t Snake::get_length() const {
    return body_.size();
}

/**
 * @brief Sets the direction for the snake's next move.
 * 
 * @param dx Change in x coordinate for the next move
 * @param dy Change in y coordinate for the next move
 */
void Snake::set_direction(int dx, int dy) {
    // Prevent 180-degree turns (can't reverse directly)
    if ((dx != 0 && dx_ == 0) || (dy != 0 && dy_ == 0)) {
        dx_ = dx;
        dy_ = dy;
    }
}