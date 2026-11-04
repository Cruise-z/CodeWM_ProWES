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
 */
Paddle::Paddle()
    : x_(0),
      y_(0),
      width_(60),
      height_(10) {}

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
 * @brief Set the position of the paddle
 * 
 * @param x New X coordinate
 * @param y New Y coordinate
 */
void Paddle::setPosition(int x, int y) {
    x_ = x;
    y_ = y;
}

/**
 * @brief Move the paddle to the left
 * 
 * This function updates the paddle's X position to move it leftward.
 */
void Paddle::moveLeft() {
    x_ -= 10;
}

/**
 * @brief Move the paddle to the right
 * 
 * This function updates the paddle's X position to move it rightward.
 */
void Paddle::moveRight() {
    x_ += 10;
}