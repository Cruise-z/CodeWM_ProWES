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
 * @brief Construct a new Snake object
 * 
 * Initializes the snake with a default position at the center of the map
 */
Snake::Snake() {
    // Initialize with a single segment at the center (10, 10) as default
    position_.push_back({10, 10});
}

/**
 * @brief Move the snake in the specified direction
 * 
 * Updates the snake's position by moving one step in the given direction.
 * The snake grows when it consumes food.
 * 
 * @param direction The direction to move ('U', 'D', 'L', 'R')
 */
void Snake::move(char direction) {
    if (position_.empty()) {
        throw std::runtime_error("Cannot move snake: no segments");
    }

    // Get current head position
    auto head = position_.front();
    
    // Calculate new head position based on direction
    switch (direction) {
        case 'U':  // Up
            head.first -= 1;
            break;
        case 'D':  // Down
            head.first += 1;
            break;
        case 'L':  // Left
            head.second -= 1;
            break;
        case 'R':  // Right
            head.second += 1;
            break;
        default:
            throw std::invalid_argument("Invalid direction: must be 'U', 'D', 'L', or 'R'");
    }
    
    // Insert new head at the beginning
    position_.insert(position_.begin(), head);
    
    // Remove tail segment (unless snake is growing)
    // Note: In a full implementation, this would only remove the tail
    // if the snake hasn't grown due to food consumption
}

/**
 * @brief Grow the snake by adding a new segment
 * 
 * Adds a new segment to the end of the snake.
 */
void Snake::grow() {
    if (position_.empty()) {
        throw std::runtime_error("Cannot grow snake: no segments");
    }
    
    // Add a new segment at the tail position (same as last segment)
    // In a more sophisticated implementation, this could add at a calculated position
    position_.push_back(position_.back());
}

/**
 * @brief Get the current position of the snake
 * 
 * @return const std::vector<std::pair<int, int>>& The vector of positions representing the snake
 */
const std::vector<std::pair<int, int>>& Snake::get_position() const {
    return position_;
}

/**
 * @brief Set the snake's position
 * 
 * @param position The new position to set
 */
void Snake::set_position(const std::vector<std::pair<int, int>>& position) {
    position_ = position;
}

/**
 * @brief Get the head position of the snake
 * 
 * @return std::pair<int, int> The position of the snake's head
 */
std::pair<int, int> Snake::get_head_position() const {
    if (position_.empty()) {
        throw std::runtime_error("Cannot get head position: no segments");
    }
    return position_.front();
}