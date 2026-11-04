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
#include <stdexcept>

/**
 * @brief Constructs a new Snake instance.
 * 
 * Initializes the snake with a starting position.
 * 
 * @param start_position The initial position of the snake's head.
 */
Snake::Snake(const Point& start_position)
    : body_({start_position}), direction_(Direction::RIGHT) {}

/**
 * @brief Moves the snake one step in the current direction.
 * 
 * Updates the snake's body positions by shifting them forward
 * and adding a new head position based on the current direction.
 */
void Snake::move() {
    if (body_.empty()) {
        return;
    }

    // Get the current head position
    Point new_head = body_.front();

    // Calculate new head position based on direction
    switch (direction_) {
        case Direction::UP:
            new_head.y -= 1;
            break;
        case Direction::DOWN:
            new_head.y += 1;
            break;
        case Direction::LEFT:
            new_head.x -= 1;
            break;
        case Direction::RIGHT:
            new_head.x += 1;
            break;
    }

    // Shift all body segments forward (remove tail, add new head)
    body_.pop_back();
    body_.insert(body_.begin(), new_head);
}

/**
 * @brief Increases the length of the snake by one segment.
 * 
 * This method should be called when the snake consumes food.
 * The new segment is added to the tail of the snake.
 */
void Snake::grow() {
    if (body_.empty()) {
        return;
    }

    // Add a new segment at the tail position
    Point tail = body_.back();
    body_.push_back(tail);
}

/**
 * @brief Gets the current head position of the snake.
 * 
 * @return Point The coordinates of the snake's head.
 */
Point Snake::get_head() const {
    if (body_.empty()) {
        return Point{0, 0};
    }
    return body_.front();
}

/**
 * @brief Gets the current length of the snake.
 * 
 * @return size_t The number of segments in the snake.
 */
size_t Snake::get_length() const {
    return body_.size();
}

/**
 * @brief Gets the current body segments of the snake.
 * 
 * @return const std::vector<Point>& Reference to the vector of body segments.
 */
const std::vector<Point>& Snake::get_body() const {
    return body_;
}