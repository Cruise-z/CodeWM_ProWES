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
Snake::Snake() : direction_(10) {  // Default direction: right
    // Initialize with a simple body (3 segments)
    body_.push_back({10, 10});  // Head
    body_.push_back({9, 10});   // Body segment
    body_.push_back({8, 10});   // Body segment
}

/**
 * @brief Moves the snake one step in the current direction.
 * 
 * Updates the snake's body positions by shifting them forward and adding
 * a new head position based on the current direction.
 */
void Snake::move() {
    if (body_.empty()) {
        return;
    }

    // Get the current head position
    auto head = body_.front();
    
    // Calculate new head position based on direction
    switch (direction_) {
        case 1:   // Up
            head.second -= 1;
            break;
        case -1:  // Down
            head.second += 1;
            break;
        case 10:  // Right
            head.first += 1;
            break;
        case -10: // Left
            head.first -= 1;
            break;
    }
    
    // Shift all body segments forward
    for (size_t i = body_.size() - 1; i > 0; --i) {
        body_[i] = body_[i - 1];
    }
    
    // Set new head position
    body_[0] = head;
}

/**
 * @brief Grows the snake by adding a new segment at the tail.
 * 
 * This method should be called when the snake consumes food to increase
 * its length.
 */
void Snake::grow() {
    if (body_.empty()) {
        return;
    }
    
    // Add a new segment at the tail position
    body_.push_back(body_.back());
}

/**
 * @brief Gets the current position of the snake's head.
 * 
 * @return std::pair<int, int> The x and y coordinates of the snake's head
 */
std::pair<int, int> Snake::getHeadPosition() const {
    if (body_.empty()) {
        return {0, 0};
    }
    return body_.front();
}

/**
 * @brief Gets the current position of the snake's tail.
 * 
 * @return std::pair<int, int> The x and y coordinates of the snake's tail
 */
std::pair<int, int> Snake::getTailPosition() const {
    if (body_.empty()) {
        return {0, 0};
    }
    return body_.back();
}

/**
 * @brief Gets the entire body of the snake.
 * 
 * @return std::vector<std::pair<int, int>> Vector containing all body segments
 */
std::vector<std::pair<int, int>> Snake::getBody() const {
    return body_;
}

/**
 * @brief Sets the snake's current direction.
 * 
 * @param direction The new direction for the snake (1 for up, -1 for down, 
 *                  10 for right, -10 for left)
 */
void Snake::setDirection(int direction) {
    // Prevent 180-degree turns
    if ((direction == 1 && direction_ != -1) ||
        (direction == -1 && direction_ != 1) ||
        (direction == 10 && direction_ != -10) ||
        (direction == -10 && direction_ != 10)) {
        direction_ = direction;
    }
}

/**
 * @brief Gets the snake's current direction.
 * 
 * @return int The current direction of the snake
 */
int Snake::getDirection() const {
    return direction_;
}

/**
 * @brief Sets the snake's head position directly.
 * 
 * @param position The new head position as (x, y) coordinates
 */
void Snake::setPosition(std::pair<int, int> position) {
    if (!body_.empty()) {
        body_[0] = position;
    }
}