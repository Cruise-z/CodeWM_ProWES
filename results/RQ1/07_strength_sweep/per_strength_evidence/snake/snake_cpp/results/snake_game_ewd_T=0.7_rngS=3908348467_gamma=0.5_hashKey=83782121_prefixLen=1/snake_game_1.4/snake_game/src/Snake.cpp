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
    : head_position_(10, 10),
      body_positions_{{10, 10}},
      current_direction_(Direction::RIGHT) {
}

/**
 * @brief Moves the snake one step in its current direction.
 * 
 * Updates the snake's position by moving its head one grid cell forward
 * in the current direction. The body follows the head's movement.
 */
void Snake::move() {
    // Calculate new head position based on current direction
    std::pair<int, int> new_head_position = head_position_;
    
    switch (current_direction_) {
        case Direction::UP:
            new_head_position.second -= 1;
            break;
        case Direction::DOWN:
            new_head_position.second += 1;
            break;
        case Direction::LEFT:
            new_head_position.first -= 1;
            break;
        case Direction::RIGHT:
            new_head_position.first += 1;
            break;
    }
    
    // Update head position
    head_position_ = new_head_position;
    
    // Shift body positions - move each segment to the position of the previous segment
    for (size_t i = body_positions_.size(); i > 0; --i) {
        if (i == 1) {
            // First segment (after head) gets the old head position
            body_positions_[i-1] = head_position_;
        } else {
            // Other segments get the position of the previous segment
            body_positions_[i-1] = body_positions_[i-2];
        }
    }
}

/**
 * @brief Grows the snake by adding a new segment to its body.
 * 
 * Increases the snake's length by one segment. This method is typically
 * called when the snake consumes food.
 */
void Snake::grow() {
    // Add a new segment at the tail position (last element in body_positions_)
    if (!body_positions_.empty()) {
        body_positions_.push_back(body_positions_.back());
    } else {
        // If body is empty (should not happen normally), add a segment at head position
        body_positions_.push_back(head_position_);
    }
}

/**
 * @brief Gets the current position of the snake's head.
 * 
 * @return std::pair<int, int> The row and column coordinates of the snake's head.
 */
std::pair<int, int> Snake::get_head_position() const {
    return head_position_;
}

/**
 * @brief Gets the current positions of all segments of the snake.
 * 
 * @return std::vector<std::pair<int, int>> Vector containing row and column
 *         coordinates of each segment of the snake's body.
 */
std::vector<std::pair<int, int>> Snake::get_body_positions() const {
    return body_positions_;
}