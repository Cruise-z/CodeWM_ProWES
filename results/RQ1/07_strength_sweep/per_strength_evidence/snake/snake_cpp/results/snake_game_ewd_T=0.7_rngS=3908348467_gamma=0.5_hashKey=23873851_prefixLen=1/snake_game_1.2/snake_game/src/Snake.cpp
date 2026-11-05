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

// Define static constants
const std::pair<int, int> Snake::kDefaultStartPos_ = {10, 10};
const std::pair<int, int> Snake::kDefaultDirection_ = {0, -1};

/**
 * @brief Constructs a new Snake object.
 * 
 * Initializes the snake with a default starting position and direction.
 */
Snake::Snake() 
    : body_{kDefaultStartPos_},
      direction_(kDefaultDirection_) {
}

/**
 * @brief Moves the snake one step in its current direction.
 * 
 * Updates the snake's position based on its current direction.
 * The snake's body follows behind its head.
 */
void Snake::move() {
    if (body_.empty()) {
        return;
    }
    
    // Save the current head position
    auto head = body_.front();
    
    // Calculate new head position based on direction
    auto new_head = std::make_pair(head.first + direction_.first, 
                                   head.second + direction_.second);
    
    // Insert new head at the beginning of the body
    body_.insert(body_.begin(), new_head);
    
    // Remove the tail (last segment) to simulate movement
    body_.pop_back();
}

/**
 * @brief Grows the snake by adding a new segment to its body.
 * 
 * Called when the snake consumes food. Adds a new segment to the end of the snake.
 */
void Snake::grow() {
    if (body_.empty()) {
        return;
    }
    
    // Get the position of the last segment (tail)
    auto tail = body_.back();
    
    // Add new segment at the same position as the tail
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
 * @brief Gets the current direction of the snake.
 * 
 * @return std::pair<int, int> The direction vector (dx, dy) representing the snake's movement direction.
 */
std::pair<int, int> Snake::get_direction() const {
    return direction_;
}

/**
 * @brief Sets the direction of the snake.
 * 
 * @param dx The change in x coordinate for the new direction.
 * @param dy The change in y coordinate for the new direction.
 */
void Snake::set_direction(int dx, int dy) {
    // Prevent 180-degree turns
    if ((dx != 0 || dy != 0) && 
        !(dx == -direction_.first && dy == -direction_.second)) {
        direction_.first = dx;
        direction_.second = dy;
    }
}

/**
 * @brief Gets the current length of the snake.
 * 
 * @return size_t The number of segments in the snake's body.
 */
size_t Snake::get_length() const {
    return body_.size();
}