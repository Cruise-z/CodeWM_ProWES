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
 * @brief Construct a new Paddle object with default parameters
 * 
 * Creates a paddle with default position at (0, 0), 
 * dimensions of 80x10 units, and speed of 5 units per move.
 */
Paddle::Paddle()
    : x_(0),
      y_(0),
      width_(80),
      height_(10),
      speed_(5) {}

/**
 * @brief Construct a new Paddle object with specified parameters
 * 
 * @param x Initial X position
 * @param y Initial Y position
 * @param width Width of the paddle
 * @param height Height of the paddle
 * @param speed Movement speed of the paddle
 */
Paddle::Paddle(int x, int y, int width, int height, int speed)
    : x_(x),
      y_(y),
      width_(width),
      height_(height),
      speed_(speed) {}

/**
 * @brief Move the paddle left
 * 
 * Updates the paddle's position to move it leftward
 * by its speed amount. Ensures paddle doesn't move off-screen.
 */
void Paddle::moveLeft() {
    x_ -= speed_;
}

/**
 * @brief Move the paddle right
 * 
 * Updates the paddle's position to move it rightward
 * by its speed amount. Ensures paddle doesn't move off-screen.
 */
void Paddle::moveRight() {
    x_ += speed_;
}

/**
 * @brief Get the current X position of the paddle
 * 
 * @return int X coordinate
 */
int Paddle::getX() const {
    return x_;
}

/**
 * @brief Get the current Y position of the paddle
 * 
 * @return int Y coordinate
 */
int Paddle::getY() const {
    return y_;
}

/**
 * @brief Get the width of the paddle
 * 
 * @return int Width of the paddle
 */
int Paddle::getWidth() const {
    return width_;
}

/**
 * @brief Get the height of the paddle
 * 
 * @return int Height of the paddle
 */
int Paddle::getHeight() const {
    return height_;
}

/**
 * @brief Set the paddle's position
 * 
 * @param x New X coordinate
 * @param y New Y coordinate
 */
void Paddle::setPosition(int x, int y) {
    x_ = x;
    y_ = y;
}