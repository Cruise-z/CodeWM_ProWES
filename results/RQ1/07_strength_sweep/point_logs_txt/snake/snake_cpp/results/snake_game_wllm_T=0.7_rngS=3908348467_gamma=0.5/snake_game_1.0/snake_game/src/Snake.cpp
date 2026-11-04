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
    // Initialize the body positions with the head position
    body_positions_.reserve(initial_length);
    for (uint16_t i = 0; i < initial_length; ++i) {
        body_positions_.push_back(initial_position);
    }
}

/**
 * @brief Moves the snake in the specified direction.
 * 
 * Updates the snake's head position based on the current direction.
 * 
 * @param direction Direction to move the snake
 */
void Snake::Move(Direction direction) {
    // Store the current head position before moving
    Position old_head = head_position_;
    
    // Update head position based on direction
    switch (direction) {
        case Direction::UP:
            head_position_.y -= 1;
            break;
        case Direction::DOWN:
            head_position_.y += 1;
            break;
        case Direction::LEFT:
            head_position_.x -= 1;
            break;
        case Direction::RIGHT:
            head_position_.x += 1;
            break;
    }
    
    // Update the body positions
    // Shift all body positions to the next segment
    for (size_t i = body_positions_.size() - 1; i > 0; --i) {
        body_positions_[i] = body_positions_[i - 1];
    }
    
    // Set the new head position
    body_positions_[0] = old_head;
    
    // Update current direction
    current_direction_ = direction;
}

/**
 * @brief Makes the snake grow by one segment.
 * 
 * Increases the snake's length by adding a new segment at the tail.
 */
void Snake::Grow() {
    // Add a new segment at the tail (last position in body)
    if (!body_positions_.empty()) {
        Position tail = body_positions_.back();
        body_positions_.push_back(tail);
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
    // Check if the head position collides with any body segment
    for (size_t i = 1; i < body_positions_.size(); ++i) {
        if (head_position_.x == body_positions_[i].x && 
            head_position_.y == body_positions_[i].y) {
            return true;
        }
    }
    return false;
}