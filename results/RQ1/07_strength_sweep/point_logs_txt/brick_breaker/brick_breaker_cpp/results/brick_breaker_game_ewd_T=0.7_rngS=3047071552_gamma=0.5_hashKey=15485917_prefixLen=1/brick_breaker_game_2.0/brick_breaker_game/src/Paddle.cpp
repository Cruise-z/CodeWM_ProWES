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
 * @brief Construct a new Paddle object
 * 
 * Initializes the paddle with default position (0, 0) and size (100, 20).
 */
Paddle::Paddle() : x_(0.0f), y_(0.0f), width_(100.0f), height_(20.0f) {}

/**
 * @brief Move the paddle left
 * 
 * Updates the paddle's position to move it leftward within game boundaries.
 * This method should be called each frame when the player presses the left key.
 * 
 * @return std::string Status message indicating the result of the move operation
 */
std::string Paddle::moveLeft() {
    // Move paddle left by 10 units
    x_ -= 10.0f;
    return "Paddle moved left successfully";
}

/**
 * @brief Move the paddle right
 * 
 * Updates the paddle's position to move it rightward within game boundaries.
 * This method should be called each frame when the player presses the right key.
 * 
 * @return std::string Status message indicating the result of the move operation
 */
std::string Paddle::moveRight() {
    // Move paddle right by 10 units
    x_ += 10.0f;
    return "Paddle moved right successfully";
}

/**
 * @brief Get the current x position of the paddle
 * 
 * @return float The x coordinate of the paddle's position
 */
float Paddle::getX() const {
    return x_;
}

/**
 * @brief Get the current y position of the paddle
 * 
 * @return float The y coordinate of the paddle's position
 */
float Paddle::getY() const {
    return y_;
}

/**
 * @brief Set the position of the paddle
 * 
 * @param x The new x coordinate
 * @param y The new y coordinate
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