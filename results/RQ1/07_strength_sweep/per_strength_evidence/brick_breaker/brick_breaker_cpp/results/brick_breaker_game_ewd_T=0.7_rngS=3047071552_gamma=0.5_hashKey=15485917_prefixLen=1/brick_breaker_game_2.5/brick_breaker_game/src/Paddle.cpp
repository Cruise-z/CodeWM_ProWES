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

/**
 * @brief Construct a new Paddle object with default position
 */
Paddle::Paddle() : x_(350.0f), y_(550.0f), width_(100.0f), height_(20.0f) {}

/**
 * @brief Destroy the Paddle object
 */
Paddle::~Paddle() {}

/**
 * @brief Move the paddle left or right
 * 
 * This method updates the paddle's position based on the direction.
 * It should be called each frame to respond to user input.
 * 
 * @param direction The direction to move (-1 for left, 1 for right)
 * @return std::string Status message of the move operation
 */
std::string Paddle::move(int direction) {
    if (direction == -1) {
        x_ -= 10.0f;  // Move left
    } else if (direction == 1) {
        x_ += 10.0f;  // Move right
    }
    return "Paddle moved successfully";
}

/**
 * @brief Get the current X position of the paddle
 * 
 * @return float The X coordinate of the paddle's position
 */
float Paddle::getX() const {
    return x_;
}

/**
 * @brief Get the current Y position of the paddle
 * 
 * @return float The Y coordinate of the paddle's position
 */
float Paddle::getY() const {
    return y_;
}

/**
 * @brief Set the position of the paddle
 * 
 * @param x The new X coordinate
 * @param y The new Y coordinate
 */
void Paddle::setPosition(float x, float y) {
    x_ = x;
    y_ = y;
}

/**
 * @brief Get the width of the paddle
 * 
 * @return float The width of the paddle
 */
float Paddle::getWidth() const {
    return width_;
}

/**
 * @brief Get the height of the paddle
 * 
 * @return float The height of the paddle
 */
float Paddle::getHeight() const {
    return height_;
}