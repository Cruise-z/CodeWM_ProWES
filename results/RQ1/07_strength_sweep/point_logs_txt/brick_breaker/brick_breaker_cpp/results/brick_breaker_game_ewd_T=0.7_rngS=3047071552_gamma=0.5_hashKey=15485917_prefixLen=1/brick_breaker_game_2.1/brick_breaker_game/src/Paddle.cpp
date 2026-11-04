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
 * @brief Constructs a new Paddle object with default position
 * 
 * Initializes the paddle at the bottom center of the screen.
 */
Paddle::Paddle() : x_(350), y_(550), width_(100), height_(20) {}

/**
 * @brief Moves the paddle left
 * 
 * Updates the paddle's position to move it leftward.
 * This method should be called when the player presses the left arrow key.
 * 
 * @return std::string Status message indicating the result of the move operation
 */
std::string Paddle::moveLeft() {
    x_ -= 10;  // Move left by 10 pixels
    return "Paddle moved left successfully";
}

/**
 * @brief Moves the paddle right
 * 
 * Updates the paddle's position to move it rightward.
 * This method should be called when the player presses the right arrow key.
 * 
 * @return std::string Status message indicating the result of the move operation
 */
std::string Paddle::moveRight() {
    x_ += 10;  // Move right by 10 pixels
    return "Paddle moved right successfully";
}

/**
 * @brief Sets the position of the paddle
 * 
 * @param x X coordinate of the paddle's new position
 * @param y Y coordinate of the paddle's new position
 */
void Paddle::setPosition(int x, int y) {
    x_ = x;
    y_ = y;
}

/**
 * @brief Gets the current X position of the paddle
 * 
 * @return int The X coordinate of the paddle's position
 */
int Paddle::getX() const {
    return x_;
}

/**
 * @brief Gets the current Y position of the paddle
 * 
 * @return int The Y coordinate of the paddle's position
 */
int Paddle::getY() const {
    return y_;
}

/**
 * @brief Gets the width of the paddle
 * 
 * @return int The width of the paddle in pixels
 */
int Paddle::getWidth() const {
    return width_;
}

/**
 * @brief Gets the height of the paddle
 * 
 * @return int The height of the paddle in pixels
 */
int Paddle::getHeight() const {
    return height_;
}