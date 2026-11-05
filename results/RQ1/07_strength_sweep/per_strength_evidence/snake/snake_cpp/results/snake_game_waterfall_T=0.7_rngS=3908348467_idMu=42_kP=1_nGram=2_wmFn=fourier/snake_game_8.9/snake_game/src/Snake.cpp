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
 * @brief Construct a new Snake object.
 *
 * Initializes the snake at the center of a 10x10 map.
 */
Snake::Snake() {
    // Initialize snake at default center position
    positions_.push_back({kDefaultX, kDefaultY});
}

/**
 * @brief Move the snake in the specified direction.
 *
 * @param direction The direction to move ('U', 'D', 'L', 'R')
 */
void Snake::Move(char direction) {
    if (positions_.empty()) {
        return;
    }

    // Get the current head position
    auto head = positions_.front();

    // Calculate new head position based on direction
    switch (direction) {
        case 'U':
            head.second--;  // Move up (decrease y)
            break;
        case 'D':
            head.second++;  // Move down (increase y)
            break;
        case 'L':
            head.first--;   // Move left (decrease x)
            break;
        case 'R':
            head.first++;   // Move right (increase x)
            break;
        default:
            // Invalid direction, do nothing
            return;
    }

    // Add new head position
    positions_.insert(positions_.begin(), head);
    
    // Remove tail segment (unless growing)
    positions_.pop_back();
}

/**
 * @brief Grow the snake by adding a new segment at the tail.
 */
void Snake::Grow() {
    if (positions_.empty()) {
        return;
    }
    
    // Get the current tail position
    auto tail = positions_.back();
    
    // Add new segment at the tail position
    positions_.push_back(tail);
}

/**
 * @brief Get the current position of the snake.
 *
 * @return Vector of coordinate pairs representing snake segments
 */
const std::vector<std::pair<int, int>>& Snake::GetPosition() const {
    return positions_;
}