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
 * @param initial_length Initial length of the snake (minimum 1)
 */
Snake::Snake(const Position& initial_position, uint16_t initial_length)
    : current_direction_(Direction::RIGHT) {
    if (initial_length < 1) {
        throw std::invalid_argument("Snake must have at least one segment");
    }
    
    // Initialize snake with all segments at the same position
    segments_.reserve(initial_length);
    for (uint16_t i = 0; i < initial_length; ++i) {
        segments_.push_back(initial_position);
    }
}

/**
 * @brief Moves the snake in the specified direction.
 * 
 * Updates the snake's head position based on the given direction.
 * The body follows the head's movement.
 * 
 * @param direction Direction to move the snake
 */
void Snake::Move(Direction direction) {
    if (segments_.empty()) {
        return;
    }
    
    // Store the current head position
    Position old_head = segments_.front();
    
    // Calculate new head position based on direction
    Position new_head = old_head;
    switch (direction) {
        case Direction::UP:
            new_head.y -= 1;
            break;
        case Direction::DOWN:
            new_head.y += 1;
            break;
        case Direction::LEFT:
            new_head.x -= 1;
            break;
        case Direction::RIGHT:
            new_head.x += 1;
            break;
    }
    
    // Update direction
    current_direction_ = direction;
    
    // Shift all segments to follow the head
    for (size_t i = segments_.size() - 1; i > 0; --i) {
        segments_[i] = segments_[i - 1];
    }
    
    // Set new head position
    segments_[0] = new_head;
}

/**
 * @brief Makes the snake grow by one segment.
 * 
 * Increases the snake's length by adding a new segment at the tail.
 * This is typically called when the snake consumes food.
 */
void Snake::Grow() {
    if (segments_.empty()) {
        return;
    }
    
    // Add new segment at the tail position
    Position tail = segments_.back();
    segments_.push_back(tail);
}

/**
 * @brief Gets the current position of the snake's head.
 * 
 * @return Position of the snake's head
 */
Position Snake::GetPosition() const {
    if (segments_.empty()) {
        return Position{0, 0};
    }
    return segments_.front();
}

/**
 * @brief Gets the current length of the snake.
 * 
 * @return Length of the snake
 */
uint16_t Snake::GetLength() const {
    return static_cast<uint16_t>(segments_.size());
}

/**
 * @brief Checks if the snake has collided with itself.
 * 
 * @return True if the snake has collided with itself, false otherwise
 */
bool Snake::HasCollidedWithSelf() const {
    if (segments_.size() < 2) {
        return false;
    }
    
    // Check if head collides with any body segment
    Position head = segments_.front();
    for (size_t i = 1; i < segments_.size(); ++i) {
        if (head.x == segments_[i].x && head.y == segments_[i].y) {
            return true;
        }
    }
    
    return false;
}