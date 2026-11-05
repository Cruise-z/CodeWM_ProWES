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
 * Creates a snake with a default initial position and length.
 */
Snake::Snake() : direction_(Direction::RIGHT) {
    // Initialize with a default body consisting of 3 segments
    body_.push_back({5, 5});  // Head
    body_.push_back({4, 5});  // Body segment
    body_.push_back({3, 5});  // Tail
}

/**
 * @brief Moves the snake one step in its current direction.
 * 
 * Updates the snake's position by moving it forward according to its
 * current direction. The tail segment is removed, and a new head segment
 * is added at the new position.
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
            head.second--;  // Move up (decrease y)
            break;
        case Direction::DOWN:
            head.second++;  // Move down (increase y)
            break;
        case Direction::LEFT:
            head.first--;   // Move left (decrease x)
            break;
        case Direction::RIGHT:
            head.first++;   // Move right (increase x)
            break;
    }
    
    // Add new head position
    body_.insert(body_.begin(), head);
    
    // Remove tail segment
    body_.pop_back();
}

/**
 * @brief Causes the snake to grow by adding a new segment.
 * 
 * Increases the snake's length by one segment. The new segment is added
 * at the tail position, effectively extending the snake's body.
 */
void Snake::grow() {
    if (body_.empty()) {
        return;
    }
    
    // Get the current tail position
    auto tail = body_.back();
    
    // Add new segment at the tail position
    body_.push_back(tail);
}

/**
 * @brief Gets the current position of the snake's head.
 * 
 * @return std::pair<int, int> The x,y coordinates of the snake's head.
 */
std::pair<int, int> Snake::get_head_position() const {
    if (body_.empty()) {
        return {0, 0};
    }
    return body_.front();
}

/**
 * @brief Gets the current positions of all snake segments.
 * 
 * @return std::vector<std::pair<int, int>> Vector containing all segment positions.
 */
std::vector<std::pair<int, int>> Snake::get_body_positions() const {
    return body_;
}

/**
 * @brief Checks if the snake has collided with itself.
 * 
 * @return bool True if the snake's head has collided with any of its body segments.
 */
bool Snake::check_self_collision() const {
    if (body_.size() < 2) {
        return false;
    }
    
    auto head = body_.front();
    
    // Check if head collides with any body segment (excluding the head itself)
    for (size_t i = 1; i < body_.size(); ++i) {
        if (head == body_[i]) {
            return true;
        }
    }
    
    return false;
}