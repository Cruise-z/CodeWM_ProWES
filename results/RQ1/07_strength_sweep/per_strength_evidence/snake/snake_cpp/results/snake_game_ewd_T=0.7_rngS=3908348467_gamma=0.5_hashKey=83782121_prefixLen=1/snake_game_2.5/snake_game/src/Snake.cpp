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
 * Initializes the snake with a default starting position and length.
 */
Snake::Snake() 
    : body_(kDefaultInitialLength),
      direction_(kMoveRight) {
    // Initialize the snake body with default starting position
    for (int i = 0; i < kDefaultInitialLength; ++i) {
        body_[i] = {kDefaultInitialX - i, kDefaultInitialY};
    }
}

/**
 * @brief Moves the snake one step in its current direction.
 * 
 * Updates the snake's position based on its current direction.
 * The tail segment is removed, and a new head segment is added
 * in the direction of movement.
 */
void Snake::move() {
    if (body_.empty()) {
        return;
    }
    
    // Calculate new head position
    auto head = body_.front();
    head.first += direction_.first;
    head.second += direction_.second;
    
    // Add new head
    body_.insert(body_.begin(), head);
    
    // Remove tail
    body_.pop_back();
}

/**
 * @brief Grows the snake by adding a new segment to its body.
 * 
 * Increases the snake's length by adding a new segment at the tail.
 * This method is typically called when the snake consumes food.
 */
void Snake::grow() {
    if (body_.empty()) {
        return;
    }
    
    // Add new segment at the tail position
    body_.push_back(body_.back());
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
 * @return std::vector<std::pair<int, int>> Vector of x,y coordinates for each segment.
 */
std::vector<std::pair<int, int>> Snake::get_body_positions() const {
    return body_;
}

/**
 * @brief Checks if the snake has collided with itself.
 * 
 * @return true if the snake's head has collided with any part of its body, false otherwise.
 */
bool Snake::check_self_collision() const {
    if (body_.size() < 2) {
        return false;
    }
    
    const auto head = body_.front();
    // Check if head collides with any body segment (excluding the head itself)
    for (size_t i = 1; i < body_.size(); ++i) {
        if (body_[i] == head) {
            return true;
        }
    }
    return false;
}