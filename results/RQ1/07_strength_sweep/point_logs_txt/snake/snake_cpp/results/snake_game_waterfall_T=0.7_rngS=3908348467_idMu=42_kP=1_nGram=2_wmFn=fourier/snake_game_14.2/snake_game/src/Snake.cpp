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
 * @brief Constructs a new Snake instance.
 *
 * Initializes the snake with a default starting position and length.
 */
Snake::Snake()
    : direction_(Direction::RIGHT) {
    // Initialize with a simple starting body (3 segments)
    body_.push_back(Position(5, 10));  // Head
    body_.push_back(Position(4, 10));  // Segment 1
    body_.push_back(Position(3, 10));  // Segment 2
}

/**
 * @brief Moves the snake in the specified direction.
 *
 * Updates the snake's position based on the given direction.
 * The body follows the head's movement.
 *
 * @param direction The direction to move the snake
 */
void Snake::Move(Direction direction) {
    // Update direction
    direction_ = direction;
    
    // Calculate new head position based on direction
    Position new_head = body_[0];  // Copy head position
    switch (direction) {
        case Direction::UP:
            new_head.y--;
            break;
        case Direction::DOWN:
            new_head.y++;
            break;
        case Direction::LEFT:
            new_head.x--;
            break;
        case Direction::RIGHT:
            new_head.x++;
            break;
    }
    
    // Shift all body segments forward
    // Move each segment to the position of the previous segment
    for (size_t i = body_.size(); i > 0; --i) {
        if (i == 1) {
            body_[i-1] = new_head;  // Move head to new position
        } else {
            body_[i-1] = body_[i-2];  // Move segment to previous segment's position
        }
    }
}

/**
 * @brief Makes the snake grow by adding a new segment.
 *
 * Increases the snake's length by appending a new segment
 * at the tail position.
 */
void Snake::Grow() {
    // Get the tail position (last element)
    Position tail_pos = body_.back();
    
    // Add a new segment at the tail position
    body_.push_back(tail_pos);
}

/**
 * @brief Gets the current head position of the snake.
 *
 * @return The head position as a Position object
 */
Position Snake::GetHeadPosition() const {
    if (body_.empty()) {
        return Position(0, 0);
    }
    return body_[0];
}

/**
 * @brief Gets the current position of the snake's body segments.
 *
 * @return Vector containing all body segment positions
 */
std::vector<Position> Snake::GetBodyPositions() const {
    return body_;
}

/**
 * @brief Sets the snake's head position explicitly.
 *
 * @param position The new head position
 */
void Snake::SetPosition(const Position& position) {
    if (!body_.empty()) {
        body_[0] = position;
    }
}