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
#include <stdexcept>

/**
 * @brief Constructs a new Snake instance.
 * 
 * Initializes the snake with a default starting position at (0, 0).
 */
Snake::Snake() : body_({{0, 0}}) {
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
    
    // Get current head position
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
}

/**
 * @brief Makes the snake grow by adding a new head segment.
 * 
 * The snake grows when it consumes food. This method adds a new
 * head segment at the current head position.
 */
void Snake::Grow() {
    if (body_.empty()) {
        return;
    }
    
    // Get current head position
    auto head = body_.front();
    
    // Add new head (same position as current head)
    body_.insert(body_.begin(), head);
}

/**
 * @brief Gets the current positions of all body segments.
 * 
 * @return std::vector<std::pair<int, int>> Vector of (x, y) coordinates
 *         representing the snake's body segments.
 */
const std::vector<std::pair<int, int>>& Snake::GetPosition() const {
    return body_;
}