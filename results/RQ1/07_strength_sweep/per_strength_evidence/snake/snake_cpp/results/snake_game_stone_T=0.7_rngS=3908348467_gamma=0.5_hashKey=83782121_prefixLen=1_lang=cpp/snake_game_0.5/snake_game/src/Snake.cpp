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
 * Initializes the snake with a default position, direction, and size.
 */
Snake::Snake()
    : body_(kDefaultSize, {kDefaultX, kDefaultY}),
      direction_{1, 0} {
}

/**
 * @brief Moves the snake one step in its current direction.
 * 
 * Updates the snake's position based on its current direction.
 * The snake's body follows the head position.
 */
void Snake::Move() {
    // Save the current head position
    auto head = body_.front();
    
    // Calculate new head position based on direction
    head[0] += direction_[0];
    head[1] += direction_[1];
    
    // Shift all body segments forward
    for (size_t i = body_.size() - 1; i > 0; --i) {
        body_[i] = body_[i - 1];
    }
    
    // Set new head position
    body_[0] = head;
}

/**
 * @brief Grows the snake by adding a new segment to its body.
 * 
 * Increases the snake's length by one segment, typically called
 * when the snake consumes food.
 */
void Snake::Grow() {
    // Add a new segment at the tail position
    body_.push_back(body_.back());
}

/**
 * @brief Gets the current position of the snake's head.
 * 
 * @return std::vector<int> The x,y coordinates of the snake's head.
 */
std::vector<int> Snake::GetPosition() const {
    return body_.empty() ? std::vector<int>{0, 0} : body_.front();
}

/**
 * @brief Sets the position of the snake's head.
 * 
 * @param position The new position as a vector of x,y coordinates.
 */
void Snake::SetPosition(const std::vector<int>& position) {
    if (!body_.empty()) {
        body_[0] = position;
    }
}