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

// Static constant definitions
const Point Snake::kDefaultStartPos_ = {10, 10};
const Point Snake::kDefaultDirection_ = {0, 1};  // Moving upward

/**
 * @brief Construct a new Snake object.
 * 
 * Initializes the snake with a default starting position and length.
 */
Snake::Snake() : direction_(kDefaultDirection_) {
    // Initialize snake with 3 segments
    body_.push_back({kDefaultStartPos_.first - 1, kDefaultStartPos_.second});
    body_.push_back(kDefaultStartPos_);
    body_.push_back({kDefaultStartPos_.first + 1, kDefaultStartPos_.second});
}

/**
 * @brief Move the snake one step in its current direction.
 * 
 * Updates the snake's position by moving its head one cell forward
 * in the current direction and shifting the rest of the body accordingly.
 */
void Snake::move() {
    if (body_.empty()) {
        return;
    }

    // Save the current head position
    Point old_head = body_.front();
    
    // Calculate new head position based on direction
    Point new_head = {
        old_head.first + direction_.first,
        old_head.second + direction_.second
    };
    
    // Shift all body segments one position forward
    for (size_t i = body_.size() - 1; i > 0; --i) {
        body_[i] = body_[i - 1];
    }
    
    // Set new head position
    body_[0] = new_head;
}

/**
 * @brief Grow the snake by adding a new segment at the tail.
 * 
 * This method is called when the snake consumes food, extending its length
 * by one segment at the end of its body.
 */
void Snake::grow() {
    if (body_.empty()) {
        return;
    }

    // Add new segment at the tail (last element)
    Point tail = body_.back();
    body_.push_back(tail);
}

/**
 * @brief Get the current position of the snake's head.
 * 
 * @return Point The coordinates of the snake's head.
 */
Point Snake::get_head_position() const {
    if (body_.empty()) {
        return {0, 0};
    }
    return body_.front();
}

/**
 * @brief Get the current positions of all segments of the snake.
 * 
 * @return std::vector<Point> Vector containing all snake segment positions.
 */
std::vector<Point> Snake::get_body_positions() const {
    return body_;
}

/**
 * @brief Set the direction of the snake's movement.
 * 
 * @param direction The new direction for the snake (e.g., up, down, left, right).
 */
void Snake::set_direction(const Point& direction) {
    // Prevent 180-degree turns (can't reverse directly)
    if ((direction.first == -direction_.first && direction.second == -direction_.second)) {
        return;
    }
    
    direction_ = direction;
}

/**
 * @brief Get the current direction of the snake.
 * 
 * @return Point The current movement direction of the snake.
 */
Point Snake::get_direction() const {
    return direction_;
}