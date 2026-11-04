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
 * @brief Construct a new Paddle object with default position and size
 * 
 * Default position is (0, 0), default width is 100, and default height is 20.
 */
Paddle::Paddle() 
    : x_(0.0f), y_(0.0f), width_(100.0f), height_(20.0f) {}

/**
 * @brief Construct a new Paddle object with specified position and size
 * 
 * @param x Initial x coordinate
 * @param y Initial y coordinate
 * @param width Width of the paddle
 * @param height Height of the paddle
 */
Paddle::Paddle(float x, float y, float width, float height)
    : x_(x), y_(y), width_(width), height_(height) {}

/**
 * @brief Move the paddle left
 * 
 * Updates the paddle's x position to move it left.
 * 
 * @return std::string Status message indicating the result of the move operation
 */
std::string Paddle::moveLeft() {
    x_ -= 10.0f;  // Move left by 10 units
    return "Paddle moved left successfully";
}

/**
 * @brief Move the paddle right
 * 
 * Updates the paddle's x position to move it right.
 * 
 * @return std::string Status message indicating the result of the move operation
 */
std::string Paddle::moveRight() {
    x_ += 10.0f;  // Move right by 10 units
    return "Paddle moved right successfully";
}

/**
 * @brief Get the current x position of the paddle
 * 
 * @return float Current x coordinate
 */
float Paddle::getX() const {
    return x_;
}

/**
 * @brief Get the current y position of the paddle
 * 
 * @return float Current y coordinate
 */
float Paddle::getY() const {
    return y_;
}

/**
 * @brief Get the width of the paddle
 * 
 * @return float Width of the paddle
 */
float Paddle::getWidth() const {
    return width_;
}

/**
 * @brief Get the height of the paddle
 * 
 * @return float Height of the paddle
 */
float Paddle::getHeight() const {
    return height_;
}

/**
 * @brief Set the position of the paddle
 * 
 * @param x New x coordinate
 * @param y New y coordinate
 */
void Paddle::setPosition(float x, float y) {
    x_ = x;
    y_ = y;
}