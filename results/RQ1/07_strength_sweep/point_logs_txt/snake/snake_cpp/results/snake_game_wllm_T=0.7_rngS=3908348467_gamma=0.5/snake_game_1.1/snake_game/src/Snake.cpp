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
 * @param initial_position Initial position of the snake's head
 * @param initial_length Initial length of the snake (default: 1)
 */
Snake::Snake(const Position& initial_position, uint16_t initial_length)
    : head_position_(initial_position),
      current_direction_(Direction::RIGHT),
      length_(initial_length) {
    // Initialize body positions with the head position repeated 'length_' times
    body_positions_.assign(initial_length, initial_position);
}

/**
 * @brief Moves the snake in the specified direction.
 * 
 * Updates the snake's head position based on the current direction.
 * 
 * @param direction Direction to move the snake
 */
void Snake::Move(Direction direction) {
    // Store the current head position for later use in body update
    Position old_head_position = head_position_;
    
    // Update head position based on direction
    switch (direction) {
        case Direction::UP:
            head_position_.y--;
            break;
        case Direction::DOWN:
            head_position_.y++;
            break;
        case Direction::LEFT:
            head_position_.x--;
            break;
        case Direction::RIGHT:
            head_position_.x++;
            break;
    }
    
    // Update the current direction
    current_direction_ = direction;
    
    // Shift body positions: move each segment to the position of the previous segment
    for (size_t i = body_positions_.size() - 1; i > 0; --i) {
        body_positions_[i] = body_positions_[i - 1];
    }
    
    // Update the head position
    body_positions_[0] = head_position_;
}

/**
 * @brief Makes the snake grow by one segment.
 * 
 * Increases the snake's length by adding a new segment at the tail.
 */
void Snake::Grow() {
    // Add a new segment at the tail position (last element in body_positions_)
    if (!body_positions_.empty()) {
        Position tail_position = body_positions_.back();
        body_positions_.push_back(tail_position);
        length_++;
    }
}

/**
 * @brief Gets the current position of the snake's head.
 * 
 * @return Position of the snake's head
 */
Position Snake::GetPosition() const {
    return head_position_;
}

/**
 * @brief Gets the current length of the snake.
 * 
 * @return Length of the snake
 */
uint16_t Snake::GetLength() const {
    return length_;
}

/**
 * @brief Checks if the snake has collided with itself.
 * 
 * @return True if the snake has collided with itself, false otherwise
 */
bool Snake::HasCollidedWithSelf() const {
    // Check if head position matches any body segment position
    auto head_it = std::find(body_positions_.begin() + 1, body_positions_.end(), head_position_);
    return head_it != body_positions_.end();
}