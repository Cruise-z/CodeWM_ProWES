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
 * @brief Constructs a new Snake instance with default initial position.
 * 
 * Creates a snake with a single segment at the center of the map.
 */
Snake::Snake()
    : body_(1, {INITIAL_X, INITIAL_Y}),
      direction_(RIGHT) {
}

/**
 * @brief Moves the snake one step in its current direction.
 * 
 * Updates the snake's position by adding a new head segment and removing the tail segment.
 * The snake moves according to its current direction.
 */
void Snake::move() {
    if (body_.empty()) {
        return;
    }

    // Get the current head position
    auto head = body_.front();
    
    // Calculate new head position based on direction
    switch (direction_) {
        case UP:
            head[1] -= 1;
            break;
        case DOWN:
            head[1] += 1;
            break;
        case LEFT:
            head[0] -= 1;
            break;
        case RIGHT:
            head[0] += 1;
            break;
        default:
            // Invalid direction, do nothing
            return;
    }
    
    // Add new head
    body_.insert(body_.begin(), head);
    
    // Remove tail
    body_.pop_back();
}

/**
 * @brief Increases the snake's length by adding a new segment.
 * 
 * Called when the snake consumes food. The new segment is added at the tail position.
 */
void Snake::grow() {
    if (body_.empty()) {
        return;
    }
    
    // Get the tail position
    auto tail = body_.back();
    
    // Add new segment at tail position
    body_.push_back(tail);
}

/**
 * @brief Gets the current length of the snake.
 * 
 * @return The number of segments in the snake's body.
 */
int Snake::get_length() const {
    return static_cast<int>(body_.size());
}

/**
 * @brief Gets the current position of the snake's head.
 * 
 * @return A vector containing the x and y coordinates of the head segment.
 */
std::vector<int> Snake::get_head_position() const {
    if (body_.empty()) {
        return {};
    }
    return body_.front();
}

/**
 * @brief Sets the direction the snake will move in the next step.
 * 
 * @param direction The new direction for the snake (UP, DOWN, LEFT, RIGHT).
 */
void Snake::set_direction(int direction) {
    // Validate direction
    if (direction != UP && direction != DOWN && direction != LEFT && direction != RIGHT) {
        return;
    }
    
    // Prevent 180-degree turns
    if ((direction == UP && direction_ == DOWN) ||
        (direction == DOWN && direction_ == UP) ||
        (direction == LEFT && direction_ == RIGHT) ||
        (direction == RIGHT && direction_ == LEFT)) {
        return;
    }
    
    direction_ = direction;
}

/**
 * @brief Checks if the snake has collided with itself.
 * 
 * @return True if the snake's head has intersected with any of its body segments; false otherwise.
 */
bool Snake::check_self_collision() const {
    if (body_.size() < 2) {
        return false;
    }
    
    const auto& head = body_.front();
    
    // Check if head intersects with any body segment (excluding the head itself)
    for (size_t i = 1; i < body_.size(); ++i) {
        if (head == body_[i]) {
            return true;
        }
    }
    
    return false;
}