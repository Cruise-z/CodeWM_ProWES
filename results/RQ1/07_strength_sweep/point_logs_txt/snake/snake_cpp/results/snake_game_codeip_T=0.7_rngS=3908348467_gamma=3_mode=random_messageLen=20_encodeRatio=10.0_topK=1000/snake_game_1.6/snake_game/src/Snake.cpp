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

/**
 * @brief Construct a new Snake object.
 * 
 * Initializes the snake with a default starting position and length.
 */
Snake::Snake()
    : x_(5),
      y_(5),
      length_(3) {}

/**
 * @brief Move the snake one step in the current direction.
 * 
 * Updates the snake's position based on its current direction.
 * The tail position is removed while the head position is updated.
 */
void Snake::move() {
    // In a full implementation, this would update based on direction
    // For now, we'll just move the head one step right as a placeholder
    x_++;
}

/**
 * @brief Grow the snake by adding a new segment to its body.
 * 
 * Increases the snake's length by one segment. This method is typically
 * called when the snake consumes food.
 */
void Snake::grow() {
    length_++;
}

/**
 * @brief Get the current length of the snake.
 * 
 * @return int The number of segments in the snake's body.
 */
int Snake::getLength() const {
    return length_;
}

/**
 * @brief Set the snake's position.
 * 
 * @param x The x-coordinate of the new position.
 * @param y The y-coordinate of the new position.
 */
void Snake::setPosition(int x, int y) {
    x_ = x;
    y_ = y;
}

/**
 * @brief Get the snake's current x-position.
 * 
 * @return int The x-coordinate of the snake's head.
 */
int Snake::getX() const {
    return x_;
}

/**
 * @brief Get the snake's current y-position.
 * 
 * @return int The y-coordinate of the snake's head.
 */
int Snake::getY() const {
    return y_;
}