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

#include "Paddle.h"
#include <string>

/**
 * @brief Construct a new Paddle object with default position
 * 
 * Initializes the paddle at position (0, 0).
 */
Paddle::Paddle() : x_(0), y_(0) {}

/**
 * @brief Set the position of the paddle
 * 
 * @param x The x-coordinate of the paddle's position
 * @param y The y-coordinate of the paddle's position
 */
void Paddle::setPosition(int x, int y) {
    x_ = x;
    y_ = y;
}

/**
 * @brief Get the current x-coordinate of the paddle's position
 * 
 * @return int The x-coordinate of the paddle's position
 */
int Paddle::getX() const {
    return x_;
}

/**
 * @brief Get the current y-coordinate of the paddle's position
 * 
 * @return int The y-coordinate of the paddle's position
 */
int Paddle::getY() const {
    return y_;
}

/**
 * @brief Move the paddle according to input
 * 
 * Updates the paddle's position based on input direction. This method should be
 * called each frame to respond to player input.
 * 
 * @param direction The direction to move the paddle (-1 for left, 1 for right, 0 for no movement)
 * @return std::string Status message indicating the result of the move operation
 */
std::string Paddle::move(int direction) {
    // Move paddle based on direction
    if (direction == -1) {
        // Move left
        x_ -= 10;
    } else if (direction == 1) {
        // Move right
        x_ += 10;
    }
    // If direction is 0, don't move
    
    return "Paddle moved successfully";
}