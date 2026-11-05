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
 * Initializes the snake with a starting position.
 * 
 * @param start_position The initial position of the snake's head
 */
Snake::Snake(const Point& start_position)
    : segments_{start_position}, direction_{0, 1} {
}

/**
 * @brief Moves the snake one step in the current direction.
 * 
 * Updates the snake's position by adding a new head segment and removing
 * the tail segment, unless the snake is growing.
 */
void Snake::Move() {
    if (segments_.empty()) {
        return;
    }
    
    // Calculate new head position based on current direction
    Point new_head = segments_.front();
    new_head.x += direction_.x;
    new_head.y += direction_.y;
    
    // Add new head segment
    segments_.insert(segments_.begin(), new_head);
    
    // Remove tail segment (unless snake is growing)
    segments_.pop_back();
}

/**
 * @brief Makes the snake grow by adding a new segment.
 * 
 * This method should be called when the snake consumes food.
 * The new segment will be added at the tail position.
 */
void Snake::Grow() {
    if (segments_.empty()) {
        return;
    }
    
    // Add a new segment at the tail position
    segments_.push_back(segments_.back());
}

/**
 * @brief Gets the current size of the snake.
 * 
 * @return The number of segments in the snake
 */
size_t Snake::GetSize() const {
    return segments_.size();
}

/**
 * @brief Gets the position of the snake's head.
 * 
 * @return The coordinates of the snake's head segment
 */
Point Snake::GetHead() const {
    if (segments_.empty()) {
        return Point{0, 0};
    }
    return segments_.front();
}

/**
 * @brief Gets all segments of the snake.
 * 
 * @return A vector containing all the snake's body segments
 */
std::vector<Point> Snake::GetSegments() const {
    return segments_;
}