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
    // Initialize snake at center of 10x10 map (position 5,5)
    positions_.push_back({5, 5});
}

/**
 * @brief Move the snake in the specified direction.
 *
 * @param dx Change in x coordinate
 * @param dy Change in y coordinate
 */
void Snake::Move(int dx, int dy) {
    if (positions_.empty()) {
        return;
    }
    
    // Calculate new head position
    auto head = positions_.front();
    head.first += dx;
    head.second += dy;
    
    // Add new head position
    positions_.insert(positions_.begin(), head);
    
    // Remove tail (unless snake is growing)
    // Note: In a real implementation, the tail would only be removed 
    // after checking if the snake grows (e.g., after eating food)
    // For now, just remove the last segment
    if (!positions_.empty()) {
        positions_.pop_back();
    }
}

/**
 * @brief Grow the snake by adding a new segment at the tail.
 */
void Snake::Grow() {
    if (positions_.empty()) {
        return;
    }
    
    // Get the tail position
    auto tail = positions_.back();
    
    // Add new segment at the tail (same position as current tail)
    // In a more realistic implementation, the tail segment should remain at its
    // current position, and the new segment should be added to that location.
    // For simplicity here, we add it to the tail position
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