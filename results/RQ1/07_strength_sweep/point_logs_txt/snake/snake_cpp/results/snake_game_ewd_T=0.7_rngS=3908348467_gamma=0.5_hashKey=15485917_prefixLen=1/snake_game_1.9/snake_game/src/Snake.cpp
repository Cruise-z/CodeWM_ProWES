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
    : body_({{10, 10}, {10, 9}, {10, 8}}),  // Default body with length 3
      direction_(kDefaultDirection) {
}

/**
 * @brief Moves the snake one step in the current direction.
 * 
 * Updates the snake's position based on its current direction.
 * The snake's body follows the head position in the next frame.
 */
void Snake::move() {
    if (body_.empty()) {
        return;
    }
    
    // Save current head position
    auto head = body_.front();
    
    // Calculate new head position based on direction
    head.first += direction_.first;
    head.second += direction_.second;
    
    // Shift all body segments forward
    for (size_t i = body_.size() - 1; i > 0; --i) {
        body_[i] = body_[i - 1];
    }
    
    // Set new head position
    body_[0] = head;
}

/**
 * @brief Grows the snake by one unit.
 * 
 * Increases the snake's length by appending a new segment to its body.
 * This method is typically called when the snake consumes food.
 * 
 * @return bool True if the snake grew successfully, false otherwise.
 */
bool Snake::grow() {
    if (body_.empty()) {
        return false;
    }
    
    // Get the tail position (last element)
    auto tail = body_.back();
    
    // Add new segment at tail position
    body_.push_back(tail);
    
    return true;
}

/**
 * @brief Sets the snake's current direction.
 * 
 * @param direction The new direction for the snake (e.g., {1, 0} for right).
 */
void Snake::setDirection(const std::pair<int, int>& direction) {
    // Prevent 180-degree turns (can't reverse direction)
    if ((direction.first != 0 && direction.first == -direction_.first) ||
        (direction.second != 0 && direction.second == -direction_.second)) {
        return;
    }
    
    direction_ = direction;
}

/**
 * @brief Gets the current position of the snake's head.
 * 
 * @return std::pair<int, int> The x,y coordinates of the snake's head.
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
 * @param position The new head position as x,y coordinates.
 */
void Snake::setPosition(const std::pair<int, int>& position) {
    if (body_.empty()) {
        body_.push_back(position);
    } else {
        body_.front() = position;
    }
}

/**
 * @brief Gets the current length of the snake.
 * 
 * @return int The number of segments in the snake's body.
 */
int Snake::getLength() const {
    return static_cast<int>(body_.size());
}

/**
 * @brief Gets the current body positions of the snake.
 * 
 * @return std::vector<std::pair<int, int>> The positions of all body segments.
 */
std::vector<std::pair<int, int>> Snake::getBody() const {
    return body_;
}