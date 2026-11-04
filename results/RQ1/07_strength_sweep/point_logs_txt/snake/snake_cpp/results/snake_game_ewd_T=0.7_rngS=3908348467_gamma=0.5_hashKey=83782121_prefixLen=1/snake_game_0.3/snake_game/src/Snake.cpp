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
 * @brief Constructs a new Snake object at the specified position.
 * 
 * @param initial_position The starting position of the snake.
 */
Snake::Snake(const std::vector<std::int32_t>& initial_position)
    : position_(initial_position),
      direction_(Direction::RIGHT),
      length_(1) {
    if (initial_position.size() != 2) {
        throw std::invalid_argument("Initial position must contain exactly 2 coordinates (x, y)");
    }
}

/**
 * @brief Moves the snake in the current direction.
 * 
 * Updates the snake's position based on its current direction.
 */
void Snake::move() {
    switch (direction_) {
        case Direction::UP:
            position_[1] -= 1;
            break;
        case Direction::DOWN:
            position_[1] += 1;
            break;
        case Direction::LEFT:
            position_[0] -= 1;
            break;
        case Direction::RIGHT:
            position_[0] += 1;
            break;
    }
}

/**
 * @brief Makes the snake grow by one segment.
 * 
 * This method should be called when the snake consumes food.
 */
void Snake::grow() {
    length_++;
}

/**
 * @brief Gets the current position of the snake's head.
 * 
 * @return A vector containing the x and y coordinates of the snake's head.
 */
const std::vector<std::int32_t>& Snake::get_position() const {
    return position_;
}

/**
 * @brief Sets the direction of the snake.
 * 
 * @param direction The new direction for the snake.
 */
void Snake::set_direction(Direction direction) {
    direction_ = direction;
}

/**
 * @brief Gets the current direction of the snake.
 * 
 * @return The current direction of the snake.
 */
Direction Snake::get_direction() const {
    return direction_;
}

/**
 * @brief Gets the current length of the snake.
 * 
 * @return The length of the snake.
 */
std::size_t Snake::get_length() const {
    return length_;
}