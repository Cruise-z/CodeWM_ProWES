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
 * @brief Constructs a new Paddle object with default position and size
 * 
 * Default position is (0, 0), default width is 100, and default height is 20.
 */
Paddle::Paddle() 
    : position_(0.0f, 0.0f), 
      dimensions_(100.0f, 20.0f) {}

/**
 * @brief Constructs a new Paddle object with specified initial position and size
 * 
 * @param x Initial x-coordinate of the paddle
 * @param y Initial y-coordinate of the paddle
 * @param width Width of the paddle
 * @param height Height of the paddle
 */
Paddle::Paddle(float x, float y, float width, float height) 
    : position_(x, y), 
      dimensions_(width, height) {}

/**
 * @brief Gets the current position of the paddle
 * 
 * @return std::pair<float, float> The current (x, y) position of the paddle
 */
std::pair<float, float> Paddle::getPosition() const {
    return position_;
}

/**
 * @brief Sets the position of the paddle
 * 
 * @param x New x-coordinate of the paddle
 * @param y New y-coordinate of the paddle
 */
void Paddle::setPosition(float x, float y) {
    position_ = std::make_pair(x, y);
}

/**
 * @brief Gets the dimensions of the paddle
 * 
 * @return std::pair<float, float> The current (width, height) dimensions of the paddle
 */
std::pair<float, float> Paddle::getDimensions() const {
    return dimensions_;
}

/**
 * @brief Sets the dimensions of the paddle
 * 
 * @param width New width of the paddle
 * @param height New height of the paddle
 */
void Paddle::setDimensions(float width, float height) {
    dimensions_ = std::make_pair(width, height);
}

/**
 * @brief Moves the paddle left
 * 
 * Adjusts the paddle's x-coordinate to move it leftward.
 * 
 * @return void
 */
void Paddle::moveLeft() {
    position_ = std::make_pair(
        position_.first - kSpeed_,
        position_.second
    );
}

/**
 * @brief Moves the paddle right
 * 
 * Adjusts the paddle's x-coordinate to move it rightward.
 * 
 * @return void
 */
void Paddle::moveRight() {
    position_ = std::make_pair(
        position_.first + kSpeed_,
        position_.second
    );
}