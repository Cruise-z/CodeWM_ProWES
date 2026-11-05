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
    : head_position_{10, 10},
      length_(1),
      current_direction_(Direction::RIGHT) {
    // Initialize body as empty since snake starts with only head
    body_.clear();
}

/**
 * @brief Moves the snake in the specified direction.
 * 
 * Updates the snake's position based on the given direction.
 * The snake's body follows the head position in the next frame.
 * 
 * @param direction The direction to move the snake
 */
void Snake::move(Direction direction) {
    // Store previous head position for body movement
    auto previous_head = head_position_;
    
    // Update head position based on direction
    switch (direction) {
        case Direction::UP:
            head_position_.second -= 1;
            break;
        case Direction::DOWN:
            head_position_.second += 1;
            break;
        case Direction::LEFT:
            head_position_.first -= 1;
            break;
        case Direction::RIGHT:
            head_position_.first += 1;
            break;
    }
    
    // Update body positions (each segment follows the previous one)
    if (!body_.empty()) {
        // Shift all body segments to follow the previous head position
        for (size_t i = body_.size(); i > 0; --i) {
            if (i == 1) {
                body_[i-1] = previous_head;
            } else {
                body_[i-1] = body_[i-2];
            }
        }
    }
    
    // Update current direction
    current_direction_ = direction;
}

/**
 * @brief Grows the snake by one segment.
 * 
 * Increases the snake's length by adding a new segment at the tail.
 * This is typically called when the snake consumes food.
 */
void Snake::grow() {
    // If snake has no body yet, we need to initialize it
    if (body_.empty() && length_ > 1) {
        // This shouldn't happen in normal gameplay, but just in case
        body_.push_back(head_position_);
    } else if (!body_.empty()) {
        // Get the last body segment position
        auto tail_segment = body_.back();
        body_.push_back(tail_segment);
    } else {
        // No body yet, so add the first body segment
        body_.push_back(head_position_);
    }
    
    // Increase the length
    length_++;
}

/**
 * @brief Gets the current position of the snake's head.
 * 
 * @return A pair representing the x and y coordinates of the snake's head
 */
std::pair<int, int> Snake::get_head_position() const {
    return head_position_;
}

/**
 * @brief Gets the current length of the snake.
 * 
 * @return The number of segments in the snake
 */
size_t Snake::get_length() const {
    return length_;
}

/**
 * @brief Sets the position of the snake's head.
 * 
 * @param position The new head position as a pair (x, y)
 */
void Snake::set_position(std::pair<int, int> position) {
    head_position_ = position;
}