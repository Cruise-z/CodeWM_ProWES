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
Paddle::Paddle() : x_(50), y_(270) {}

/**
 * @brief Destroy the Paddle object
 */
Paddle::~Paddle() = default;

/**
 * @brief Move the paddle up
 * 
 * Updates the paddle's position to move it upward
 */
void Paddle::moveUp() {
    y_ -= 10;  // Move up by 10 pixels
}

/**
 * @brief Move the paddle down
 * 
 * Updates the paddle's position to move it downward
 */
void Paddle::moveDown() {
    y_ += 10;  // Move down by 10 pixels
}

/**
 * @brief Set the paddle's position
 * 
 * @param x X coordinate of the paddle's position
 * @param y Y coordinate of the paddle's position
 */
void Paddle::setPosition(int x, int y) {
    x_ = x;
    y_ = y;
}

/**
 * @brief Get the paddle's current X position
 * 
 * @return int Current X position
 */
int Paddle::getX() const {
    return x_;
}

/**
 * @brief Get the paddle's current Y position
 * 
 * @return int Current Y position
 */
int Paddle::getY() const {
    return y_;
}

/**
 * @brief Get the paddle's width
 * 
 * @return int Width of the paddle
 */
int Paddle::getWidth() const {
    return WIDTH_;
}

/**
 * @brief Get the paddle's height
 * 
 * @return int Height of the paddle
 */
int Paddle::getHeight() const {
    return HEIGHT_;
}