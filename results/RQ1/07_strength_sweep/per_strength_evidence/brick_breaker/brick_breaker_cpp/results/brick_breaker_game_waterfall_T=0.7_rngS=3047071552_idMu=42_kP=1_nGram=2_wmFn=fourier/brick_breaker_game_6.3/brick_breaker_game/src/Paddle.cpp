/*
 * Copyright 2023 Your Name
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

#include "Paddle.h"

/*
 * @brief Construct a new Paddle object with default position.
 */
Paddle::Paddle()
    : x_(350.0f),
      y_(550.0f),
      width_(100.0f),
      height_(20.0f) {}

/*
 * @brief Destroy the Paddle object
 */
Paddle::~Paddle() = default;

/*
 * @brief Move the paddle left.
 *
 * This method updates the paddle's position to move it left.
 */
void Paddle::moveLeft() {
    x_ -= 10.0f;
}

/*
 * @brief Move the paddle right.
 *
 * This method updates the paddle's position to move it right.
 */
void Paddle::moveRight() {
    x_ += 10.0f;
}

/*
 * @brief Get the current x position of the paddle.
 *
 * @return float The x coordinate of the paddle.
 */
float Paddle::getX() const {
    return x_;
}

/*
 * @brief Get the current y position of the paddle.
 *
 * @return float The y coordinate of the paddle.
 */
float Paddle::getY() const {
    return y_;
}

/*
 * @brief Set the position of the paddle.
 *
 * @param x The new x coordinate.
 * @param y The new y coordinate.
 */
void Paddle::setPosition(float x, float y) {
    x_ = x;
    y_ = y;
}

/*
 * @brief Get the width of the paddle.
 *
 * @return float The width of the paddle.
 */
float Paddle::getWidth() const {
    return width_;
}

/*
 * @brief Get the height of the paddle.
 *
 * @return float The height of the paddle.
 */
float Paddle::getHeight() const {
    return height_;
}