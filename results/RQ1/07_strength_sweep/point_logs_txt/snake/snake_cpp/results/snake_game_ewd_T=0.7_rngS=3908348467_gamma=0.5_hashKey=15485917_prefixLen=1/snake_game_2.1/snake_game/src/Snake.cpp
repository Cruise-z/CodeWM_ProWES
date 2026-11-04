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
Snake::Snake() : direction_(1, 0) {
    // Initialize with a simple body consisting of one segment at position (5,5)
    body_.push_back({5, 5});
}

/**
 * @brief Moves the snake one step in its current direction.
 * 
 * Updates the snake's head position based on its current direction.
 * The rest of the body follows the head in the next frame.
 */
void Snake::move() {
    if (body_.empty()) {
        return;
    }
    
    // Get the current head position
    auto head = body_.front();
    
    // Calculate new head position based on direction
    int new_x = head.first + direction_.first;
    int new_y = head.second + direction_.second;
    
    // Insert new head position at the beginning of the body
    body_.insert(body_.begin(), {new_x, new_y});
    
    // Remove the last segment (tail) to maintain snake length
    // unless the snake is about to grow
    if (body_.size() > 1) {
        body_.pop_back();
    }
}

/**
 * @brief Grows the snake by adding a new segment at the tail.
 * 
 * This method is called when the snake consumes food, increasing its length.
 */
void Snake::grow() {
    if (body_.empty()) {
        return;
    }
    
    // Get the current tail position
    auto tail = body_.back();
    
    // Add a new segment at the tail position
    body_.push_back(tail);
}

/**
 * @brief Gets the current position of the snake's head.
 * 
 * @return std::pair<int, int> The x and y coordinates of the snake's head.
 */
std::pair<int, int> Snake::getPosition() const {
    if (body_.empty()) {
        return {0, 0};
    }
    return body_.front();
}

/**
 * @brief Sets the position of the snake's head.
 * 
 * @param x The x-coordinate of the new head position.
 * @param y The y-coordinate of the new head position.
 */
void Snake::setPosition(int x, int y) {
    if (!body_.empty()) {
        body_.front() = {x, y};
    }
}

/**
 * @brief Gets the current length of the snake.
 * 
 * @return size_t The number of segments in the snake.
 */
size_t Snake::getLength() const {
    return body_.size();
}