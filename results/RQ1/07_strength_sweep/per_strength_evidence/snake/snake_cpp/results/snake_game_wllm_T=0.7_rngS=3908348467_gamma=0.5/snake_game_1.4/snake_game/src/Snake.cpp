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
 * @brief Construct a new Snake object.
 * 
 * Initializes the snake with a default position at the center of the map.
 */
Snake::Snake()
    : body_({Position(0, 0)}),
      current_direction_(Direction::RIGHT),
      previous_direction_(Direction::RIGHT) {
}

/**
 * @brief Move the snake in the specified direction.
 * 
 * Updates the snake's position based on the given direction.
 * 
 * @param direction The direction to move the snake.
 */
void Snake::Move(Direction direction) {
    // Prevent 180-degree turns
    if ((direction == Direction::UP && previous_direction_ == Direction::DOWN) ||
        (direction == Direction::DOWN && previous_direction_ == Direction::UP) ||
        (direction == Direction::LEFT && previous_direction_ == Direction::RIGHT) ||
        (direction == Direction::RIGHT && previous_direction_ == Direction::LEFT)) {
        return;
    }

    // Update previous direction
    previous_direction_ = current_direction_;
    current_direction_ = direction;

    // Calculate new head position
    Position new_head = body_.front();
    switch (direction) {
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

    // Add new head position to the front of the body
    body_.insert(body_.begin(), new_head);
}

/**
 * @brief Grow the snake by adding a new segment.
 * 
 * Increases the snake's length by one segment at its current head position.
 */
void Snake::Grow() {
    // Simply keep the tail segment (no removal) to grow the snake
    // The actual growth is handled in Move() by inserting a new head
    // This function is just a placeholder for the concept
    // In a real implementation, we might want to store the tail position
    // and then add a new segment there when needed
}

/**
 * @brief Get the current position of the snake's head.
 * 
 * @return Position The current head position of the snake.
 */
Position Snake::GetPosition() const {
    if (body_.empty()) {
        return Position(0, 0);
    }
    return body_.front();
}

/**
 * @brief Get the entire body of the snake.
 * 
 * @return std::vector<Position> Vector containing all positions of the snake's body.
 */
std::vector<Position> Snake::GetBody() const {
    return body_;
}

/**
 * @brief Check if the snake has collided with itself.
 * 
 * @return true if the snake has collided with itself, false otherwise.
 */
bool Snake::HasCollision() const {
    if (body_.size() < 2) {
        return false;
    }

    Position head = body_.front();
    // Check if head collides with any body segment (excluding head itself)
    for (size_t i = 1; i < body_.size(); ++i) {
        if (head.x == body_[i].x && head.y == body_[i].y) {
            return true;
        }
    }
    return false;
}