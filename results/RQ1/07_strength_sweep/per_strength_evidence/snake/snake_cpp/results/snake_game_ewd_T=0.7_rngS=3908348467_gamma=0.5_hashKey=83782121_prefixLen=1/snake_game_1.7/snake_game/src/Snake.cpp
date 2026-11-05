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
 * @brief Constructs a new Snake instance with default starting position.
 * 
 * Initializes the snake with a default starting position and length.
 */
Snake::Snake() : dx_(1), dy_(0) {
    // Initialize snake body with default length
    for (int i = 0; i < kDefaultLength_; ++i) {
        body_.push_back({kDefaultHeadX_ - i, kDefaultHeadY_});
    }
}

/**
 * @brief Moves the snake one step in its current direction.
 * 
 * Updates the snake's position by moving its head one cell forward
 * in the current direction while maintaining the body segments.
 */
void Snake::move() {
    if (body_.empty()) {
        return;
    }

    // Calculate new head position
    auto new_head = body_.front();
    new_head.first += dx_;
    new_head.second += dy_;

    // Insert new head at the beginning
    body_.insert(body_.begin(), new_head);

    // Remove tail (last element)
    body_.pop_back();
}

/**
 * @brief Grows the snake by adding a new segment at the tail.
 * 
 * Increases the snake's length by one segment. This method is typically
 * called when the snake consumes food.
 */
void Snake::grow() {
    if (body_.empty()) {
        return;
    }

    // Get the position of the tail
    auto tail = body_.back();
    
    // Add new segment at the tail position
    body_.push_back(tail);
}

/**
 * @brief Gets the current position of the snake's head.
 * 
 * @return std::pair<int, int> The x,y coordinates of the snake's head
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
 * @return std::vector<std::pair<int, int>> Vector of x,y coordinates for each segment
 */
std::vector<std::pair<int, int>> Snake::get_body_positions() const {
    return body_;
}

/**
 * @brief Sets the direction for the snake's next move.
 * 
 * @param dx Change in x coordinate for the next move
 * @param dy Change in y coordinate for the next move
 */
void Snake::set_direction(int dx, int dy) {
    // Prevent 180-degree turns (can't go backwards)
    if ((dx != 0 && dx_ == 0) || (dy != 0 && dy_ == 0)) {
        dx_ = dx;
        dy_ = dy;
    }
}

/**
 * @brief Checks if the snake has collided with itself.
 * 
 * @return true if the snake's head has collided with any body segment
 * @return false otherwise
 */
bool Snake::check_self_collision() const {
    if (body_.size() < 2) {
        return false;
    }

    auto head = body_.front();
    // Check if head collides with any body segment except the head itself
    for (size_t i = 1; i < body_.size(); ++i) {
        if (head == body_[i]) {
            return true;
        }
    }
    return false;
}