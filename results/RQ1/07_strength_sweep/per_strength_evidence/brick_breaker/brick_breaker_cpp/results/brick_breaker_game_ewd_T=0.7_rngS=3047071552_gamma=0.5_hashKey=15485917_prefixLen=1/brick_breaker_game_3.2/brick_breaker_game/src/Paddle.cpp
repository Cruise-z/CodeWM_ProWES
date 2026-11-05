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
 * @brief Construct a new Paddle object with default parameters
 * 
 * Creates a paddle with default position (0, 0), width 100.0, height 20.0,
 * and velocity 5.0.
 */
Paddle::Paddle() 
    : x_(0.0), 
      y_(0.0), 
      width_(100.0), 
      height_(20.0), 
      velocity_(5.0) {}

/**
 * @brief Construct a new Paddle object with custom parameters
 * 
 * @param x Initial x coordinate of the top-left corner
 * @param y Initial y coordinate of the top-left corner
 * @param width Width of the paddle
 * @param height Height of the paddle
 * @param velocity Velocity of the paddle movement
 */
Paddle::Paddle(double x, double y, double width, double height, double velocity)
    : x_(x), 
      y_(y), 
      width_(width), 
      height_(height), 
      velocity_(velocity) {}

/**
 * @brief Move the paddle left
 * 
 * Updates the paddle's x position to move it left. This method
 * should be called when the player presses the left arrow key.
 * 
 * @return bool True if movement was successful, false otherwise
 */
bool Paddle::moveLeft() {
    x_ -= velocity_;
    return true;
}

/**
 * @brief Move the paddle right
 * 
 * Updates the paddle's x position to move it right. This method
 * should be called when the player presses the right arrow key.
 * 
 * @return bool True if movement was successful, false otherwise
 */
bool Paddle::moveRight() {
    x_ += velocity_;
    return true;
}

/**
 * @brief Get the current x coordinate of the paddle's top-left corner
 * 
 * @return double The x coordinate
 */
double Paddle::getX() const {
    return x_;
}

/**
 * @brief Get the current y coordinate of the paddle's top-left corner
 * 
 * @return double The y coordinate
 */
double Paddle::getY() const {
    return y_;
}

/**
 * @brief Get the width of the paddle
 * 
 * @return double The width
 */
double Paddle::getWidth() const {
    return width_;
}

/**
 * @brief Get the height of the paddle
 * 
 * @return double The height
 */
double Paddle::getHeight() const {
    return height_;
}

/**
 * @brief Get the velocity of the paddle
 * 
 * @return double The velocity
 */
double Paddle::getVelocity() const {
    return velocity_;
}

/**
 * @brief Set the position of the paddle
 * 
 * @param x New x coordinate of the top-left corner
 * @param y New y coordinate of the top-left corner
 */
void Paddle::setPosition(double x, double y) {
    x_ = x;
    y_ = y;
}

/**
 * @brief Set the velocity of the paddle
 * 
 * @param velocity New velocity of the paddle
 */
void Paddle::setVelocity(double velocity) {
    velocity_ = velocity;
}