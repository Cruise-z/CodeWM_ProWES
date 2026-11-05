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
#include <algorithm>

/**
 * @brief Constructs a new Paddle object with default properties
 * 
 * Initializes the paddle at position (0, 0) with default dimensions
 * and speed.
 */
Paddle::Paddle()
    : x_(0.0f), y_(0.0f), width_(10.0f), height_(50.0f), speed_(3.0f) {}

/**
 * @brief Gets the current X position of the paddle
 * 
 * @return float The X coordinate of the paddle's position
 */
float Paddle::getX() const {
    return x_;
}

/**
 * @brief Gets the current Y position of the paddle
 * 
 * @return float The Y coordinate of the paddle's position
 */
float Paddle::getY() const {
    return y_;
}

/**
 * @brief Gets the width of the paddle
 * 
 * @return float The width of the paddle
 */
float Paddle::getWidth() const {
    return width_;
}

/**
 * @brief Gets the height of the paddle
 * 
 * @return float The height of the paddle
 */
float Paddle::getHeight() const {
    return height_;
}

/**
 * @brief Sets the position of the paddle
 * 
 * @param x New X coordinate
 * @param y New Y coordinate
 */
void Paddle::setPosition(float x, float y) {
    x_ = x;
    y_ = y;
}

/**
 * @brief Moves the paddle up
 * 
 * Updates the paddle's Y position to move it upwards.
 * 
 * @return std::string Status message indicating successful movement
 */
std::string Paddle::moveUp() {
    y_ -= speed_;
    return "Paddle moved up successfully";
}

/**
 * @brief Moves the paddle down
 * 
 * Updates the paddle's Y position to move it downwards.
 * 
 * @return std::string Status message indicating successful movement
 */
std::string Paddle::moveDown() {
    y_ += speed_;
    return "Paddle moved down successfully";
}