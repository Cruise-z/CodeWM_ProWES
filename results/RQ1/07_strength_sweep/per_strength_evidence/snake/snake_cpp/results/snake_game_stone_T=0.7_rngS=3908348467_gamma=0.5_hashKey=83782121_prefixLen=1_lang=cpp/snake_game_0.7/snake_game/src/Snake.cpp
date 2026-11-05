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
 * Initializes the snake with a default starting position and length.
 */
Snake::Snake() : direction_(1) {  // Start moving right
    // Initialize with a simple body (3 segments)
    body_.push_back({10, 10});  // Head
    body_.push_back({9, 10});   // Body segment
    body_.push_back({8, 10});   // Body segment
}

/**
 * @brief Moves the snake one step in its current direction.
 * 
 * Updates the snake's position based on its current direction.
 * The snake's body follows the head's movement.
 */
void Snake::Move() {
    if (body_.empty()) {
        return;
    }

    // Save the current head position
    auto head = body_.front();
    
    // Calculate new head position based on direction
    switch (direction_) {
        case 0:  // Up
            head.second--;
            break;
        case 1:  // Right
            head.first++;
            break;
        case 2:  // Down
            head.second++;
            break;
        case 3:  // Left
            head.first--;
            break;
        default:
            throw std::invalid_argument("Invalid snake direction");
    }
    
    // Shift all body segments forward
    for (size_t i = body_.size() - 1; i > 0; --i) {
        body_[i] = body_[i - 1];
    }
    
    // Set new head position
    body_[0] = head;
}

/**
 * @brief Makes the snake grow by adding a new segment.
 * 
 * This method is called when the snake consumes food, causing it to
 * increase in length by one segment.
 */
void Snake::Grow() {
    if (body_.empty()) {
        return;
    }
    
    // Add a new segment at the tail position
    auto tail = body_.back();
    body_.push_back(tail);
}

/**
 * @brief Gets the current position of the snake's head.
 * 
 * @return std::pair<int, int> The x and y coordinates of the snake's head.
 */
std::pair<int, int> Snake::GetPosition() const {
    if (body_.empty()) {
        return {0, 0};
    }
    return body_.front();
}

/**
 * @brief Gets the current length of the snake.
 * 
 * @return size_t The number of segments in the snake.
 */
size_t Snake::GetLength() const {
    return body_.size();
}