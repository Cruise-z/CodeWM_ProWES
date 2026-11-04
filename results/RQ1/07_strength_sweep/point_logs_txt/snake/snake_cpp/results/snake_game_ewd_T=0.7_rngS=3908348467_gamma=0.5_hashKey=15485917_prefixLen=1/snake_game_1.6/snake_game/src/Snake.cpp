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
    // Initialize with a simple body consisting of one segment at position (0, 0)
    body_.push_back({0, 0});
}

/**
 * @brief Moves the snake in the specified direction.
 * 
 * Updates the snake's position by moving one step in the given direction.
 * The snake's body follows the head's movement.
 * 
 * @param direction A pair representing the movement vector (dx, dy)
 */
void Snake::move(const std::pair<int, int>& direction) {
    if (body_.empty()) {
        return;
    }
    
    // Store the current head position
    auto head = body_.front();
    
    // Calculate new head position based on direction
    head.first += direction.first;
    head.second += direction.second;
    
    // Insert new head at the beginning of the body
    body_.insert(body_.begin(), head);
    
    // Remove the tail (last segment) to maintain snake length
    body_.pop_back();
    
    // Update direction
    direction_ = direction;
}

/**
 * @brief Grows the snake by adding a new segment at the tail.
 * 
 * This method is called when the snake consumes food, increasing its length
 * by one segment.
 */
void Snake::grow() {
    if (body_.empty()) {
        return;
    }
    
    // Get the position of the tail (last segment)
    auto tail = body_.back();
    
    // Add a new segment at the tail position (effectively growing the snake)
    body_.push_back(tail);
}

/**
 * @brief Gets the current position of the snake's head.
 * 
 * @return A pair representing the x and y coordinates of the snake's head
 */
const std::pair<int, int>& Snake::getPosition() const {
    if (body_.empty()) {
        // Return a default position if snake is empty
        static const std::pair<int, int> default_position{0, 0};
        return default_position;
    }
    return body_.front();
}

/**
 * @brief Sets the position of the snake's head.
 * 
 * @param position A pair representing the new x and y coordinates
 */
void Snake::setPosition(const std::pair<int, int>& position) {
    if (body_.empty()) {
        body_.push_back(position);
    } else {
        body_.front() = position;
    }
}

/**
 * @brief Gets the current length of the snake.
 * 
 * @return The number of segments in the snake's body
 */
size_t Snake::getLength() const {
    return body_.size();
}