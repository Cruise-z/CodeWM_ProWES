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
Snake::Snake() : direction_(1, 0) {
    // Initialize with a simple body consisting of one segment at position (10, 10)
    body_.push_back({10, 10});
}

/**
 * @brief Moves the snake one step in its current direction.
 * 
 * Updates the snake's head position based on its current direction.
 * The rest of the body follows the head.
 */
void Snake::move() {
    if (body_.empty()) {
        return;
    }

    // Save the current head position
    auto head = body_.front();
    
    // Calculate new head position based on direction
    head.first += direction_.first;
    head.second += direction_.second;
    
    // Shift all body segments forward (remove tail, add new head)
    body_.pop_back();
    body_.insert(body_.begin(), head);
}

/**
 * @brief Grows the snake by adding a new segment at the tail.
 * 
 * This method is called when the snake consumes food, increasing its length.
 */
void Snake::grow() {
    if (body_.empty()) {
        return;
    }
    
    // Get the current tail position
    auto tail = body_.back();
    
    // Add a new segment at the tail position
    body_.push_back(tail);
}

/**
 * @brief Sets the snake's current direction.
 * 
 * @param dx Change in x-coordinate for the next move
 * @param dy Change in y-coordinate for the next move
 */
void Snake::setDirection(int dx, int dy) {
    // Prevent 180-degree turns (can't reverse direction directly)
    if ((dx != 0 && direction_.first == 0) || (dy != 0 && direction_.second == 0)) {
        direction_.first = dx;
        direction_.second = dy;
    }
}

/**
 * @brief Gets the current head position of the snake.
 * 
 * @return std::pair<int, int> The x and y coordinates of the snake's head
 */
std::pair<int, int> Snake::getPosition() const {
    if (body_.empty()) {
        return {0, 0};
    }
    return body_.front();
}

/**
 * @brief Sets the snake's head position.
 * 
 * @param x The new x-coordinate for the snake's head
 * @param y The new y-coordinate for the snake's head
 */
void Snake::setPosition(int x, int y) {
    if (!body_.empty()) {
        body_.front().first = x;
        body_.front().second = y;
    }
}

/**
 * @brief Gets the current length of the snake.
 * 
 * @return size_t The number of segments in the snake's body
 */
size_t Snake::getLength() const {
    return body_.size();
}