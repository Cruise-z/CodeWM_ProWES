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

/// @brief Construct a new Paddle object
/// @param x Initial x coordinate
/// @param y Initial y coordinate
/// @param width Width of the paddle
/// @param height Height of the paddle
Paddle::Paddle(int x, int y, int width, int height) 
    : x_(x), y_(y), width_(width), height_(height) {}

/// @brief Move the paddle to the right
void Paddle::moveRight() {
    x_ += 10;
}

/// @brief Move the paddle to the left
void Paddle::moveLeft() {
    x_ -= 10;
}

/// @brief Get the current x coordinate
/// @return X coordinate
int Paddle::getX() const {
    return x_;
}

/// @brief Get the current y coordinate
/// @return Y coordinate
int Paddle::getY() const {
    return y_;
}

/// @brief Get the width of the paddle
/// @return Width
int Paddle::getWidth() const {
    return width_;
}

/// @brief Get the height of the paddle
/// @return Height
int Paddle::getHeight() const {
    return height_;
}