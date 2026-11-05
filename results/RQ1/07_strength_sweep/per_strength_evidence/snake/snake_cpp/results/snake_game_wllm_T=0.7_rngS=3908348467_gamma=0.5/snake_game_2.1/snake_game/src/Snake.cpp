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
 * Initializes the snake with a default starting position at (0, 0).
 */
Snake::Snake()
    : body_({{0, 0}}),
      current_direction_(Direction::RIGHT) {
}

/**
 * @brief Moves the snake in the specified direction.
 * 
 * Updates the snake's position by adding a new head segment in the
 * given direction and removing the tail segment.
 * 
 * @param direction The direction to move the snake.
 */
void Snake::Move(Direction direction) {
    if (body_.empty()) {
        return;
    }

    // Store the current head position
    auto head = body_.front();
    
    // Calculate new head position based on direction
    switch (direction) {
        case Direction::UP:
            head.second -= 1;
            break;
        case Direction::DOWN:
            head.second += 1;
            break;
        case Direction::LEFT:
            head.first -= 1;
            break;
        case Direction::RIGHT:
            head.first += 1;
            break;
    }
    
    // Add new head
    body_.insert(body_.begin(), head);
    
    // Remove tail
    body_.pop_back();
    
    // Update direction
    current_direction_ = direction;
}

/**
 * @brief Makes the snake grow by adding a new segment.
 * 
 * Adds a new segment to the end of the snake's body.
 * This is typically called when the snake consumes food.
 */
void Snake::Grow() {
    if (body_.empty()) {
        return;
    }
    
    // Add a new segment at the tail position
    body_.push_back(body_.back());
}

/**
 * @brief Gets the current positions of all snake segments.
 * 
 * Returns a vector of coordinate pairs representing the positions
 * of each segment of the snake's body.
 * 
 * @return const std::vector<std::pair<int, int>>& Vector of snake segment positions.
 */
const std::vector<std::pair<int, int>>& Snake::GetPosition() const {
    return body_;
}

/**
 * @brief Checks if the snake has collided with itself.
 * 
 * Determines whether the snake's head has intersected with any part
 * of its own body.
 * 
 * @return bool True if collision detected, false otherwise.
 */
bool Snake::HasCollision() const {
    if (body_.size() < 2) {
        return false;
    }
    
    // Get the head position
    auto head = body_.front();
    
    // Check if head collides with any body segment (excluding the head itself)
    auto body_segments = body_;
    body_segments.erase(body_segments.begin()); // Remove head
    
    return std::find(body_segments.begin(), body_segments.end(), head) != body_segments.end();
}