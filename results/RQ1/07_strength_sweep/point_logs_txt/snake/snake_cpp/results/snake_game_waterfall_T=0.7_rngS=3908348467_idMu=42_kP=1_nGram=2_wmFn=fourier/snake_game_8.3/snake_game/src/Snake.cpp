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
Snake::Snake() : direction_(1, 0) {  // Start moving right
    // Initialize snake at center of 10x10 map (position 5,5)
    segments_.push_back({5, 5});
}

/**
 * @brief Move the snake in the specified direction.
 *
 * @param dx Change in x coordinate
 * @param dy Change in y coordinate
 */
void Snake::Move(int dx, int dy) {
    // Update direction
    direction_ = {dx, dy};
    
    // Calculate new head position
    auto head = segments_.front();
    auto new_head = std::make_pair(head.first + dx, head.second + dy);
    
    // Add new head
    segments_.insert(segments_.begin(), new_head);
    
    // Remove tail (unless growing)
    segments_.pop_back();
}

/**
 * @brief Grow the snake by adding a new segment at the tail.
 */
void Snake::Grow() {
    // Get the position of the tail
    auto tail = segments_.back();
    
    // Add new segment at the tail position
    segments_.push_back(tail);
}

/**
 * @brief Get the current position of the snake.
 *
 * @return Vector of coordinate pairs representing the snake segments
 */
const std::vector<std::pair<int, int>>& Snake::GetPosition() const {
    return segments_;
}